package com.navnath.propertymanagement.api.dto.response;

import java.time.LocalDateTime;

public record PropertyResponse(
        String id,
        String name,
        String city,
        String state,
        String country,
        LocalDateTime createdOn,
        LocalDateTime updatedOn
) { }