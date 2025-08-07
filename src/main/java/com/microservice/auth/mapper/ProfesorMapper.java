package com.microservice.auth.mapper;

import com.microservice.auth.dto.ProfesorDTO;
import com.microservice.auth.jpa.entity.ProfesorEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProfesorMapper {
    ProfesorDTO toDto(ProfesorEntity entity);
    ProfesorEntity toEntity(ProfesorDTO dto);
}
