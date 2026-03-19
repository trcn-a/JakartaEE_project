package com.example.jakartaeelab2.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Validator for checking the correctness of a currency code.
 * Ensures that the value matches the ISO-like format:
 * exactly 3 uppercase Latin letters (e.g., USD, EUR).
 */
public class CurrencyCodeValidator implements ConstraintValidator<ValidCurrencyCode, String> {

    /**
     * Validates the given currency code.
     *
     * @param value   the currency code to validate
     * @param context validation context
     * @return true if the value is valid
     * false otherwise
     */
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        return value.matches("^[A-Z]{3}$");
    }
}