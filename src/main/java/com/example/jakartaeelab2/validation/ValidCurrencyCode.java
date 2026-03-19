package com.example.jakartaeelab2.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * Custom validation annotation for validating currency codes.
 */
@Documented
@Constraint(validatedBy = CurrencyCodeValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidCurrencyCode {

    String message() default "Код валюти має містити рівно 3 великі латинські літери";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}