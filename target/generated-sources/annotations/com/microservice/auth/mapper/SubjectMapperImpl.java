package com.microservice.auth.mapper;

import com.microservice.auth.dto.SubjectDTO;
import com.microservice.auth.jpa.entity.MateriaEntity;
import com.microservice.auth.jpa.entity.ProfesorEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-07-24T19:46:25-0500",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.11 (Oracle Corporation)"
)
@Component
public class SubjectMapperImpl implements SubjectMapper {

    @Override
    public SubjectDTO toDto(MateriaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        SubjectDTO subjectDTO = new SubjectDTO();

        subjectDTO.setProfesorId( entityProfesorId( entity ) );
        subjectDTO.setProfesorNombre( entityProfesorNombre( entity ) );
        subjectDTO.setId( entity.getId() );
        subjectDTO.setNombre( entity.getNombre() );

        return subjectDTO;
    }

    @Override
    public MateriaEntity toEntity(SubjectDTO dto) {
        if ( dto == null ) {
            return null;
        }

        MateriaEntity materiaEntity = new MateriaEntity();

        materiaEntity.setId( dto.getId() );
        materiaEntity.setNombre( dto.getNombre() );

        return materiaEntity;
    }

    private Long entityProfesorId(MateriaEntity materiaEntity) {
        if ( materiaEntity == null ) {
            return null;
        }
        ProfesorEntity profesor = materiaEntity.getProfesor();
        if ( profesor == null ) {
            return null;
        }
        Long id = profesor.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityProfesorNombre(MateriaEntity materiaEntity) {
        if ( materiaEntity == null ) {
            return null;
        }
        ProfesorEntity profesor = materiaEntity.getProfesor();
        if ( profesor == null ) {
            return null;
        }
        String nombre = profesor.getNombre();
        if ( nombre == null ) {
            return null;
        }
        return nombre;
    }
}
