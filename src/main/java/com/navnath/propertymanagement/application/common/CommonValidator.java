package com.navnath.propertymanagement.application.common;

import com.navnath.propertymanagement.domain.common.enums.ErrorCode;
import com.navnath.propertymanagement.domain.repository.BuildingRepository;
import com.navnath.propertymanagement.domain.repository.FloorRepository;
import com.navnath.propertymanagement.domain.repository.PropertyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import static com.navnath.propertymanagement.application.common.ValidationUtils.notFound;

@Component
@RequiredArgsConstructor
public class CommonValidator {
    private final BuildingRepository buildingRepository;
    private final PropertyRepository propertyRepository;
    private final FloorRepository floorRepository;

    public Mono<Void> checkPropertyExists(final String id) {
        return propertyRepository.existsById(id)
                .flatMap(exists -> !exists ? notFound("property", ErrorCode.PROPERTY_NOT_FOUND, id) : Mono.empty());
    }

    public Mono<Void> checkBuildingExists(final String id) {
        return buildingRepository.existsById(id)
                .flatMap(exists -> !exists ? notFound("building", ErrorCode.BUILDING_NOT_FOUND, id) : Mono.empty());
    }

    public Mono<Void> checkFloorExists(final String id) {
        return floorRepository.existsById(id)
                .flatMap(exists -> !exists ? notFound("floor", ErrorCode.FLOOR_NOT_FOUND, id) : Mono.empty());
    }
}
