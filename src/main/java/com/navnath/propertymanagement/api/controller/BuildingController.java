package com.navnath.propertymanagement.api.controller;

import com.navnath.propertymanagement.api.constants.ApiPaths;
import com.navnath.propertymanagement.api.dto.request.BuildingRequest;
import com.navnath.propertymanagement.api.dto.response.BuildingResponse;
import com.navnath.propertymanagement.api.util.ResponseUtil;
import com.navnath.propertymanagement.api.validators.ValidMongoId;
import com.navnath.propertymanagement.application.building.BuildingFacade;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(ApiPaths.BUILDINGS)
@RequiredArgsConstructor
public class BuildingController {
    final BuildingFacade buildingFacade;

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ResponseEntity<BuildingResponse>> add(@RequestBody @Valid final BuildingRequest request) {
        return buildingFacade.add(request)
                .map(ResponseUtil::createdBuildingResponse);
    }

    @PutMapping("/{id}")
    public Mono<BuildingResponse> update(@PathVariable @ValidMongoId("Invalid building id") String id, @Valid @RequestBody final BuildingRequest request) {
        return buildingFacade.update(id, request);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Mono<BuildingResponse> get(@PathVariable @ValidMongoId("Invalid building id") final String id) {
        return buildingFacade.get(id);
    }

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public Flux<BuildingResponse> getAll() {
        return buildingFacade.getAll();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable @ValidMongoId("Invalid building id") final String id) {
        return buildingFacade.delete(id);
    }
}
