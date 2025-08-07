package com.microservice.auth.service;

import com.microservice.auth.dto.MateriaDTO;
import java.util.List;

public interface IMateriaService {
    List<MateriaDTO> obtenerMaterias();
    MateriaDTO guardarMateria(MateriaDTO materiaDTO);
    void eliminarMateria(Long id);
    MateriaDTO obtenerMateriaPorId(Long id);
}
