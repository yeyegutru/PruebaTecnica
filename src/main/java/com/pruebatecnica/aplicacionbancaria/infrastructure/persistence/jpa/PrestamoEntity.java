package com.pruebatecnica.aplicacionbancaria.infrastructure.persistence.jpa;

import com.pruebatecnica.aplicacionbancaria.domain.model.EstadoPrestamo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "prestamo")
public class PrestamoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long usuarioId;
    @Column(nullable = false, precision = 19)
    private BigDecimal monto;
    @Column(nullable = false)
    private Integer plazoMeses;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPrestamo estado;
    @Column(nullable = false)
    private LocalDateTime fechaSolicitud;
}
