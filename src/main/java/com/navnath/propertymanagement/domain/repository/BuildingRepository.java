package com.navnath.propertymanagement.domain.repository;

import com.navnath.propertymanagement.domain.entity.Building;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface BuildingRepository extends ReactiveMongoRepository<Building, String> {
    Mono<Boolean> existsByNameIgnoreCaseAndProperty_Id(String name, String propertyId);
    Mono<Boolean> existsByIdNotAndNameIgnoreCaseAndProperty_Id(final String buildingId, final String name, final String propertyId);
}