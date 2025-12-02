package com.bootcamp.micro.person.domain.ports.spi;

import com.bootcamp.micro.person.domain.model.PersonModel;
import reactor.core.publisher.Mono;

public interface PersonPersistencePort {
    Mono<PersonModel> findById(Long id);
}
