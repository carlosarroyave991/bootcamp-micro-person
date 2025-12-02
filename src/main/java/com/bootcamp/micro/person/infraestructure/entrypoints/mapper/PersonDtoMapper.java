package com.bootcamp.micro.person.infraestructure.entrypoints.mapper;

import com.bootcamp.micro.person.domain.model.PersonModel;
import com.bootcamp.micro.person.domain.model.enums.UserRole;
import com.bootcamp.micro.person.infraestructure.entrypoints.dto.req.PersonRequest;
import com.bootcamp.micro.person.infraestructure.entrypoints.dto.resp.PersonResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", imports = {UserRole.class})
public interface PersonDtoMapper {

    @Mapping(target = "userRole", expression = "java(parseUserRole(requestDto.getUserRole()))")
    PersonModel reqToModel(PersonRequest requestDto);

    PersonResponse modelToResponse(PersonModel model);

    default UserRole parseUserRole(String userRole) {
        if (userRole == null || userRole.trim().isEmpty()) {
            return null;
        }
        try {
            return UserRole.valueOf(userRole.trim().toLowerCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
