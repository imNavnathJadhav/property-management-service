package com.navnath.propertymanagement.api.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PlainTextValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface PlainText {
    String fieldName(); // 👈 pass "Name", "Query", etc.

    String message() default "{fieldName} can only contain letters, numbers, spaces, and punctuation (.,!?'\"), length must be 1–200 characters";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
