package com.navnath.propertymanagement.api.dto.request;

import jakarta.validation.constraints.NotBlank;

public record PropertyRequest(
        @NotBlank(message = "Name is required") String name,
        @NotBlank(message = "City is required") String city,
        @NotBlank(message = "State is required") String state,
        @NotBlank(message = "Country is required") String country
) { }
