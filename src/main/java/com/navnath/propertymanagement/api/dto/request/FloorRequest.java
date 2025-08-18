package com.navnath.propertymanagement.api.dto.request;

import com.navnath.propertymanagement.api.validators.ValidMongoId;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record FloorRequest(

        @NotBlank(message = "Floor name is required")
        @Size(min = 2, max = 50, message = "Floor name must be between 1 and 50 characters")
        String name,

        @NotBlank(message = "Building ID is required")
        @ValidMongoId("Invalid building id")
        String buildingId
) {
}
