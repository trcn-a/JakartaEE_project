package com.example.jakartaeelab2.model;

import com.example.jakartaeelab2.validation.ValidCurrencyCode;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Currency {
    private int id;

    @NotBlank(message = "Код валюти обов'язковий")
    @ValidCurrencyCode
    private String code;

    @NotBlank(message = "Назва валюти обов'язкова")
    @Size(min = 2, max = 50, message = "Назва валюти має містити від 2 до 50 символів")
    private String name;

    public Currency() {
    }

    public Currency(int id, String code, String name) {
        this.id = id;
        this.code = code;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }
}