package com.microservice.auth.controller;

import com.microservice.auth.dto.ProfesorDTO;
import com.microservice.auth.jpa.entity.ProfesorEntity;
import com.microservice.auth.jpa.repository.ProfesorRepository;
import com.microservice.auth.mapper.ProfesorMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profesores")
@CrossOrigin(origins = "*")
public class ProfesorController {

    private final ProfesorRepository profesorRepository;
    private final ProfesorMapper profesorMapper;

    public ProfesorController(ProfesorRepository profesorRepository, ProfesorMapper profesorMapper) {
        this.profesorRepository = profesorRepository;
        this.profesorMapper = profesorMapper;
    }

    // Obtener todos los profesores
    @GetMapping
    public ResponseEntity<List<ProfesorDTO>> getAll() {
        var profesores = profesorRepository.findAll();
        return ResponseEntity.ok(profesores.stream().map(profesorMapper::toDto).toList());
    }

    // Crear un nuevo profesor
    @PostMapping
    public ResponseEntity<ProfesorDTO> create(@RequestBody ProfesorDTO dto) {
        ProfesorEntity entity = profesorMapper.toEntity(dto);
        ProfesorEntity saved = profesorRepository.save(entity);
        return ResponseEntity.ok(profesorMapper.toDto(saved));
    }

    // Eliminar profesor
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        profesorRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfesorDTO> update(
            @PathVariable Long id,
            @RequestBody ProfesorDTO dto
    ) {
        return profesorRepository.findById(id)
                .map(existing -> {
                    existing.setNombre(dto.getNombre());
                    existing.setCorreo(dto.getCorreo());
                    existing.setAsignatura(dto.getAsignatura());
                    ProfesorEntity updated = profesorRepository.save(existing);
                    return ResponseEntity.ok(profesorMapper.toDto(updated));
                })
                .orElse(ResponseEntity.notFound().build());
    }


}
