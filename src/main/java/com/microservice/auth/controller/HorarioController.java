package com.microservice.auth.controller;

import com.microservice.auth.dto.HorarioDTO;
import com.microservice.auth.service.implementacion.HorarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/horarios")
public class HorarioController {

    @Autowired
    private HorarioService horarioService;

    @PostMapping
    public HorarioDTO crear(@RequestBody HorarioDTO dto) {
        return horarioService.crearHorario(dto);
    }

    @GetMapping
    public List<HorarioDTO> obtenerTodos() {
        return horarioService.obtenerTodos();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHorario(@PathVariable Long id) {
        horarioService.deleteHorarioById(id);
        return ResponseEntity.noContent().build();
    }
}
