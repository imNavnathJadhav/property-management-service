package com.navnath.propertymanagement.application.floor;

import com.navnath.propertymanagement.api.dto.request.FloorRequest;
import com.navnath.propertymanagement.domain.common.enums.ErrorCode;
import com.navnath.propertymanagement.domain.common.exception.ResourceNotFoundException;
import com.navnath.propertymanagement.domain.entity.Floor;
import com.navnath.propertymanagement.domain.repository.FloorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class FloorApplicationService {

    private final FloorRepository floorRepository;
    private final FloorValidator floorValidator;

    public Mono<Floor> findById(final String id) {
        return floorRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException(ErrorCode.FLOOR_NOT_FOUND, id, "Floor")));
    }

    public Mono<Floor> update(final String id, final FloorRequest request) {
        return floorValidator.validateUpdateFloor(request, id)
                .then(findById(id))
                .map(existing -> FloorMapper.updateFrom(existing, request))
                .flatMap(floorRepository::save);
    }

    public Flux<Floor> findAll() {
        return floorRepository.findAll();
    }

    public Mono<Floor> add(final FloorRequest request) {
        return floorValidator.validateCreateFloor(request)
                .then(Mono.fromSupplier(() -> FloorMapper.from(request)))
                .flatMap(floorRepository::save);
    }

    public Mono<Void> delete(final String id) {
        return findById(id)
                .map(Floor::getId)
                .flatMap(floorRepository::deleteById);
    }
}
