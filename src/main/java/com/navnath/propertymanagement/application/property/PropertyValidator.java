package com.navnath.propertymanagement.application.property;

import com.navnath.propertymanagement.api.dto.request.PropertyRequest;
import com.navnath.propertymanagement.application.common.CommonValidator;
import com.navnath.propertymanagement.application.common.ValidationUtils;
import com.navnath.propertymanagement.domain.repository.PropertyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class PropertyValidator {
    private final PropertyRepository propertyRepository;
    private final CommonValidator CommonValidator;

    public Mono<Void> validateCreateProperty(final PropertyRequest request) {
        return checkPropertyNameDoesNotExist(request);
    }

    public Mono<Void> validateUpdateProperty(final String id, final PropertyRequest request) {
        return CommonValidator.checkPropertyExists(id)
                .then(checkPropertyNameDoesNotExist(request));
    }

    private Mono<Void> checkPropertyNameDoesNotExist(PropertyRequest request) {
        return propertyRepository.existsByNameIgnoreCaseAndCityIgnoreCaseAndStateIgnoreCaseAndCountryIgnoreCase(
                        request.name(),
                        request.city(),
                        request.state(),
                        request.country()
                )
                .flatMap(exists -> exists
                        ? ValidationUtils.propertyExists(request)
                        : Mono.empty()
                );
    }
}
