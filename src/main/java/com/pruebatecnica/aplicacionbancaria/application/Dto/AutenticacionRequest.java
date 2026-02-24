package com.pruebatecnica.aplicacionbancaria.application.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AutenticacionRequest(
        @NotBlank String username,
         @NotBlank String password
) {
}
