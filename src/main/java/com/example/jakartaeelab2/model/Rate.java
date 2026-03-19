package com.example.jakartaeelab2.model;

import com.example.jakartaeelab2.validation.ValidRate;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Model class representing an exchange rate.
 * Contains information about a currency rate for a specific date,
 * including its value and trend.
 */
@ValidRate
public class Rate {

    @NotNull(message = "Валюта обов'язкова")
    private Currency currency;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @NotNull(message = "Дата обов'язкова")
    private LocalDate date;

    @NotNull(message = "Курс обов'язковий")
    @DecimalMin(value = "0.0", inclusive = false, message = "Курс має бути більший за 0")
    private BigDecimal value;

    private Trend trend;

    /**
     * Default constructor.
     */
    public Rate() {
    }

    /**
     * Parameterized constructor.
     *
     * @param currency currency
     * @param date     date of the rate
     * @param value    exchange rate value
     * @param trend    rate trend
     */
    public Rate(Currency currency, LocalDate date, BigDecimal value, Trend trend) {
        this.currency = currency;
        this.date = date;
        this.value = value;
        this.trend = trend;
    }

    /**
     * Returns the currency.
     *
     * @return currency
     */
    public Currency getCurrency() {
        return currency;
    }

    /**
     * Returns the date of the rate.
     *
     * @return date
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Returns the exchange rate value.
     *
     * @return rate value
     */
    public BigDecimal getValue() {
        return value;
    }

    /**
     * Returns the trend of the rate.
     *
     * @return trend
     */
    public Trend getTrend() {
        return trend;
    }

    /**
     * Sets the currency.
     *
     * @param currency currency
     */
    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    /**
     * Sets the date of the rate.
     *
     * @param date date
     */
    public void setDate(LocalDate date) {
        this.date = date;
    }

    /**
     * Sets the exchange rate value.
     *
     * @param value rate value
     */
    public void setValue(BigDecimal value) {
        this.value = value;
    }

    /**
     * Sets the trend of the rate.
     *
     * @param trend trend
     */
    public void setTrend(Trend trend) {
        this.trend = trend;
    }
}