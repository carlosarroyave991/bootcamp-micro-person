package com.bootcamp.micro.person.infraestructure.entrypoints.handler;

import com.bootcamp.micro.person.domain.ports.api.PersonServicePort;
import com.bootcamp.micro.person.infraestructure.entrypoints.mapper.PersonDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class PersonHandler {
    private final PersonServicePort personServicePort;
    private final PersonDtoMapper personDtoMapper;

    public Mono<ServerResponse> findPersonById(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));
        
        return personServicePort.findPersonById(id)
                .map(personDtoMapper::modelToResponse)
                .flatMap(person -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(person));
    }
}