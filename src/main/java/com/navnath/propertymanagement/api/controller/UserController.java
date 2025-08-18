package com.navnath.propertymanagement.api.controller;

import com.navnath.propertymanagement.api.constants.ApiPaths;
import com.navnath.propertymanagement.api.dto.request.CreateUserRequest;
import com.navnath.propertymanagement.api.dto.response.UserResponse;
import com.navnath.propertymanagement.api.util.ResponseUtil;
import com.navnath.propertymanagement.api.validators.PlainText;
import com.navnath.propertymanagement.api.validators.Username;
import com.navnath.propertymanagement.api.validators.ValidMongoId;
import com.navnath.propertymanagement.application.user.UserFacade;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(ApiPaths.USERS)
@RequiredArgsConstructor
public class UserController {
    private final UserFacade userFacade;

    @PostMapping()
    public Mono<ResponseEntity<UserResponse>> createUser(@RequestBody @Valid final CreateUserRequest request) {
        return userFacade.createUser(request)
                .map(ResponseUtil::createdUserResponse);
    }

    @PutMapping("/{id}")
    public Mono<UserResponse> update(@PathVariable @ValidMongoId("Invalid user id") final String id, @RequestBody @Valid final CreateUserRequest request) {
        return userFacade.update(id, request);
    }

    @GetMapping("/{id}")
    public Mono<UserResponse> get(@PathVariable @ValidMongoId("Invalid user id") final String id) {
        return userFacade.get(id);
    }

    @GetMapping
    public Flux<UserResponse> getAll() {
        return userFacade.getAll();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable @ValidMongoId("Invalid user id") final String id) {
        return userFacade.delete(id);
    }

    @GetMapping("/check-username")
    public Mono<Boolean> checkUsername(
            @RequestParam
            @NotBlank(message = "Username is required")
            @Size(min = 3, max = 20, message = "Username must be between 3 and 20 characters")
            @Username(message = "Username may only contain letters, numbers, and underscores")
            final String username
    ) {
        return userFacade.checkUsername(username);
    }

    @GetMapping("/search")
    public String search(
            @RequestParam
            @NotBlank(message = "Query is required")
            @PlainText(fieldName = "Query")
            String q
    ) {
        return "Searching for: " + q;
    }
}
