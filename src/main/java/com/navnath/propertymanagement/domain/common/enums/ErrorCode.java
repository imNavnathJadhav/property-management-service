package com.navnath.propertymanagement.domain.common.enums;

public enum ErrorCode {
    BUILDING_NOT_FOUND,
    BUILDING_ALREADY_EXISTS,
    PROPERTY_NOT_FOUND,
    PROPERTY_ALREADY_EXISTS,
    FLOOR_NOT_FOUND,
    FLOOR_ALREADY_EXISTS,
    USERNAME_ALREADY_EXISTS,
    FLAT_ALREADY_ALLOCATED,
    USER_NOT_FOUND;

    public String code() {
        return name();
    }
}