package com.navnath.propertymanagement.application.property;

import com.navnath.propertymanagement.api.dto.request.PropertyRequest;
import com.navnath.propertymanagement.domain.common.enums.ErrorCode;
import com.navnath.propertymanagement.domain.common.exception.ResourceNotFoundException;
import com.navnath.propertymanagement.domain.entity.Property;
import com.navnath.propertymanagement.domain.repository.PropertyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class PropertyApplicationService {

    private final PropertyRepository propertyRepository;
    private final PropertyValidator propertyValidator;

    public Mono<Property> findById(final String id) {
        return propertyRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException(ErrorCode.PROPERTY_NOT_FOUND, id, "Property")));
    }

    public Flux<Property> findAll() {
        return propertyRepository.findAll();
    }

    public Mono<Property> add(final PropertyRequest request) {
        return propertyValidator.validateCreateProperty(request)
                .then(Mono.fromSupplier(() -> PropertyMapper.from(request)))
                .flatMap(propertyRepository::save);
    }

    public Mono<Property> update(final String id, final PropertyRequest request) {
        return propertyValidator.validateUpdateProperty(id, request)
                .then(findById(id))
                .map(existing -> PropertyMapper.updateFrom(existing, request))
                .flatMap(propertyRepository::save);
    }

    public Mono<Void> delete(final String id) {
        return findById(id)
                .map(Property::getId)
                .flatMap(propertyRepository::deleteById);
    }
}