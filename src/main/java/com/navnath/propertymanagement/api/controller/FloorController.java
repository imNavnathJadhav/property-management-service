package com.navnath.propertymanagement.api.controller;

import com.navnath.propertymanagement.api.constants.ApiPaths;
import com.navnath.propertymanagement.api.dto.request.FloorRequest;
import com.navnath.propertymanagement.api.dto.response.FloorResponse;
import com.navnath.propertymanagement.api.util.ResponseUtil;
import com.navnath.propertymanagement.api.validators.ValidMongoId;
import com.navnath.propertymanagement.application.floor.FloorFacade;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(ApiPaths.FLOORS)
@RequiredArgsConstructor
public class FloorController {

    private final FloorFacade floorFacade;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ResponseEntity<FloorResponse>> createFloor(@RequestBody @Valid final FloorRequest request) {
        return floorFacade.add(request)
                .map(ResponseUtil::createdFloorResponse);
    }

    @PutMapping("/{id}")
    public Mono<FloorResponse> update(@PathVariable @ValidMongoId("Invalid floor id") String id, @Valid @RequestBody final FloorRequest request) {
        return floorFacade.update(id, request);
    }

    @GetMapping("/{id}")
    public Mono<FloorResponse> getFloor(@PathVariable @ValidMongoId("Invalid floor id") final String id) {
        return floorFacade.get(id);
    }

    @GetMapping
    public Flux<FloorResponse> getAllFloors() {
        return floorFacade.getAll();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable @ValidMongoId("Invalid floor id") final String id) {
        return floorFacade.delete(id);
    }
}
