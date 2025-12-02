package com.bootcamp.micro.person.application.config;

import com.bootcamp.micro.person.domain.ports.api.PersonServicePort;
import com.bootcamp.micro.person.domain.ports.spi.PersonPersistencePort;
import com.bootcamp.micro.person.domain.usecase.PersonUseCase;
import com.bootcamp.micro.person.infraestructure.adapters.PersonPersistenceAdapter;
import com.bootcamp.micro.person.infraestructure.adapters.r2dbc.mapper.PersonEntityMapper;
import com.bootcamp.micro.person.infraestructure.adapters.r2dbc.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de Spring para la inyección de dependencias de Technology.
 */
@Configuration
@RequiredArgsConstructor
public class PersonCasesConfig {
    private final PersonRepository repository;
    private final PersonEntityMapper entityMapper;

    /**
     * Crea el adaptador de persistencia que implementa el puerto de salida.
     */
    @Bean
    public PersonPersistencePort personPersistencePort(){
        return new PersonPersistenceAdapter(repository, entityMapper);
    }

    /**
     * Crea el caso de uso que implementa el puerto de entrada.
     */
    @Bean
    public PersonServicePort personServicePort(PersonPersistencePort personPersistencePort) {
        return new PersonUseCase(personPersistencePort);
    }
}
