package com.navnath.propertymanagement.application.property;

import com.navnath.propertymanagement.api.dto.request.PropertyRequest;
import com.navnath.propertymanagement.api.dto.response.PropertyResponse;
import com.navnath.propertymanagement.domain.entity.Property;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class PropertyFacade {
    private final PropertyApplicationService propertyService;

    public Mono<String> add(final PropertyRequest request) {
        return propertyService.add(request)
                .map(Property::getId);
    }

    public Mono<PropertyResponse> update(final String id, final PropertyRequest request) {
        return propertyService.update(id, request)
                .map(PropertyMapper::toResponse);
    }

    public Mono<PropertyResponse> findById(final String id) {
        return propertyService.findById(id)
                .map(PropertyMapper::toResponse);
    }

    public Flux<PropertyResponse> findAll() {
        return propertyService.findAll()
                .map(PropertyMapper::toResponse);
    }

    public Mono<Void> delete(final String id) {
        return propertyService.delete(id);
    }
}