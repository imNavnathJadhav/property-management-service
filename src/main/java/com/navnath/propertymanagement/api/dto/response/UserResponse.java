package com.navnath.propertymanagement.api.dto.response;

import com.navnath.propertymanagement.domain.common.enums.Role;
import com.navnath.propertymanagement.api.dto.common.IdName;

import java.util.List;

public record UserResponse(
        String id,
        String name,
        String username,
        String email,
        String mobileNo,
        List<Role> role,
        String flatNo,
        IdName floor
) { }