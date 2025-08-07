package com.microservice.auth.dto;

import java.util.List;

public class CursoDTO {
    private Long id;
    private String nombre;
    private String grado;
    private List<SubjectDTO> materias;

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGrado() {
        return grado;
    }

    public List<SubjectDTO> getMaterias() {
        return materias;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setGrado(String grado) {
        this.grado = grado;
    }

    public void setMaterias(List<SubjectDTO> materias) {
        this.materias = materias;
    }
}
