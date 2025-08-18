package com.navnath.propertymanagement.api.dto.request;

import com.navnath.propertymanagement.api.validators.PlainText;
import com.navnath.propertymanagement.api.validators.Username;
import com.navnath.propertymanagement.api.validators.ValidMongoId;
import com.navnath.propertymanagement.domain.common.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CreateUserRequest(
        @NotBlank(message = "Name is required")
        @Size(min = 2, message = "Name must be at least 2 characters long")
        @PlainText(fieldName = "Name")
        String name,

        @NotBlank(message = "Username is required")
        @Size(min = 3, max = 20, message = "Username must be between 3 and 20 characters")
        @Username(message = "Username may only contain letters, numbers, and underscores")
        String username,

        @NotBlank(message = "Password is required")
        @Size(min = 8, max = 100, message = "Password must be at least 8 characters")
        String password,

        @NotEmpty(message = "At least one role is required")
        List<Role> role,

        @NotBlank(message = "Mobile number is required")
        String mobileNo,

        @NotBlank(message = "Email address is required")
        @Email(message = "Invalid email format. Please provide a valid email address.")
        String email,

        @NotBlank(message = "Flat No. is required")
        @PlainText(fieldName = "Flat No.")
        String flatNo,

        @NotBlank(message = "Floor id is required")
        @ValidMongoId("Invalid floor id")
        String floorId,

        @PlainText(fieldName = "Timezone")
        String timeZone
) {
}