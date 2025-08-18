package com.navnath.propertymanagement.api.util;

import com.navnath.propertymanagement.api.constants.ApiPaths;
import org.springframework.http.ResponseEntity;

import java.net.URI;

public class ResponseUtil {

    private static <T> ResponseEntity<T> createdResponse(final String resourcePath, final String id) {
        URI location = URI.create(resourcePath + "/" + id);
        return ResponseEntity.created(location).build();
    }

    public static <T> ResponseEntity<T> createdFloorResponse(final String id) {
        return createdResponse(ApiPaths.FLOORS, id);
    }

    public static <T> ResponseEntity<T> createdBuildingResponse(final String id) {
        return createdResponse(ApiPaths.BUILDINGS, id);
    }

    public static <T> ResponseEntity<T> createdPropertyResponse(final String id) {
        return createdResponse(ApiPaths.PROPERTIES, id);
    }

    public static <T> ResponseEntity<T> createdUserResponse(final String id) {
        return createdResponse(ApiPaths.USERS, id);
    }
}