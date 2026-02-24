package com.pruebatecnica.aplicacionbancaria.application.Mapper;

import com.pruebatecnica.aplicacionbancaria.application.Dto.PrestamoResponse;
import com.pruebatecnica.aplicacionbancaria.domain.model.Prestamo;

public class PrestamoMapper {
    public static PrestamoResponse toResponse(Prestamo prestamo) {
        return new PrestamoResponse(
                prestamo.id(),
                prestamo.usuarioId(),
                prestamo.monto(),
                prestamo.plazoMeses(),
                prestamo.estado().name(),
                prestamo.fechaSolicitud()
        );

    }
}
