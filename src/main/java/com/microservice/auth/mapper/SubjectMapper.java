package com.microservice.auth.mapper;

import com.microservice.auth.dto.SubjectDTO;
import com.microservice.auth.jpa.entity.MateriaEntity;

import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {ProfesorMapper.class})
public interface SubjectMapper {

    @Mapping(source = "profesor.id", target = "profesorId")
    @Mapping(source = "profesor.nombre", target = "profesorNombre")
    SubjectDTO toDto(MateriaEntity entity);

    @Mapping(target = "profesor", ignore = true) // se asignará manualmente en el service
    @Mapping(target = "curso", ignore = true) // igual
    MateriaEntity toEntity(SubjectDTO dto);
}
