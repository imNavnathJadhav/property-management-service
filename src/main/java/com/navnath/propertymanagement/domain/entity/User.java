package com.navnath.propertymanagement.domain.entity;

import com.navnath.propertymanagement.domain.common.enums.Role;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder(toBuilder = true)
@Document(collection = "users")
public class User {
    @Id
    private String id;
    private String name;
    private String username;
    private String password;
    private List<Role> role;
    private String mobileNo;
    private String email;
    private String flatNo;

    @DBRef
    private Floor floor;

    private String timeZone;

    @CreatedDate
    private LocalDateTime createdOn;

    @CreatedBy
    private String createdBy;

    @LastModifiedDate
    private LocalDateTime updatedOn;

    @LastModifiedBy
    private String updatedBy;

    @Version
    private Long version;
}
