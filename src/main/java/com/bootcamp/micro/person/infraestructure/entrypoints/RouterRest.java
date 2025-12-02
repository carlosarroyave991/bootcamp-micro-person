package com.bootcamp.micro.person.infraestructure.entrypoints;

import com.bootcamp.micro.person.infraestructure.entrypoints.handler.AuthHandler;
import com.bootcamp.micro.person.infraestructure.entrypoints.handler.PersonHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    public RouterFunction<ServerResponse> personRoutes(PersonHandler personHandler, AuthHandler authHandler) {
        return route(GET("/api/persons/{id}"), personHandler::findPersonById)
                .andRoute(POST("/api/auth/register"), authHandler::registerPerson)
                .andRoute(POST("/api/auth/login"), authHandler::authenticateUser);
    }
}
