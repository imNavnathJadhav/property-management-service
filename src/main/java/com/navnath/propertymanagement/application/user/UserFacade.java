package com.navnath.propertymanagement.application.user;

import com.navnath.propertymanagement.api.dto.request.CreateUserRequest;
import com.navnath.propertymanagement.api.dto.response.UserResponse;
import com.navnath.propertymanagement.domain.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class UserFacade {
    final UserApplicationService userService;

    public Mono<String> createUser(final CreateUserRequest request) {
        return userService.save(request)
                .map(User::getId);
    }

    public Mono<UserResponse> update(final String userId, final CreateUserRequest request) {
        return userService.update(userId, request)
                .map(UserMapper::toResponse);
    }

    public Mono<UserResponse> get(final String id) {
        return userService.findById(id)
                .map(UserMapper::toResponse);
    }

    public Flux<UserResponse> getAll() {
        return userService.findAll()
                .map(UserMapper::toResponse);
    }

    public Mono<Void> delete(final String id) {
        return userService.deleteUser(id);
    }

    public Mono<Boolean> checkUsername(final String username) {
        return userService.existsByUsername(username);
    }
}
