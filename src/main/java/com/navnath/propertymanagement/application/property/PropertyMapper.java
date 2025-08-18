package com.navnath.propertymanagement.application.property;

import com.navnath.propertymanagement.api.dto.request.PropertyRequest;
import com.navnath.propertymanagement.api.dto.response.PropertyResponse;
import com.navnath.propertymanagement.domain.entity.Property;
import org.springframework.stereotype.Component;

@Component
public class PropertyMapper {

    public static Property from(PropertyRequest request) {
        return Property.builder()
                .name(request.name())
                .city(request.city())
                .state(request.state())
                .country(request.country())
                .build();
    }

    public static PropertyResponse toResponse(final Property property) {
        return new PropertyResponse(
                property.getId(),
                property.getName(),
                property.getCity(),
                property.getState(),
                property.getCountry(),
                property.getCreatedOn(),
                property.getUpdatedOn()
        );
    }

    public static Property updateFrom(final Property existingProperty, final PropertyRequest request) {
        return existingProperty.toBuilder()
                .name(request.name())
                .city(request.city())
                .state(request.state())
                .country(request.country())
                .build();
    }
}
