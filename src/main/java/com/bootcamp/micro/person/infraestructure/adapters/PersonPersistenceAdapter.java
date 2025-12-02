package com.bootcamp.micro.person.infraestructure.adapters;

import com.bootcamp.micro.person.domain.model.PersonModel;
import com.bootcamp.micro.person.domain.ports.spi.PersonPersistencePort;
import com.bootcamp.micro.person.infraestructure.adapters.r2dbc.mapper.PersonEntityMapper;
import com.bootcamp.micro.person.infraestructure.adapters.r2dbc.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class PersonPersistenceAdapter implements PersonPersistencePort {
    private final PersonRepository repository;
    private final PersonEntityMapper mapper;

    @Override
    public Mono<PersonModel> findById(Long id) {
        return repository.findById(id)
                .map(mapper::toModel);
    }
}
