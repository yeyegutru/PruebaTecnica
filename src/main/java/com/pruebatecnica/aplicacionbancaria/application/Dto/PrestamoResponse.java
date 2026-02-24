package com.pruebatecnica.aplicacionbancaria.application.Dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PrestamoResponse(
        Long id,
        Long usuarioId,
        BigDecimal monto,
        int plazoMeses,
        String estado,
        LocalDateTime fechaSolicitud
) {
}
