package com.microservice.auth.mapper;

import com.microservice.auth.dto.ProfesorDTO;
import com.microservice.auth.jpa.entity.ProfesorEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-07-24T19:46:25-0500",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.11 (Oracle Corporation)"
)
@Component
public class ProfesorMapperImpl implements ProfesorMapper {

    @Override
    public ProfesorDTO toDto(ProfesorEntity entity) {
        if ( entity == null ) {
            return null;
        }

        ProfesorDTO profesorDTO = new ProfesorDTO();

        profesorDTO.setId( entity.getId() );
        profesorDTO.setNombre( entity.getNombre() );
        profesorDTO.setCorreo( entity.getCorreo() );
        profesorDTO.setAsignatura( entity.getAsignatura() );

        return profesorDTO;
    }

    @Override
    public ProfesorEntity toEntity(ProfesorDTO dto) {
        if ( dto == null ) {
            return null;
        }

        ProfesorEntity profesorEntity = new ProfesorEntity();

        profesorEntity.setId( dto.getId() );
        profesorEntity.setNombre( dto.getNombre() );
        profesorEntity.setCorreo( dto.getCorreo() );
        profesorEntity.setAsignatura( dto.getAsignatura() );

        return profesorEntity;
    }
}
