package com.microservice.auth.dto;

public class HorarioDTO {

    private Long id;
    private String dia;
    private String hora;

    private Long cursoId;
    private Long materiaId;
    private Long profesorId;

    // Getters y Setters

    public Long getId() {
        return id;
    }

    public String getDia() {
        return dia;
    }

    public String getHora() {
        return hora;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public Long getMateriaId() {
        return materiaId;
    }

    public Long getProfesorId() {
        return profesorId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public void setMateriaId(Long materiaId) {
        this.materiaId = materiaId;
    }

    public void setProfesorId(Long profesorId) {
        this.profesorId = profesorId;
    }
}
