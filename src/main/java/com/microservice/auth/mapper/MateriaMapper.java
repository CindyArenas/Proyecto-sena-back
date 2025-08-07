package com.microservice.auth.mapper;

import com.microservice.auth.dto.MateriaDTO;
import com.microservice.auth.jpa.entity.MateriaEntity;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface MateriaMapper {
    MateriaMapper INSTANCE = Mappers.getMapper(MateriaMapper.class);

    MateriaDTO toDto(MateriaEntity entity);

    MateriaEntity toEntity(MateriaDTO dto);
}
