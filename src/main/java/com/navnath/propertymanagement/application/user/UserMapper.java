package com.navnath.propertymanagement.application.user;

import com.navnath.propertymanagement.api.dto.common.IdName;
import com.navnath.propertymanagement.api.dto.request.CreateUserRequest;
import com.navnath.propertymanagement.api.dto.response.UserResponse;
import com.navnath.propertymanagement.domain.entity.Floor;
import com.navnath.propertymanagement.domain.entity.User;
import org.springframework.stereotype.Component;

public class UserMapper {
    public static User from(final CreateUserRequest request) {
        final Floor floor = Floor.builder().id(request.floorId()).build();
        return User.builder()
                .name(request.name())
                .username(request.username())
                .password(request.password())
                .role(request.role())
                .mobileNo(request.mobileNo())
                .email(request.email())
                .flatNo(request.flatNo())
                .floor(floor)
                .timeZone(request.timeZone())
                .build();
    }

    public static User updateFrom(final User existing, final CreateUserRequest request) {
        final Floor floor = Floor.builder().id(request.floorId()).build();
        return existing.toBuilder()
                .name(request.name())
                .email(request.email())
                .flatNo(request.flatNo())
                .role(request.role())
                .mobileNo(request.mobileNo())
                .floor(floor)
                .build();
    }

    public static UserResponse toResponse(final User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.getEmail(),
                user.getMobileNo(),
                user.getRole(),
                user.getFlatNo(),
                new IdName(
                        user.getFloor().getId(),
                        user.getFloor().getName()
                )
        );
    }
}
