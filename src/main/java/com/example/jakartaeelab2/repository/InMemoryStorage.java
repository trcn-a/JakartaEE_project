package com.example.jakartaeelab2.repository;

import com.example.jakartaeelab2.model.Currency;
import com.example.jakartaeelab2.model.Rate;
import com.example.jakartaeelab2.model.Trend;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class InMemoryStorage {

    private static final List<Currency> currencies = new ArrayList<>();
    private static final List<Rate> rates = new ArrayList<>();

    static {
        currencies.add(new Currency(1, "USD", "Долар США"));
        currencies.add(new Currency(2, "EUR", "Євро"));
        currencies.add(new Currency(3, "PLN", "Злотий"));

        LocalDate today = LocalDate.now();

        addRate("USD", today.minusDays(3), new BigDecimal("43.04"));
        addRate("USD", today.minusDays(2), new BigDecimal("43.32"));
        addRate("USD", today.minusDays(1), new BigDecimal("43.59"));

        addRate("USD", today, new BigDecimal("43.86"));
        addRate("EUR", today, new BigDecimal("51"));
        addRate("PLN", today, new BigDecimal("11.9"));
    }

    public static List<Currency> getCurrencies() {
        return currencies;
    }

    public static List<Rate> getRatesForDate(LocalDate date) {
        List<Rate> result = new ArrayList<>();

        for (Rate r : rates) {
            if (r.getDate().equals(date)) {
                result.add(r);
            }
        }

        result.sort(Comparator.comparing(r -> r.getCurrency().getCode()));
        return result;
    }

    public static void addRate(String code, LocalDate date, BigDecimal value) {

        Currency currency = null;
        for (Currency c : currencies) {
            if (c.getCode().equalsIgnoreCase(code)) {
                currency = c;
                break;
            }
        }

        if (currency == null) return;

        Rate prev = null;
        for (Rate r : rates) {
            if (r.getCurrency().getCode().equalsIgnoreCase(code) && r.getDate().isBefore(date)) {
                if (prev == null || r.getDate().isAfter(prev.getDate())) {
                    prev = r;
                }
            }
        }

        Trend trend = Trend.SAME;

        if (prev != null) {
            int cmp = value.compareTo(prev.getValue());

            if (cmp > 0) trend = Trend.UP;
            else if (cmp < 0) trend = Trend.DOWN;
        }

        rates.add(new Rate(currency, date, value, trend));
    }
}