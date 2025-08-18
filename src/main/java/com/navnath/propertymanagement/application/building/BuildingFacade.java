package com.navnath.propertymanagement.application.building;

import com.navnath.propertymanagement.api.dto.request.BuildingRequest;
import com.navnath.propertymanagement.api.dto.response.BuildingResponse;
import com.navnath.propertymanagement.domain.entity.Building;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class BuildingFacade {
    private final BuildingApplicationService buildingService;

    public Mono<String> add(final BuildingRequest request) {
        return buildingService.add(request)
                .map(Building::getId);
    }

    public Mono<BuildingResponse> update(final String id, final BuildingRequest request) {
        return buildingService.update(id, request)
                .map(BuildingMapper::toResponse);
    }

    public Mono<BuildingResponse> get(final String id) {
        return buildingService.findById(id)
                .map(BuildingMapper::toResponse);
    }

    public Flux<BuildingResponse> getAll() {
        return buildingService.findAll()
                .map(BuildingMapper::toResponse);
    }

    public Mono<Void> delete(final String id) {
        return buildingService.delete(id);
    }
}
