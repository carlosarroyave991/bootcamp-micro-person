package com.bootcamp.micro.person.infraestructure.adapters.r2dbc.mapper;

import com.bootcamp.micro.person.domain.model.PersonModel;
import com.bootcamp.micro.person.domain.model.enums.UserRole;
import com.bootcamp.micro.person.infraestructure.adapters.r2dbc.entity.PersonEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", imports = {UserRole.class})
public interface PersonEntityMapper {
    
    @Mapping(target = "userRole", expression = "java(UserRole.valueOf(entity.getUserRole()))")
    PersonModel toModel(PersonEntity entity);
    
    @Mapping(target = "userRole", expression = "java(model.getUserRole().name())")
    PersonEntity toEntity(PersonModel model);
}
