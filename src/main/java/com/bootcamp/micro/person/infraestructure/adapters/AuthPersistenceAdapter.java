package com.bootcamp.micro.person.infraestructure.adapters;

import com.bootcamp.micro.person.domain.model.PersonModel;
import com.bootcamp.micro.person.domain.ports.spi.AuthPersistencePort;
import com.bootcamp.micro.person.infraestructure.adapters.r2dbc.entity.PersonEntity;
import com.bootcamp.micro.person.infraestructure.adapters.r2dbc.mapper.PersonEntityMapper;
import com.bootcamp.micro.person.infraestructure.adapters.r2dbc.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class AuthPersistenceAdapter implements AuthPersistencePort {
    private final PersonRepository repository;
    private final PersonEntityMapper mapper;

    @Override
    public Mono<PersonModel> findByEmail(String email) {
        return repository.findByEmail(email)
                .map(mapper::toModel);
    }

    @Override
    public Mono<PersonModel> register(PersonModel model) {
        PersonEntity entity = mapper.toEntity(model);
        return repository.save(entity)
                .map(mapper::toModel);
    }
}
