package com.microservice.auth.jpa.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "profesores")
public class
ProfesorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String correo;

    private String asignatura;

    // Getters
    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getAsignatura() {
        return asignatura;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }
}
