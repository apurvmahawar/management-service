package com.preview.management_service.user.api.v1.dtos;

import com.preview.management_service.user.Role;
import jakarta.validation.constraints.Email;

public record UserUpdateRequestDto(
        String firstName,
        String lastName,
        @Email String email,
        RoleDto role
) {
}