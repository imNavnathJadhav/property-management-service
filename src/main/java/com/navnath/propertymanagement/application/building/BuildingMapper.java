package com.navnath.propertymanagement.application.building;

import com.navnath.propertymanagement.api.dto.common.IdName;
import com.navnath.propertymanagement.api.dto.request.BuildingRequest;
import com.navnath.propertymanagement.api.dto.response.BuildingResponse;
import com.navnath.propertymanagement.domain.entity.Building;
import com.navnath.propertymanagement.domain.entity.Property;

public class BuildingMapper {

    public static Building from(BuildingRequest request) {
        final Property property = Property.builder().id(request.propertyId()).build();
        return Building.builder()
                .name(request.name())
                .property(property)
                .build();
    }

    public static BuildingResponse toResponse(final Building building) {
        return new BuildingResponse(
                building.getId(),
                building.getName(),
                new IdName(
                        building.getProperty().getId(),
                        building.getProperty().getName()
                ),
                building.getCreatedOn(),
                building.getUpdatedOn()
        );
    }

    public static Building updateFrom(final Building existingBuilding, final BuildingRequest request) {
        final Property property = Property.builder().id(request.propertyId()).build();
        return existingBuilding.toBuilder()
                .name(request.name())
                .property(property)
                .build();
    }
}
