package com.microservice.auth.service.implementacion;

import com.microservice.auth.dto.HorarioDTO;
import com.microservice.auth.jpa.entity.HorarioEntity;
import com.microservice.auth.jpa.entity.MateriaEntity;
import com.microservice.auth.mapper.HorarioMapper;
import com.microservice.auth.jpa.repository.HorarioRepository;
import com.microservice.auth.jpa.repository.MateriaRepository;
import com.microservice.auth.service.implementacion.HorarioService;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HorarioServiceImpl implements HorarioService {

    @Autowired
    private HorarioRepository horarioRepository;

    @Autowired
    private MateriaRepository materiaRepository;

    @Autowired
    private HorarioMapper horarioMapper;

    @Override
    public HorarioDTO crearHorario(HorarioDTO dto) {
        MateriaEntity materia = materiaRepository.findById(dto.getMateriaId())
                .orElseThrow(() -> new RuntimeException("Materia no encontrada"));

        HorarioEntity entity = horarioMapper.toEntity(dto, materia);
        return horarioMapper.toDTO(horarioRepository.save(entity));
    }

    @Override
    public List<HorarioDTO> obtenerTodos() {
        return horarioRepository.findAll()
                .stream()
                .map(horarioMapper::toDTO)
                .collect(Collectors.toList());
    }


    public void deleteHorarioById(Long id) {
        if (!horarioRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Horario no encontrado con id: " + id);
        }
        horarioRepository.deleteById(id);
    }
}
