package com.microservice.auth.mapper;

import com.microservice.auth.dto.MateriaDTO;
import com.microservice.auth.jpa.entity.MateriaEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-07-24T19:46:25-0500",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.11 (Oracle Corporation)"
)
@Component
public class MateriaMapperImpl implements MateriaMapper {

    @Override
    public MateriaDTO toDto(MateriaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        MateriaDTO materiaDTO = new MateriaDTO();

        return materiaDTO;
    }

    @Override
    public MateriaEntity toEntity(MateriaDTO dto) {
        if ( dto == null ) {
            return null;
        }

        MateriaEntity materiaEntity = new MateriaEntity();

        return materiaEntity;
    }
}
