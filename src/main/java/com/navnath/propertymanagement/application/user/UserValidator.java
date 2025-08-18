package com.navnath.propertymanagement.application.user;

import com.navnath.propertymanagement.api.dto.request.CreateUserRequest;
import com.navnath.propertymanagement.application.common.CommonValidator;
import com.navnath.propertymanagement.application.common.ValidationUtils;
import com.navnath.propertymanagement.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class UserValidator {
    private final UserRepository userRepository;
    private final CommonValidator commonValidator;

    public Mono<Void> validateCreateUser(final CreateUserRequest request) {
        return checkUsernameDoesNotExist(request)
                .then(commonValidator.checkFloorExists(request.floorId()))
                .then(checkFlatNotAllocated(request));
    }

    public Mono<Void> validateUpdateUser(final String userId, final CreateUserRequest request) {
        return checkUserExist(userId)
                .then(checkUsernameDoesNotExist(request))
                .then(commonValidator.checkFloorExists(request.floorId()))
                .then(checkFlatNotAllocated(request));
    }

    private Mono<Void> checkUserExist(final String userId) {
        return userRepository.existsById(userId)
                .flatMap(exists -> exists
                        ? Mono.empty()
                        : ValidationUtils.userNotFound(userId)
                );
    }

    private Mono<Void> checkUsernameDoesNotExist(CreateUserRequest request) {
        return userRepository.existsByUsername(request.username())
                .flatMap(exists -> exists
                        ? ValidationUtils.usernameExists(request.username())
                        : Mono.empty()
                );
    }

    private Mono<Void> checkFlatNotAllocated(CreateUserRequest request) {
        return userRepository.existsByFlatNoAndFloor_Id(request.flatNo(), request.floorId())
                .flatMap(allocated -> allocated
                        ? ValidationUtils.flatAllocated(request.flatNo(), request.floorId())
                        : Mono.empty()
                );
    }
}
