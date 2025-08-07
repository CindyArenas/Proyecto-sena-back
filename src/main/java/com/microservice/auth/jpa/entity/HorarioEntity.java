package com.microservice.auth.jpa.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "horarios")
public class HorarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String dia;

    private String hora;

    @ManyToOne
    @JoinColumn(name = "materia_id")
    private MateriaEntity materia;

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

    public MateriaEntity getMateria() {
        return materia;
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

    public void setMateria(MateriaEntity materia) {
        this.materia = materia;
    }
}
