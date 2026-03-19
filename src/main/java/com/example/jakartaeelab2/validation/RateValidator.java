package com.example.jakartaeelab2.validation;

import com.example.jakartaeelab2.model.Rate;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

/**
 * Validator for Rate.
 * Checks that the date is not in the future.
 */
public class RateValidator implements ConstraintValidator<ValidRate, Rate> {

    /**
     * Validates the given {@link Rate} object.
     *
     * @param rate    the rate object to validate
     * @param context validation context
     * @return  true if the object is valid or
     * false otherwise
     */
    @Override
    public boolean isValid(Rate rate, ConstraintValidatorContext context) {
        if (rate == null) {
            return true;
        }

        boolean valid = true;
        context.disableDefaultConstraintViolation();

        if (rate.getDate() != null && rate.getDate().isAfter(LocalDate.now())) {
            context.buildConstraintViolationWithTemplate("Дата курсу не може бути в майбутньому")
                    .addPropertyNode("date")
                    .addConstraintViolation();
            valid = false;
        }

        return valid;
    }
}