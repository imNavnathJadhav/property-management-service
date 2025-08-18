package com.navnath.propertymanagement.application.floor;

import com.navnath.propertymanagement.api.dto.common.IdName;
import com.navnath.propertymanagement.api.dto.request.FloorRequest;
import com.navnath.propertymanagement.api.dto.response.FloorResponse;
import com.navnath.propertymanagement.domain.entity.Building;
import com.navnath.propertymanagement.domain.entity.Floor;
import org.springframework.stereotype.Component;

@Component
public class FloorMapper {

    public static Floor from(FloorRequest request) {
        final Building building = Building.builder()
                .id(request.buildingId())
                .build();

        return Floor.builder()
                .name(request.name())
                .building(building)
                .build();
    }

    public static FloorResponse toResponse(final Floor floor) {
        return new FloorResponse(
                floor.getId(),
                floor.getName(),
                new IdName(
                        floor.getBuilding().getId(),
                        floor.getBuilding().getName()
                ),
                floor.getCreatedOn(),
                floor.getUpdatedOn()
        );
    }

    public static Floor updateFrom(final Floor existingFloor, final FloorRequest request) {
        final Building building = Building.builder().id(request.buildingId()).build();
        return existingFloor.toBuilder()
                .name(request.name())
                .building(building)
                .build();
    }
}
