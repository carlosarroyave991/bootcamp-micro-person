package com.bootcamp.micro.person.domain.ports.spi;

import com.bootcamp.micro.person.domain.model.PersonModel;
import reactor.core.publisher.Mono;

public interface AuthPersistencePort {
    Mono<PersonModel>findByEmail(String email);
    Mono<PersonModel>register(PersonModel model);
}
