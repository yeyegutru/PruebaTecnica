package com.pruebatecnica.aplicacionbancaria.domain.ports;

import com.pruebatecnica.aplicacionbancaria.domain.model.Prestamo;
import com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.jpa.PrestamoEntity;

import java.util.List;
import java.util.Optional;

public interface PuertoPrestamoRepository {
    Prestamo save(Prestamo prestamo);
    Optional<Prestamo> findById(Long id);
    List<Prestamo> findByUserId(Long userId);
    List<Prestamo> findAll();

}
