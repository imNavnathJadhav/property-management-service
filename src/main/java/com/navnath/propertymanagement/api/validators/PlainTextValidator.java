package com.navnath.propertymanagement.api.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PlainTextValidator implements ConstraintValidator<PlainText, String> {

    private static final String SAFE_TEXT_REGEX = "^[a-zA-Z0-9\\s.,!?'\"]{1,200}$";
    private String fieldName;

    @Override
    public void initialize(PlainText constraintAnnotation) {
        this.fieldName = constraintAnnotation.fieldName();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true; // let @NotBlank handle required check
        }

        boolean valid = value.matches(SAFE_TEXT_REGEX)
                && !containsMalicious(value.toLowerCase());

        if (!valid) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                    fieldName + " can only contain letters, numbers, spaces, and punctuation (.,!?'\"), length must be 1–200 characters"
            ).addConstraintViolation();
        }

        return valid;
    }

    private boolean containsMalicious(String lower) {
        return lower.contains("<script") || lower.contains("</script>")
                || lower.contains("javascript:")
                || lower.matches(".*on[a-z]+\\s*=.*");
    }
}
