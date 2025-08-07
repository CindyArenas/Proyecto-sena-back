package com.microservice.auth.mapper;

import com.microservice.auth.dto.HorarioDTO;
import com.microservice.auth.jpa.entity.HorarioEntity;
import com.microservice.auth.jpa.entity.MateriaEntity;
import org.springframework.stereotype.Component;

@Component
public class HorarioMapper {

    public HorarioDTO toDTO(HorarioEntity entity) {
        HorarioDTO dto = new HorarioDTO();
        dto.setId(entity.getId());
        dto.setDia(entity.getDia());
        dto.setHora(entity.getHora());
        if (entity.getMateria() != null) {
            dto.setMateriaId(entity.getMateria().getId());
            dto.setProfesorId(entity.getMateria().getProfesor().getId());
            dto.setCursoId(entity.getMateria().getCurso().getId());
        }
        return dto;
    }

    public HorarioEntity toEntity(HorarioDTO dto, MateriaEntity materia) {
        HorarioEntity entity = new HorarioEntity();
        entity.setId(dto.getId());
        entity.setDia(dto.getDia());
        entity.setHora(dto.getHora());
        entity.setMateria(materia);
        return entity;
    }
}
