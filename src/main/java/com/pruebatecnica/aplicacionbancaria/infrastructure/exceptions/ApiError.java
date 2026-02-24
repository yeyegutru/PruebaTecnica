package com.pruebatecnica.aplicacionbancaria.infrastructure.exceptions;

import java.time.Instant;

public record ApiError(
        Instant timeStamp,
        int status,
        String error,
        String mensaje,
        String pathUrl
) {

}
