package com.microservice.auth.mapper;

import com.microservice.auth.dto.UserDTO;
import com.microservice.auth.jpa.entity.UserEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-07-24T19:46:25-0500",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.11 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserDTO toDTO(UserEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UserDTO.UserDTOBuilder userDTO = UserDTO.builder();

        userDTO.nombres( entity.getFistName() );
        userDTO.apellidos( entity.getLastName() );
        userDTO.numeroDocumento( entity.getNumDocument() );
        userDTO.telefono( entity.getPhone() );
        userDTO.email( entity.getEmail() );
        userDTO.password( entity.getPassword() );
        userDTO.rol( mapRoleToString( entity.getRoles() ) );
        userDTO.id( entity.getId() );

        return userDTO.build();
    }

    @Override
    public UserEntity toEntity(UserDTO dto) {
        if ( dto == null ) {
            return null;
        }

        UserEntity.UserEntityBuilder userEntity = UserEntity.builder();

        userEntity.fistName( dto.getNombres() );
        userEntity.lastName( dto.getApellidos() );
        userEntity.numDocument( dto.getNumeroDocumento() );
        userEntity.phone( dto.getTelefono() );
        userEntity.email( dto.getEmail() );
        userEntity.password( dto.getPassword() );
        userEntity.id( dto.getId() );

        userEntity.roles( mapStringToRole(dto.getRol()) );

        return userEntity.build();
    }
}
