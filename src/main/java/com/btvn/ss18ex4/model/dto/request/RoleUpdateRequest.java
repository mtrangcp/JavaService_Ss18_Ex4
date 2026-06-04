package com.btvn.ss18ex4.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RoleUpdateRequest {
    @NotBlank
    private String role; //ROLE_STAFF, ROLE_USER, ROLE_ADMIN
}