package com.pruebatecnica.aplicacionbancaria.application.Dto;

import jakarta.validation.constraints.NotNull;

public record PrestamoDecisionRequest(
        @NotNull boolean aprobar
) {
}
