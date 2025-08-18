package com.navnath.propertymanagement.api.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = UsernameValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface Username {
    String message() default "Username can only contain letters, numbers, and underscores";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
