package com.navnath.propertymanagement.api.dto.request;

import com.navnath.propertymanagement.api.validators.ValidMongoId;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BuildingRequest(

        @NotBlank(message = "Building name is required")
        @Size(min = 2, max = 100, message = "Building name must be between 2 and 100 characters")
        String name,

        @NotBlank(message = "Property id is required")
        @ValidMongoId("Invalid property id")
        String propertyId
) {}