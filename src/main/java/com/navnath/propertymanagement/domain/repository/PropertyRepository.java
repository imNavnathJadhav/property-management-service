package com.navnath.propertymanagement.domain.repository;

import com.navnath.propertymanagement.domain.entity.Property;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface PropertyRepository extends ReactiveMongoRepository<Property, String> {
    Mono<Boolean> existsByNameIgnoreCaseAndCityIgnoreCaseAndStateIgnoreCaseAndCountryIgnoreCase(final String name, final String city, final String state, final String country);
}