package com.microservice.auth.dto;

public class SubjectDTO {
    private Long id;
    private String nombre;
    private Long profesorId;
    private String profesorNombre;

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Long getProfesorId() {
        return profesorId;
    }

    public String getProfesorNombre() {
        return profesorNombre;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setProfesorId(Long profesorId) {
        this.profesorId = profesorId;
    }

    public void setProfesorNombre(String profesorNombre) {
        this.profesorNombre = profesorNombre;
    }
}
