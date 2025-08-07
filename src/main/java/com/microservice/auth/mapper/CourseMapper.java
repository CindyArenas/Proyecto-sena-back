package com.microservice.auth.mapper;
import com.microservice.auth.jpa.entity.CursoEntity;


import com.microservice.auth.dto.CursoDTO;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring", uses = {SubjectMapper.class})
public interface CourseMapper {
    CursoDTO toDto(CursoEntity entity);
    CursoEntity toEntity(CursoDTO dto);
    List<CursoDTO> toDtoList(List<CursoEntity> entities);
}
