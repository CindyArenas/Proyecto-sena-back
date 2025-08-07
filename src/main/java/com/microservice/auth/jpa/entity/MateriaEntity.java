package com.microservice.auth.jpa.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "materias")
public class MateriaEntity {

    @OneToMany(mappedBy = "materia", cascade = CascadeType.ALL)
    private List<HorarioEntity> horarios = new ArrayList<>();

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @ManyToOne
    @JoinColumn(name = "profesor_id")
    private ProfesorEntity profesor;

    @ManyToOne
    @JoinColumn(name = "curso_id")
    private CursoEntity curso;

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public ProfesorEntity getProfesor() {
        return profesor;
    }

    public CursoEntity getCurso() {
        return curso;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setProfesor(ProfesorEntity profesor) {
        this.profesor = profesor;
    }

    public void setCurso(CursoEntity curso) {
        this.curso = curso;
    }

    public List<HorarioEntity> getHorarios() {
        return horarios;
    }

    public void setHorarios(List<HorarioEntity> horarios) {
        this.horarios = horarios;
    }
}
