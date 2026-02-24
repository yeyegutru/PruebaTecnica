package com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.jpa;

import com.pruebatecnica.aplicacionbancaria.domain.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrestamoJpaRepository extends JpaRepository<PrestamoEntity, Long>
{
    List<Prestamo> findByUsuarioId(Long id);
}
