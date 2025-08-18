package com.navnath.propertymanagement.application.common;

import com.navnath.propertymanagement.api.dto.request.BuildingRequest;
import com.navnath.propertymanagement.api.dto.request.FloorRequest;
import com.navnath.propertymanagement.api.dto.request.PropertyRequest;
import com.navnath.propertymanagement.domain.common.enums.ErrorCode;
import com.navnath.propertymanagement.domain.common.exception.ValidationException;
import reactor.core.publisher.Mono;

public class ValidationUtils {
    public static Mono<Void> floorNameExists(final FloorRequest request) {
        return alreadyExists(
                "floor",
                ErrorCode.FLOOR_ALREADY_EXISTS,
                String.format("name='%s'", request.name()),
                String.format("buildingId='%s'", request.buildingId())
        );
    }

    public static Mono<Void> buildingNameExists(final BuildingRequest request) {
        return alreadyExists(
                "building",
                ErrorCode.BUILDING_ALREADY_EXISTS,
                String.format("name='%s'", request.name()),
                String.format("propertyId='%s'", request.propertyId())
        );
    }

    public static Mono<Void> usernameExists(final String username) {
        return alreadyExists(
                "username",
                ErrorCode.USERNAME_ALREADY_EXISTS,
                String.format("username='%s'", username)
        );
    }

    public static Mono<Void> userNotFound(final String id) {
        return notFound(
                "userId",
                ErrorCode.USER_NOT_FOUND,
                String.format("userId='%s'", id)
        );
    }

    public static Mono<Void> flatAllocated(final String flatNo, final String floorId) {
        return alreadyExists(
                "flat",
                ErrorCode.FLAT_ALREADY_ALLOCATED,
                String.format("flat='%s'", flatNo),
                String.format("floorId='%s'", floorId)
        );
    }

    public static Mono<Void> propertyExists(final PropertyRequest request) {
        return alreadyExists(
                "property",
                ErrorCode.PROPERTY_ALREADY_EXISTS,
                String.format("propertyName='%s', city='%s', state='%s', country='%s'",
                        request.name(),
                        request.city(),
                        request.state(),
                        request.country()
                )
        );
    }

    public static Mono<Void> notFound(String resource, ErrorCode code, String id) {
        return Mono.error(ValidationException.notFound(resource, code, id));
    }

    public static Mono<Void> alreadyExists(String resource, ErrorCode code, String... details) {
        return Mono.error(ValidationException.alreadyExists(resource, code, details));
    }
}
