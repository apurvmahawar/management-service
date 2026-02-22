package com.preview.management_service.user.api.v1.dtos;

import com.preview.management_service.user.Role;

public record UserDto(
        String name,
        String email,
        Role role
) {
}
