package com.microservice.auth.jpa.repository;

import com.microservice.auth.jpa.entity.HorarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HorarioRepository extends JpaRepository<HorarioEntity, Long> {
}