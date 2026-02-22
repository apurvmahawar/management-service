package com.preview.management_service.user;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.UUID;

@Document
public record User(
        @Id
        UUID id,
        String name,
        String email,
        Role role
) {

}