package com.microservice.auth.service.implementacion;
import com.microservice.auth.jpa.entity.CursoEntity;


import com.microservice.auth.dto.CursoDTO;
import com.microservice.auth.dto.SubjectDTO;
import com.microservice.auth.jpa.entity.MateriaEntity;
import com.microservice.auth.jpa.entity.ProfesorEntity;
import com.microservice.auth.jpa.repository.CursoRepository;
import com.microservice.auth.jpa.repository.MateriaRepository;
import com.microservice.auth.jpa.repository.ProfesorRepository;
import com.microservice.auth.mapper.CourseMapper;
import com.microservice.auth.mapper.SubjectMapper;
import com.microservice.auth.service.ICourseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements ICourseService {

    private final CursoRepository cursoRepository;
    private final MateriaRepository materiaRepository;
    private final ProfesorRepository profesorRepository;
    private final CourseMapper courseMapper;
    private final SubjectMapper subjectMapper;

    public CourseServiceImpl(CursoRepository cursoRepository,
                             MateriaRepository materiaRepository,
                             ProfesorRepository profesorRepository,
                             CourseMapper courseMapper,
                             SubjectMapper subjectMapper) {
        this.cursoRepository = cursoRepository;
        this.materiaRepository = materiaRepository;
        this.profesorRepository = profesorRepository;
        this.courseMapper = courseMapper;
        this.subjectMapper = subjectMapper;
    }

    @Override
    public List<CursoDTO> getAllCourses() {
        return courseMapper.toDtoList(cursoRepository.findAll());
    }

    @Override
    public CursoDTO createCourse(CursoDTO dto) {
        CursoEntity entity = courseMapper.toEntity(dto);
        return courseMapper.toDto(cursoRepository.save(entity));
    }

    @Override
    public void deleteCourse(Long id) {
        cursoRepository.deleteById(id);
    }

    @Override
    public CursoDTO addSubjectToCourse(Long courseId, SubjectDTO subjectDTO) {
        Optional<CursoEntity> optionalCurso = cursoRepository.findById(courseId);
        Optional<ProfesorEntity> optionalProfesor = profesorRepository.findById(subjectDTO.getProfesorId());

        if (optionalCurso.isEmpty() || optionalProfesor.isEmpty()) {
            throw new RuntimeException("Curso o profesor no encontrado");
        }

        CursoEntity curso = optionalCurso.get();
        ProfesorEntity profesor = optionalProfesor.get();

        MateriaEntity materia = subjectMapper.toEntity(subjectDTO);
        materia.setCurso(curso);
        materia.setProfesor(profesor);

        curso.getMaterias().add(materia);
        cursoRepository.save(curso); // cascada guarda la materia

        return courseMapper.toDto(curso);
    }
}
