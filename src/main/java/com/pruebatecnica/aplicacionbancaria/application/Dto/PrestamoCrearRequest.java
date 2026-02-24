package com.pruebatecnica.aplicacionbancaria.application.Dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record PrestamoCrearRequest(
        @NotNull @Positive BigDecimal monto,
        @NotNull @Min(1) @Max(120) Integer plazoMeses)
{
}
