package com.navnath.propertymanagement.domain.common.exception;

import com.navnath.propertymanagement.domain.common.enums.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@EqualsAndHashCode(callSuper = true)
@Getter
@AllArgsConstructor
public class ResourceNotFoundException extends RuntimeException {
    private final ErrorCode code;
    private final String id;
    private final String resourceName;

    @Override
    public String getMessage(){
        return String.format("%s with id %s does not exists", resourceName, id);
    }
}
