package com.pruebatecnica.aplicacionbancaria.domain.model;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Prestamo(
        Long id,
        Long usuarioId,
        BigDecimal monto,
        Integer plazoMeses,
        EstadoPrestamo estado,
        LocalDateTime fechaSolicitud
) {
}
