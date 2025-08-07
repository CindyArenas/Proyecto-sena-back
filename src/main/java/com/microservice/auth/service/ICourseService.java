package com.microservice.auth.service;

import com.microservice.auth.dto.CursoDTO;
import com.microservice.auth.dto.SubjectDTO;

import java.util.List;

public interface ICourseService {
    List<CursoDTO> getAllCourses();
    CursoDTO createCourse(CursoDTO dto);
    void deleteCourse(Long id);
    CursoDTO addSubjectToCourse(Long courseId, SubjectDTO subjectDTO);
}
