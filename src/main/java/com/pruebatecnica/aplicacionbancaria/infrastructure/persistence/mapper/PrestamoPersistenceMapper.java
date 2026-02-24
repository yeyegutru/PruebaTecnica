package com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.mapper;

import com.pruebatecnica.aplicacionbancaria.domain.model.Prestamo;
import com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.jpa.PrestamoEntity;

public class PrestamoPersistenceMapper {
    public static PrestamoEntity toEntity(Prestamo prestamo) {
        if (prestamo == null) {
            return null;
        }
        return new PrestamoEntity(
                prestamo.id(),
                prestamo.usuarioId(),
                prestamo.monto(),
                prestamo.plazoMeses(),
                prestamo.estado(),
                prestamo.fechaSolicitud()

        );

    }
    public static Prestamo toDomain(PrestamoEntity prestamoEntity) {
        if (prestamoEntity == null) {
            return null;
        }
        return new Prestamo(
                prestamoEntity.getId(),
                prestamoEntity.getUsuarioId(),
                prestamoEntity.getMonto(),
                prestamoEntity.getPlazoMeses(),
                prestamoEntity.getEstado(),
                prestamoEntity.getFechaSolicitud()
        );
    }

}
