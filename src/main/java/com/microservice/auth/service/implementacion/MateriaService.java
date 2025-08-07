package com.microservice.auth.service.implementacion;

import com.microservice.auth.dto.MateriaDTO;
import com.microservice.auth.jpa.entity.MateriaEntity;
import com.microservice.auth.mapper.MateriaMapper;
import com.microservice.auth.jpa.repository.MateriaRepository;
import com.microservice.auth.service.IMateriaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MateriaService implements IMateriaService {

    @Autowired
    private MateriaRepository materiaRepository;

    @Autowired
    private MateriaMapper materiaMapper;

    public MateriaService(MateriaRepository materiaRepository) {
        this.materiaRepository = materiaRepository;
    }

    @Override
    public List<MateriaDTO> obtenerMaterias() {
        return materiaRepository.findAll()
                .stream()
                .map(materiaMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public MateriaDTO guardarMateria(MateriaDTO materiaDTO) {
        MateriaEntity entity = materiaMapper.toEntity(materiaDTO);
        MateriaEntity guardada = materiaRepository.save(entity);
        return materiaMapper.toDto(guardada);
    }

    @Override
    public void eliminarMateria(Long id) {
        materiaRepository.deleteById(id);
    }

    @Override
    public MateriaDTO obtenerMateriaPorId(Long id) {
        Optional<MateriaEntity> materia = materiaRepository.findById(id);
        return materia.map(materiaMapper::toDto).orElse(null);
    }
}
