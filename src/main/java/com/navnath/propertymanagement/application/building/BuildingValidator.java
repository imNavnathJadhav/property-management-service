package com.navnath.propertymanagement.application.building;

import com.navnath.propertymanagement.api.dto.request.BuildingRequest;
import com.navnath.propertymanagement.application.common.CommonValidator;
import com.navnath.propertymanagement.application.common.ValidationUtils;
import com.navnath.propertymanagement.domain.repository.BuildingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class BuildingValidator {
    private final CommonValidator CommonValidator;
    private final BuildingRepository buildingRepository;

    public Mono<Void> validateCreateBuilding(final BuildingRequest request) {
        return CommonValidator.checkPropertyExists(request.propertyId())
                .then(checkBuildingNameDoesNotExist(request));
    }

    public Mono<Void> validateUpdateBuilding(final BuildingRequest request, final String buildingId) {
        return CommonValidator.checkPropertyExists(request.propertyId())
                .then(CommonValidator.checkBuildingExists(buildingId))
                .then(checkBuildingNameDoesNotExistForUpdate(request, buildingId));
    }

    private Mono<Void> checkBuildingNameDoesNotExist(BuildingRequest request) {
        return buildingRepository.existsByNameIgnoreCaseAndProperty_Id(request.name(), request.propertyId())
                .flatMap(exists -> exists
                        ? ValidationUtils.buildingNameExists(request)
                        : Mono.empty()
                );
    }

    private Mono<Void> checkBuildingNameDoesNotExistForUpdate(BuildingRequest request, String buildingId) {
        return buildingRepository.existsByIdNotAndNameIgnoreCaseAndProperty_Id(buildingId, request.name(), request.propertyId())
                .flatMap(exists -> exists
                        ? ValidationUtils.buildingNameExists(request)
                        : Mono.empty()
                );
    }
}
