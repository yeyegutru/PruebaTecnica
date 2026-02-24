package com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.adapters;

import com.pruebatecnica.aplicacionbancaria.domain.model.Usuario;
import com.pruebatecnica.aplicacionbancaria.domain.ports.PuertoUsuarioRepository;
import com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.jpa.UsuarioEntity;
import com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.jpa.UsuarioJpaRepository;
import com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.mapper.UsuarioPersistenceMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UsuarioRepositoryAdapter implements PuertoUsuarioRepository {

    private final UsuarioJpaRepository repos;

    public UsuarioRepositoryAdapter(UsuarioJpaRepository repo) {
        this.repos= repo;
    }

    @Override
    public Usuario save(Usuario u) {
        var save = repos.save(UsuarioPersistenceMapper.toEntity(u));
        return UsuarioPersistenceMapper.toDomain(save);
    }

    @Override
    public Optional<Usuario> findByUserName(String name) {
        return repos.findByUsername(name).map(UsuarioPersistenceMapper::toDomain);
    }

    @Override
    public Boolean existsByUserName(String name) {
        return repos.existsByUsername(name);
    }
}
