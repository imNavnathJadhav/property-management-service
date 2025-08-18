package com.navnath.propertymanagement.api.dto.response;

import com.navnath.propertymanagement.api.dto.common.IdName;

import java.time.LocalDateTime;

public record BuildingResponse(
        String id,
        String name,
        IdName property,
        LocalDateTime createdOn,
        LocalDateTime updatedOn
) {}