package com.navnath.propertymanagement.domain.common.exception;

import com.navnath.propertymanagement.domain.common.enums.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@EqualsAndHashCode(callSuper = true)
@Getter
@AllArgsConstructor
public class ValidationException extends RuntimeException {
    private final String field;
    private final ErrorCode code;
    private final String messageForUser;
    private final String messageForDeveloper;

    public static ValidationException notFound(String field, ErrorCode code, Object id) {
        String userMessage = String.format("The selected %s does not exist.", field);
        String devMessage = String.format("Invalid %sId: %s", field, id);
        return new ValidationException(field, code, userMessage, devMessage);
    }

    public static ValidationException alreadyExists(String field, ErrorCode code, String... identifiers) {
        String userMessage = String.format("A %s with the given details already exists.", field);

        // Developer-friendly message includes all provided identifiers
        String devMessage;
        if (identifiers != null && identifiers.length > 0) {
            devMessage = String.format("%s already exists with details: %s",
                    capitalize(field),
                    joinIdentifiers(identifiers));
        } else {
            devMessage = String.format("%s already exists", capitalize(field));
        }

        return new ValidationException(field, code, userMessage, devMessage);
    }

    private static String joinIdentifiers(String... identifiers) {
        return String.join(", ", identifiers);
    }

    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}