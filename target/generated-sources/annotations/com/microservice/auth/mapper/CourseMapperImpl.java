package com.microservice.auth.mapper;

import com.microservice.auth.dto.CursoDTO;
import com.microservice.auth.dto.SubjectDTO;
import com.microservice.auth.jpa.entity.CursoEntity;
import com.microservice.auth.jpa.entity.MateriaEntity;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-07-24T19:46:25-0500",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.11 (Oracle Corporation)"
)
@Component
public class CourseMapperImpl implements CourseMapper {

    @Autowired
    private SubjectMapper subjectMapper;

    @Override
    public CursoDTO toDto(CursoEntity entity) {
        if ( entity == null ) {
            return null;
        }

        CursoDTO cursoDTO = new CursoDTO();

        cursoDTO.setId( entity.getId() );
        cursoDTO.setNombre( entity.getNombre() );
        cursoDTO.setMaterias( materiaEntityListToSubjectDTOList( entity.getMaterias() ) );

        return cursoDTO;
    }

    @Override
    public CursoEntity toEntity(CursoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        CursoEntity cursoEntity = new CursoEntity();

        cursoEntity.setId( dto.getId() );
        cursoEntity.setNombre( dto.getNombre() );
        cursoEntity.setMaterias( subjectDTOListToMateriaEntityList( dto.getMaterias() ) );

        return cursoEntity;
    }

    @Override
    public List<CursoDTO> toDtoList(List<CursoEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<CursoDTO> list = new ArrayList<CursoDTO>( entities.size() );
        for ( CursoEntity cursoEntity : entities ) {
            list.add( toDto( cursoEntity ) );
        }

        return list;
    }

    protected List<SubjectDTO> materiaEntityListToSubjectDTOList(List<MateriaEntity> list) {
        if ( list == null ) {
            return null;
        }

        List<SubjectDTO> list1 = new ArrayList<SubjectDTO>( list.size() );
        for ( MateriaEntity materiaEntity : list ) {
            list1.add( subjectMapper.toDto( materiaEntity ) );
        }

        return list1;
    }

    protected List<MateriaEntity> subjectDTOListToMateriaEntityList(List<SubjectDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<MateriaEntity> list1 = new ArrayList<MateriaEntity>( list.size() );
        for ( SubjectDTO subjectDTO : list ) {
            list1.add( subjectMapper.toEntity( subjectDTO ) );
        }

        return list1;
    }
}
