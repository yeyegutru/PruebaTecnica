package com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.adapters;

import com.pruebatecnica.aplicacionbancaria.domain.model.Prestamo;
import com.pruebatecnica.aplicacionbancaria.domain.ports.PuertoPrestamoRepository;
import com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.jpa.PrestamoJpaRepository;
import com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.mapper.PrestamoPersistenceMapper;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PrestamoRepositoryAdapter implements PuertoPrestamoRepository {
    private final PrestamoJpaRepository repo;

    public PrestamoRepositoryAdapter(PrestamoJpaRepository repo) {
        this.repo = repo;
    }

    @Override
    public Prestamo save(Prestamo prestamo) {
        var save = repo.save(PrestamoPersistenceMapper.toEntity(prestamo));
        return PrestamoPersistenceMapper.toDomain(save);
    }

    @Override
    public Optional<Prestamo> findById(Long id) {
        return repo.findById(id).map(PrestamoPersistenceMapper::toDomain);
    }

    @Override
    public List<Prestamo> findByUserId(Long userId) {
    return repo.findByUsuarioId(userId).stream().toList();
    }

    @Override
    public List<Prestamo> findAll() {
        return repo.findAll().stream().map(PrestamoPersistenceMapper::toDomain).toList();

    }


}
