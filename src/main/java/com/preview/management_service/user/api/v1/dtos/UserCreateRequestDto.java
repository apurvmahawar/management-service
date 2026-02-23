package com.preview.management_service.user.api.v1.dtos;

import jakarta.validation.constraints.Email;

public record UserCreateRequestDto(
        String firstName,
        String lastName,
        @Email String email,
        RoleDto role
) {
}