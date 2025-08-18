package com.navnath.propertymanagement.domain.repository;

import com.navnath.propertymanagement.domain.entity.Floor;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Mono;

public interface FloorRepository extends ReactiveMongoRepository<Floor, String> {
    Mono<Boolean> existsByNameIgnoreCaseAndBuilding_Id(String name, String buildingId);

    Mono<Boolean> existsByIdNotAndNameIgnoreCaseAndBuilding_Id(final String floorId, final String name, final String buildingId);
}