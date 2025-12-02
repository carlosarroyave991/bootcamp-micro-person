package com.bootcamp.micro.person.domain.usecase;

import com.bootcamp.micro.person.domain.exception.UnauthorizedException;
import com.bootcamp.micro.person.domain.exception.ValidationException;
import com.bootcamp.micro.person.domain.model.AuthModel;
import com.bootcamp.micro.person.domain.model.PersonModel;
import com.bootcamp.micro.person.domain.model.TokenModel;
import com.bootcamp.micro.person.domain.ports.api.AuthServicePort;
import com.bootcamp.micro.person.domain.ports.spi.AuthPersistencePort;
import com.bootcamp.micro.person.domain.service.UserTypeValidationService;
import com.bootcamp.micro.person.infraestructure.config.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import static com.bootcamp.micro.person.domain.exception.error.CommonErrorCode.*;

@RequiredArgsConstructor
public class AuthUseCase implements AuthServicePort {
    private final AuthPersistencePort persistencePort;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final UserTypeValidationService userTypeValidationService;

    @Transactional
    @Override
    public Mono<PersonModel> registerPerson(PersonModel model) {
        if (!userTypeValidationService.isValidUserType(model.getUserRole())){
            return Mono.error(new ValidationException(INVALID_USER_TYPE));
        }
        model.setPassword(passwordEncoder.encode(model.getPassword()));
        return persistencePort.findByEmail(model.getEmail())
                .hasElement()
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.error(new UnauthorizedException(USER_ALREADY_EXISTS));
                    }
                    return persistencePort.register(model);
                });
    }

    @Override
    public Mono<TokenModel> authenticateUser(AuthModel model) {
        return persistencePort.findByEmail(model.getEmail())
                // Verificamos que la contraseña enviada coincida con la encriptada almacenada.
                .filter(user -> passwordEncoder.matches(model.getPassword(), user.getPassword()))
                .map(personModel -> {
                    // Verificamos que la contraseña enviada coincida con la encriptada almacenada.
                    User userDetails = (User) User.builder()
                            .username(personModel.getEmail())
                            .password(personModel.getPassword())
                            .roles(personModel.getUserRole().name())
                            .build();
                    // Generamos el token JWT
                    String token = jwtUtil.generateToken(userDetails);
                    TokenModel tokenModel = new TokenModel();
                    tokenModel.setAccessToken(token);
                    return tokenModel;
                })
                .switchIfEmpty(Mono.error(new UnauthorizedException(INVALID_CREDENTIALS)));
    }
}
