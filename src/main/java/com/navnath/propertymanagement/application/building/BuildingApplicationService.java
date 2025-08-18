package com.navnath.propertymanagement.application.building;

import com.navnath.propertymanagement.api.dto.request.BuildingRequest;
import com.navnath.propertymanagement.domain.common.enums.ErrorCode;
import com.navnath.propertymanagement.domain.common.exception.ResourceNotFoundException;
import com.navnath.propertymanagement.domain.entity.Building;
import com.navnath.propertymanagement.domain.repository.BuildingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class BuildingApplicationService {
    private final BuildingRepository buildingRepository;
    private final BuildingValidator buildingValidator;

    public Mono<Boolean> existsById(final String buildingId) {
        return buildingRepository.existsById(buildingId);
    }

    public Mono<Building> findById(final String id) {
        return buildingRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException(ErrorCode.BUILDING_NOT_FOUND, id, "Building")));
    }

    public Flux<Building> findAll() {
        return buildingRepository.findAll();
    }

    public Mono<Building> add(final BuildingRequest request) {
        return buildingValidator.validateCreateBuilding(request)
                .then(Mono.fromSupplier(() -> BuildingMapper.from(request)))
                .flatMap(buildingRepository::save);
    }

    public Mono<Building> update(final String id, final BuildingRequest request) {
        return buildingValidator.validateUpdateBuilding(request, id)
                .then(findById(id))
                .map(existing -> BuildingMapper.updateFrom(existing, request))
                .flatMap(buildingRepository::save);
    }

    public Mono<Void> delete(final String id) {
        return findById(id)
                .map(Building::getId)
                .flatMap(buildingRepository::deleteById);
    }
}