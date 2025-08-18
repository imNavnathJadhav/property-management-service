package com.navnath.propertymanagement.domain.repository;

import com.navnath.propertymanagement.domain.entity.User;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface UserRepository extends ReactiveMongoRepository<User, String> {
    Mono<Boolean> existsByUsername(final String username);

    Mono<Boolean> existsByFlatNoAndFloor_Id(final String flatNo, final String floorId);
}
