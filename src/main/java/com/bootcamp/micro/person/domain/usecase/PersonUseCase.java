package com.bootcamp.micro.person.domain.usecase;

import com.bootcamp.micro.person.domain.exception.NotFoundException;
import com.bootcamp.micro.person.domain.exception.ValidationException;
import com.bootcamp.micro.person.domain.model.PersonModel;
import com.bootcamp.micro.person.domain.ports.api.PersonServicePort;
import com.bootcamp.micro.person.domain.ports.spi.PersonPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import static com.bootcamp.micro.person.domain.exception.error.CommonErrorCode.INVALID_INPUT;
import static com.bootcamp.micro.person.domain.exception.error.CommonErrorCode.USER_NOT_FOUND;

@Service
@RequiredArgsConstructor
public class PersonUseCase implements PersonServicePort {
    private final PersonPersistencePort persistencePort;

    @Override
    public Mono<PersonModel> findPersonById(Long id) {
        return persistencePort.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException(USER_NOT_FOUND)));
    }
}
