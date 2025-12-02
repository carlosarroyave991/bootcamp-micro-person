package com.bootcamp.micro.person.domain.ports.api;

import com.bootcamp.micro.person.domain.model.AuthModel;
import com.bootcamp.micro.person.domain.model.PersonModel;
import com.bootcamp.micro.person.domain.model.TokenModel;
import reactor.core.publisher.Mono;

public interface AuthServicePort {
    Mono<TokenModel> authenticateUser(AuthModel model);
    Mono<PersonModel> registerPerson(PersonModel model);
}
