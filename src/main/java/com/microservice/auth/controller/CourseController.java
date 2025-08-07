package com.microservice.auth.controller;

import com.microservice.auth.dto.CursoDTO;
import com.microservice.auth.dto.SubjectDTO;
import com.microservice.auth.service.ICourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*") // Puedes ajustar el origen si necesitas seguridad
public class CourseController {

    private final ICourseService courseService;

    public CourseController(ICourseService courseService) {
        this.courseService = courseService;
    }

    // Obtener todos los cursos
    @GetMapping
    public ResponseEntity<List<CursoDTO>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    // Crear un nuevo curso
    @PostMapping
    public ResponseEntity<CursoDTO> createCourse(@RequestBody CursoDTO cursoDTO) {
        return ResponseEntity.ok(courseService.createCourse(cursoDTO));
    }

    // Eliminar curso
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }

    // Agregar materia a un curso
    @PostMapping("/{id}/subjects")
    public ResponseEntity<CursoDTO> addSubject(
            @PathVariable Long id,
            @RequestBody SubjectDTO subjectDTO
    ) {
        return ResponseEntity.ok(courseService.addSubjectToCourse(id, subjectDTO));
    }
}
