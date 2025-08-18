package com.navnath.propertymanagement.application.user;

import com.navnath.propertymanagement.api.dto.request.CreateUserRequest;
import com.navnath.propertymanagement.domain.common.enums.ErrorCode;
import com.navnath.propertymanagement.domain.common.exception.ResourceNotFoundException;
import com.navnath.propertymanagement.domain.entity.User;
import com.navnath.propertymanagement.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserApplicationService {
    final UserRepository userRepository;
    final UserValidator userValidator;

    @Transactional
    public Mono<User> save(final CreateUserRequest request) {
        return userValidator.validateCreateUser(request)
                .then(Mono.fromSupplier(() -> UserMapper.from(request)))
                .flatMap(userRepository::save);
    }

    public Mono<User> update(final String userId, final CreateUserRequest request) {
        return userValidator.validateUpdateUser(userId, request)
                .then(userRepository.findById(userId))
                .map(existing -> UserMapper.updateFrom(existing, request))
                .flatMap(userRepository::save);
    }

    public Mono<Void> deleteUser(final String id) {
        return findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException(ErrorCode.USER_NOT_FOUND, id, "User")))
                .map(User::getId)
                .flatMap(userRepository::deleteById);
    }

    public Mono<User> findById(final String id) {
        return userRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException(ErrorCode.USER_NOT_FOUND, id, "User")));
    }

    public Flux<User> findAll() {
        return userRepository.findAll();
    }

    public Mono<Void> delete(final String id) {
        return userRepository.deleteById(id);
    }

    public Mono<Boolean> existsByUsername(final String username) {
        return userRepository.existsByUsername(username);
    }
}
