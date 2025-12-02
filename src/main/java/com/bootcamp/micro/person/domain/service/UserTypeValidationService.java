package com.bootcamp.micro.person.domain.service;

import com.bootcamp.micro.person.domain.model.enums.UserRole;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class UserTypeValidationService {
    // Verifica si el tipoUsuario pertenece a los valores definidos en el enum
    public boolean isValidUserType(UserRole userRole) {
        if (userRole == null) {
            return false;
        }
        return Arrays.stream(UserRole.values())
                .anyMatch(tipo -> tipo == userRole);
    }
}
