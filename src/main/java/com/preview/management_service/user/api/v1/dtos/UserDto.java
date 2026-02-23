package com.preview.management_service.user.api.v1.dtos;


import java.util.UUID;

public record UserDto(
        UUID id,
        String firstName,
        String lastName,
        String email,
        RoleDto role
) {
}
