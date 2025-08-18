package com.navnath.propertymanagement.api.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.bson.types.ObjectId;

public class MongoIdValidator implements ConstraintValidator<ValidMongoId, String> {
    private String message;

    @Override
    public void initialize(ValidMongoId constraintAnnotation) {
        // Use value() if message() is empty, otherwise use message()
        this.message = constraintAnnotation.message().isEmpty()
                ? constraintAnnotation.value()
                : constraintAnnotation.message();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        boolean valid = value != null && ObjectId.isValid(value);

        if (!valid) {
            // Override default violation message
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(message).addConstraintViolation();
        }

        return valid;
    }
}