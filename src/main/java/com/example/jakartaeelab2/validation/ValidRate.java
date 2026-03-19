package com.example.jakartaeelab2.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * Custom validation for Rate object.
 */
@Documented
@Constraint(validatedBy = RateValidator.class)
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidRate {
    String message() default "Некоректні дані курсу";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}