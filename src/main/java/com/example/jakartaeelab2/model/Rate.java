package com.example.jakartaeelab2.model;

import com.example.jakartaeelab2.validation.ValidRate;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

@ValidRate
public class Rate {

    @NotNull(message = "Валюта обов'язкова")
    private Currency currency;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @NotNull(message = "Дата обов'язкова")
    private LocalDate date;

    @NotNull(message = "Курс обов'язковий")
    @DecimalMin(value = "0.01", message = "Курс має бути більший за 0")
    private BigDecimal value;

    private Trend trend;

    public Rate() {
    }

    public Rate(Currency currency, LocalDate date, BigDecimal value, Trend trend) {
        this.currency = currency;
        this.date = date;
        this.value = value;
        this.trend = trend;
    }

    public Currency getCurrency() {
        return currency;
    }

    public LocalDate getDate() {
        return date;
    }

    public BigDecimal getValue() {
        return value;
    }

    public Trend getTrend() {
        return trend;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public void setTrend(Trend trend) {
        this.trend = trend;
    }
}