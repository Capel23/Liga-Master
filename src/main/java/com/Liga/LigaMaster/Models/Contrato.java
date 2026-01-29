package com.Liga.LigaMaster.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "contratos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contrato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin", nullable = false)
    private LocalDate fechaFin;

    @Column(precision = 15, scale = 2)
    private BigDecimal salario;

    @OneToOne
    @JoinColumn(name = "jugador_id")
    private Jugador jugador;

    @OneToOne
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;
}
