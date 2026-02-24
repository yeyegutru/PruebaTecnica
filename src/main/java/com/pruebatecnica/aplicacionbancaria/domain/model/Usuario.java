package com.pruebatecnica.aplicacionbancaria.domain.model;

public record Usuario (
        Long id,
        String userName,
        String password,
        Rol rol
) {}