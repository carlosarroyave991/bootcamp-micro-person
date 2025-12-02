package com.bootcamp.micro.person.application.config;

import com.bootcamp.micro.person.domain.ports.api.AuthServicePort;
import com.bootcamp.micro.person.domain.ports.spi.AuthPersistencePort;
import com.bootcamp.micro.person.domain.service.UserTypeValidationService;
import com.bootcamp.micro.person.domain.usecase.AuthUseCase;
import com.bootcamp.micro.person.infraestructure.adapters.AuthPersistenceAdapter;
import com.bootcamp.micro.person.infraestructure.adapters.r2dbc.repository.PersonRepository;
import com.bootcamp.micro.person.infraestructure.adapters.r2dbc.mapper.PersonEntityMapper;
import com.bootcamp.micro.person.infraestructure.config.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Configuración de Spring para la inyección de dependencias de Technology.
 */
@Configuration
@RequiredArgsConstructor
public class AuthCasesConfig {
    private final PersonRepository repository;
    private final PersonEntityMapper entityMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final UserTypeValidationService userTypeValidationService;

    /**
     * Crea el adaptador de persistencia que implementa el puerto de salida.
     */
    @Bean
    public AuthPersistencePort authPersistencePort() {
        return new AuthPersistenceAdapter(repository, entityMapper);
    }

    /**
     * Crea el caso de uso que implementa el puerto de entrada.
     */
    @Bean
    public AuthServicePort authServicePort(AuthPersistencePort authPersistencePort) {
        return new AuthUseCase(authPersistencePort, jwtUtil, passwordEncoder, userTypeValidationService);
    }
}