package com.pruebatecnica.aplicacionbancaria.domain.ports;

import com.pruebatecnica.aplicacionbancaria.domain.model.Usuario;

import java.util.Optional;

public interface PuertoUsuarioRepository {
    Usuario  save(Usuario usuario);
    Optional<Usuario>  findByUserName(String name);
    Boolean existsByUserName(String name);
}
