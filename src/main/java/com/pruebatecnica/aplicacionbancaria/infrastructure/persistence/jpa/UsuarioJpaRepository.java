package com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.jpa;

import com.pruebatecnica.aplicacionbancaria.domain.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UsuarioJpaRepository  extends JpaRepository<UsuarioEntity,Long> {
    Optional<UsuarioEntity> findByUsername(String username);
    Boolean existsByUsername(String userName);
}

