package com.navnath.propertymanagement.application.floor;

import com.navnath.propertymanagement.api.dto.request.FloorRequest;
import com.navnath.propertymanagement.api.dto.response.FloorResponse;
import com.navnath.propertymanagement.domain.entity.Floor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class FloorFacade {
    private final FloorApplicationService floorService;

    public Mono<String> add(final FloorRequest request) {
        return floorService.add(request)
                .map(Floor::getId);
    }

    public Mono<FloorResponse> update(final String id, final FloorRequest request) {
        return floorService.update(id, request)
                .map(FloorMapper::toResponse);
    }

    public Mono<FloorResponse> get(final String id) {
        return floorService.findById(id)
                .map(FloorMapper::toResponse);
    }

    public Flux<FloorResponse> getAll() {
        return floorService.findAll()
                .map(FloorMapper::toResponse);
    }

    public Mono<Void> delete(final String id) {
        return floorService.delete(id);
    }
}
