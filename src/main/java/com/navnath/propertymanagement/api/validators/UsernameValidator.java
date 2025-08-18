package com.navnath.propertymanagement.api.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class UsernameValidator implements ConstraintValidator<Username, String> {

    // ✅ only letters, numbers, underscores
    private static final String USERNAME_REGEX = "^[a-zA-Z0-9_]+$";

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true; // @NotBlank will handle empty case
        }
        return value.matches(USERNAME_REGEX);
    }
}
