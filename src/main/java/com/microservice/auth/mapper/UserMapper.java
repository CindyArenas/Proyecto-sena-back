package com.microservice.auth.mapper;

import com.microservice.auth.dto.UserDTO;
import com.microservice.auth.jpa.entity.UserEntity;
import com.microservice.auth.jpa.entity.RoleEntity;
import com.microservice.auth.jpa.entity.RoleEnum;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;

import java.util.Set;
import java.util.Collections;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mappings({
            @Mapping(source = "fistName", target = "nombres"),
            @Mapping(source = "lastName", target = "apellidos"),
            @Mapping(source = "numDocument", target = "numeroDocumento"),
            @Mapping(source = "phone", target = "telefono"),
            @Mapping(source = "email", target = "email"),
            @Mapping(source = "password", target = "password"),
            @Mapping(source = "roles", target = "rol", qualifiedByName = "mapRoleToString")
    })
    UserDTO toDTO(UserEntity entity);

    @Mappings({
            @Mapping(source = "nombres", target = "fistName"),
            @Mapping(source = "apellidos", target = "lastName"),
            @Mapping(source = "numeroDocumento", target = "numDocument"),
            @Mapping(source = "telefono", target = "phone"),
            @Mapping(source = "email", target = "email"),
            @Mapping(source = "password", target = "password"),
            @Mapping(target = "roles", expression = "java(mapStringToRole(dto.getRol()))")
    })
    UserEntity toEntity(UserDTO dto);

    // ✅ Métodos auxiliares anotados correctamente
    @Named("mapRoleToString")
    default String mapRoleToString(Set<RoleEntity> roles) {
        return roles.stream()
                .findFirst()
                .map(role -> role.getRoleEnum().name())
                .orElse("");
    }

    default Set<RoleEntity> mapStringToRole(String rol) {
        RoleEntity role = new RoleEntity();
        role.setRoleEnum(RoleEnum.valueOf(rol.toUpperCase()));
        return Collections.singleton(role);
    }
}
