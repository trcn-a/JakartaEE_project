package com.example.jakartaeelab2.model;

import com.example.jakartaeelab2.validation.ValidCurrencyCode;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Model class representing a currency in the system.
 * Used to store and transfer currency data including its unique identifier,
 * code, and name.
 */
public class Currency {
    private int id;

    @NotBlank(message = "Код валюти обов'язковий")
    @ValidCurrencyCode
    private String code;

    @NotBlank(message = "Назва валюти обов'язкова")
    @Size(min = 2, max = 50, message = "Назва валюти має містити від 2 до 50 символів")
    private String name;


    /**
     * Default constructor.
     */
    public Currency() {
    }

    /**
     * Parameterized constructor.
     *
     * @param id   unique currency identifier
     * @param code currency code
     * @param name currency name
     */
    public Currency(int id, String code, String name) {
        this.id = id;
        this.code = code;
        this.name = name;
    }


    /**
     * Returns the currency ID.
     *
     * @return currency ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the currency code.
     *
     * @return currency code
     */
    public String getCode() {
        return code;
    }

    /**
     * Returns the currency name.
     *
     * @return currency name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the currency ID.
     *
     * @param id unique identifier
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Sets the currency code.
     *
     * @param code currency code
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Sets the currency name.
     *
     * @param name currency name
     */
    public void setName(String name) {
        this.name = name;
    }
}