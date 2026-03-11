package com.example.jakartaeelab2.repository;

import com.example.jakartaeelab2.model.Currency;
import com.example.jakartaeelab2.model.Rate;
import com.example.jakartaeelab2.model.Trend;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class InMemoryStorage {

    private static final List<Currency> currencies = new ArrayList<>();
    private static final List<Rate> rates = new ArrayList<>();
    private static int nextCurrencyId = 4;

    static {
        currencies.add(new Currency(1, "USD", "Долар США"));
        currencies.add(new Currency(2, "EUR", "Євро"));
        currencies.add(new Currency(3, "PLN", "Злотий"));

        LocalDate today = LocalDate.now();

        addRate("USD", today.minusDays(9), new BigDecimal("43.04"));
        addRate("USD", today.minusDays(8), new BigDecimal("43.32"));
        addRate("USD", today.minusDays(7), new BigDecimal("42.59"));
        addRate("USD", today.minusDays(10), new BigDecimal("43.59"));
        addRate("USD", today.minusDays(5), new BigDecimal("43.8"));
        addRate("USD", today.minusDays(4), new BigDecimal("43.59"));
        addRate("USD", today.minusDays(3), new BigDecimal("40.19"));
        addRate("USD", today.minusDays(2), new BigDecimal("43.59"));
        addRate("USD", today.minusDays(1), new BigDecimal("43.61"));

        addRate("EUR", today.minusDays(5), new BigDecimal("49.8"));
        addRate("EUR", today.minusDays(4), new BigDecimal("49.71"));
        addRate("EUR", today.minusDays(3), new BigDecimal("51.02"));
        addRate("EUR", today.minusDays(2), new BigDecimal("50.08"));
        addRate("EUR", today.minusDays(1), new BigDecimal("51.15"));

        addRate("USD", today, new BigDecimal("43.86"));
        addRate("EUR", today, new BigDecimal("51.00"));
        addRate("PLN", today, new BigDecimal("11.90"));
    }

    public static List<Currency> getCurrencies() {
        return new ArrayList<>(currencies);
    }

    public static Currency getCurrencyById(int id) {
        for (Currency currency : currencies) {
            if (currency.getId() == id) {
                return currency;
            }
        }
        return null;
    }

    public static Currency getCurrencyByCode(String code) {
        for (Currency currency : currencies) {
            if (currency.getCode().equalsIgnoreCase(code)) {
                return currency;
            }
        }
        return null;
    }

    public static Currency addCurrency(String code, String name) {
        Currency currency = new Currency(nextCurrencyId++, code, name);
        currencies.add(currency);
        return currency;
    }

    public static boolean updateCurrency(int id, String code, String name) {
        Currency currency = getCurrencyById(id);
        if (currency == null) {
            return false;
        }

        currency.setCode(code);
        currency.setName(name);
        return true;
    }

    public static boolean deleteCurrency(int id) {
        Currency currency = getCurrencyById(id);
        if (currency == null) {
            return false;
        }

        currencies.remove(currency);
        rates.removeIf(rate -> rate.getCurrency().getId() == id);
        return true;
    }

    public static boolean existsCurrencyCode(String code) {
        for (Currency currency : currencies) {
            if (currency.getCode().equalsIgnoreCase(code)) {
                return true;
            }
        }
        return false;
    }

    public static boolean existsCurrencyCodeExceptId(String code, int id) {
        for (Currency currency : currencies) {
            if (currency.getCode().equalsIgnoreCase(code) && currency.getId() != id) {
                return true;
            }
        }
        return false;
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

    public static boolean addRate(String code, LocalDate date, BigDecimal value) {
        Currency currency = getCurrencyByCode(code);
        if (currency == null) {
            return false;
        }

        for (Rate r : rates) {
            if (r.getCurrency().getCode().equalsIgnoreCase(code) && r.getDate().equals(date)) {
                r.setValue(value);
                r.setTrend(calculateTrend(code, date, value));
                return true;
            }
        }

        Trend trend = calculateTrend(code, date, value);
        rates.add(new Rate(currency, date, value, trend));
        return true;
    }

    public static List<Rate> findRates(String code, LocalDate from, LocalDate to, int page, int size) {
        List<Rate> filtered = rates.stream()
                .filter(r -> code == null || r.getCurrency().getCode().equalsIgnoreCase(code))
                .filter(r -> from == null || !r.getDate().isBefore(from))
                .filter(r -> to == null || !r.getDate().isAfter(to))
                .sorted(Comparator.comparing(Rate::getDate).thenComparing(r -> r.getCurrency().getCode()))
                .collect(Collectors.toList());

        int fromIndex = page * size;
        if (fromIndex >= filtered.size()) {
            return new ArrayList<>();
        }

        int toIndex = Math.min(fromIndex + size, filtered.size());
        return filtered.subList(fromIndex, toIndex);
    }

    public static int countRates(String code, LocalDate from, LocalDate to) {
        return (int) rates.stream()
                .filter(r -> code == null || r.getCurrency().getCode().equalsIgnoreCase(code))
                .filter(r -> from == null || !r.getDate().isBefore(from))
                .filter(r -> to == null || !r.getDate().isAfter(to))
                .count();
    }

    private static Trend calculateTrend(String code, LocalDate date, BigDecimal value) {
        Rate previous = null;

        for (Rate r : rates) {
            if (r.getCurrency().getCode().equalsIgnoreCase(code) && r.getDate().isBefore(date)) {
                if (previous == null || r.getDate().isAfter(previous.getDate())) {
                    previous = r;
                }
            }
        }

        if (previous == null) {
            return Trend.SAME;
        }

        int compare = value.compareTo(previous.getValue());

        if (compare > 0) {
            return Trend.UP;
        } else if (compare < 0) {
            return Trend.DOWN;
        }

        return Trend.SAME;
    }
}