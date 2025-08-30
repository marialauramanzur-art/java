package com.bbva.TPIntegrador1.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(basePackages = "com.bbva.TPIntegrador1.repository")
public class MongoConfig {
    // Configuración personalizada de MongoDB si es necesario
}

