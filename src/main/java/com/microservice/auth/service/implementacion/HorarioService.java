package com.microservice.auth.service.implementacion;

import com.microservice.auth.dto.HorarioDTO;
import java.util.List;

public interface HorarioService {
    HorarioDTO crearHorario(HorarioDTO dto);
    List<HorarioDTO> obtenerTodos();
    void deleteHorarioById(Long id);
}