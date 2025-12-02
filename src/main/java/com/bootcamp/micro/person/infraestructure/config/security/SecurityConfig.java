package com.bootcamp.micro.person.infraestructure.config.security;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@AllArgsConstructor
@EnableWebFluxSecurity
public class SecurityConfig {
    // Lista blanca de rutas: todas las rutas bajo /api/v1/auth/** serán públicas.
    private static final String[] WHITE_LIST_URL = {"/api/auth/login", "/api/auth/register"};
    private static final String[] WHITE_LIST_OPENAPI = {"/swagger", "/swagger/**", "/api-docs", "/api-docs/**", "/webjars/**"};

    private final JwtAuthenticationWebFilter jwtAuthenticationWebFilter;
    private final CustomLogoutSuccessHandler customLogoutSuccessHandler;


    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(csrf -> csrf.disable())
                // Agregamos el filtro JWT para manejar la validación del token en cada request.
                .addFilterAt(jwtAuthenticationWebFilter, SecurityWebFiltersOrder.AUTHENTICATION)
                .authorizeExchange(exchange -> exchange
                        .pathMatchers(WHITE_LIST_URL).permitAll()
                        .pathMatchers(WHITE_LIST_OPENAPI).permitAll()
                        .pathMatchers("/logout").permitAll()
                        .pathMatchers(HttpMethod.GET, "/api/persons/**").hasAnyRole("participant","tutor", "admin")

                        .anyExchange().authenticated()
                )
                .logout(logout -> logout
                        // Configuramos la URL de logout
                        .logoutUrl("/logout")
                        // Handler simple que responde OK.
                        .logoutSuccessHandler(customLogoutSuccessHandler::logout)
                )
                .build();
    }
}
