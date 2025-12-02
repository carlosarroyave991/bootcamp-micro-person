package com.bootcamp.micro.person.domain.ports.api;

import com.bootcamp.micro.person.domain.model.PersonModel;
import reactor.core.publisher.Mono;

public interface PersonServicePort {
    Mono<PersonModel> findPersonById(Long id);
}
