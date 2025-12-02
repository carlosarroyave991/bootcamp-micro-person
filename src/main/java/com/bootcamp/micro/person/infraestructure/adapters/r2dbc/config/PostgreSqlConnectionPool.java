package com.bootcamp.micro.person.infraestructure.adapters.r2dbc.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(PostgresqlConnectionProperties.class)
public class PostgreSqlConnectionPool {
    // Spring Boot manejará automáticamente la configuración de R2DBC
}