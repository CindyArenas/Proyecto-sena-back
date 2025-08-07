package com.microservice.auth.controller;

import com.microservice.auth.dto.MateriaDTO;
import com.microservice.auth.service.IMateriaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/materias")
public class MateriaController {

    @Autowired
    private IMateriaService materiaService;

    @GetMapping
    public List<MateriaDTO> obtenerMaterias() {
        return materiaService.obtenerMaterias();
    }

    @PostMapping
    public MateriaDTO crearMateria(@RequestBody MateriaDTO materiaDTO) {
        return materiaService.guardarMateria(materiaDTO);
    }

    @GetMapping("/{id}")
    public MateriaDTO obtenerMateriaPorId(@PathVariable Long id) {
        return materiaService.obtenerMateriaPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarMateria(@PathVariable Long id) {
        materiaService.eliminarMateria(id);
    }
}
