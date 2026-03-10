package com.example.jakartaeelab2.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Rate {
    private Currency currency;
    private LocalDate date;
    private BigDecimal value; // курс
    private Trend trend;    //тренд

    public Rate(Currency currency, LocalDate date, BigDecimal value, Trend trend) {
        this.currency = currency;
        this.date = date;
        this.value = value;
        this.trend = trend;
    }

    public Currency getCurrency() { return currency; }
    public LocalDate getDate() { return date; }
    public BigDecimal getValue() { return value; }
    public Trend getTrend() { return trend; }

    public void setValue(BigDecimal value) { this.value = value; }
    public void setTrend(Trend trend) { this.trend = trend; }
}