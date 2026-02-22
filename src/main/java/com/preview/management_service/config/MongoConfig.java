package com.preview.management_service.config;

import com.mongodb.ConnectionString;
import org.bson.UuidRepresentation;
import org.springframework.boot.mongodb.autoconfigure.MongoClientSettingsBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MongoConfig {

    @Bean
    public MongoClientSettingsBuilderCustomizer uuidCustomizer() {
        return builder -> builder
                .uuidRepresentation(UuidRepresentation.STANDARD)
                .applyConnectionString(
                new ConnectionString("mongodb://localhost:27017/management-service")
        );
    }
}
