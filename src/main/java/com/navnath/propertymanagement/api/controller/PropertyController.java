package com.navnath.propertymanagement.api.controller;

import com.navnath.propertymanagement.api.constants.ApiPaths;
import com.navnath.propertymanagement.api.dto.request.PropertyRequest;
import com.navnath.propertymanagement.api.dto.response.PropertyResponse;
import com.navnath.propertymanagement.api.util.ResponseUtil;
import com.navnath.propertymanagement.api.validators.ValidMongoId;
import com.navnath.propertymanagement.application.property.PropertyFacade;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(ApiPaths.PROPERTIES)
@RequiredArgsConstructor
public class PropertyController {

    private final PropertyFacade propertyFacade;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ResponseEntity<PropertyResponse>> add(@Valid @RequestBody final PropertyRequest request) {
        return propertyFacade.add(request)
                .map(ResponseUtil::createdPropertyResponse);
    }

    @GetMapping()
    public Flux<PropertyResponse> getAll() {
        return propertyFacade.findAll();
    }

    @PutMapping("/{id}")
    public Mono<PropertyResponse> update(@PathVariable @ValidMongoId("Invalid property id") String id, @Valid @RequestBody final PropertyRequest request) {
        return propertyFacade.update(id, request);
    }

    @GetMapping("/{id}")
    public Mono<PropertyResponse> getById(@PathVariable @ValidMongoId("Invalid property id") final String id) {
        return propertyFacade.findById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable @ValidMongoId("Invalid property id") final String id) {
        return propertyFacade.delete(id);
    }
}
