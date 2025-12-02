package com.bootcamp.micro.person.infraestructure.entrypoints.handler;

import com.bootcamp.micro.person.domain.model.AuthModel;
import com.bootcamp.micro.person.domain.ports.api.AuthServicePort;
import com.bootcamp.micro.person.infraestructure.entrypoints.dto.req.AuthRequest;
import com.bootcamp.micro.person.infraestructure.entrypoints.dto.req.PersonRequest;
import com.bootcamp.micro.person.infraestructure.entrypoints.mapper.PersonDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class AuthHandler {
    private final AuthServicePort authServicePort;
    private final PersonDtoMapper personDtoMapper;

    public Mono<ServerResponse> registerPerson(ServerRequest request) {
        return request.bodyToMono(PersonRequest.class)
                .map(personDtoMapper::reqToModel)
                .flatMap(authServicePort::registerPerson)
                .map(personDtoMapper::modelToResponse)
                .flatMap(person -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(person));
    }

    public Mono<ServerResponse> authenticateUser(ServerRequest request) {
        return request.bodyToMono(AuthRequest.class)
                .map(dto -> new AuthModel(dto.getEmail(), dto.getPassword()))
                .flatMap(authServicePort::authenticateUser)
                .flatMap(token -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(token));
    }
}