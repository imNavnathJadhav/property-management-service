package com.navnath.propertymanagement.application.floor;

import com.navnath.propertymanagement.api.dto.request.FloorRequest;
import com.navnath.propertymanagement.application.common.CommonValidator;
import com.navnath.propertymanagement.domain.repository.FloorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import static com.navnath.propertymanagement.application.common.ValidationUtils.floorNameExists;

@Component
@RequiredArgsConstructor
public class FloorValidator {
    private final CommonValidator commonValidator;
    private final FloorRepository floorRepository;

    public Mono<Void> validateCreateFloor(final FloorRequest request) {
        return commonValidator.checkBuildingExists(request.buildingId())
                .then(checkFloorNameDoesNotExist(request));
    }

    public Mono<Void> validateUpdateFloor(final FloorRequest request, final String floorId) {
        return commonValidator.checkBuildingExists(request.buildingId())
                .then(commonValidator.checkFloorExists(floorId))
                .then(checkFloorNameDoesNotExistForUpdate(request, floorId));
    }

    private Mono<Void> checkFloorNameDoesNotExist(FloorRequest request) {
        return floorRepository.existsByNameIgnoreCaseAndBuilding_Id(request.name(), request.buildingId())
                .flatMap(exists -> exists
                        ? floorNameExists(request)
                        : Mono.empty()
                );
    }

    private Mono<Void> checkFloorNameDoesNotExistForUpdate(FloorRequest request, String floorId) {
        return floorRepository.existsByIdNotAndNameIgnoreCaseAndBuilding_Id(floorId, request.name(), request.buildingId())
                .flatMap(exists -> exists
                        ? floorNameExists(request)
                        : Mono.empty()
                );
    }
}
