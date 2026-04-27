package com.camilo.camila.distridb.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "operaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Operacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "operando_a", nullable = false)
    private Double operandoA;

    @Column(name = "operando_b", nullable = false)
    private Double operandoB;

    @Column(name = "resultado")
    private Double resultado;

    // Hibernate lee el string del enum SQL y lo mapea directo al enum Java y viceversa.
    @Column(name = "estado")
    @Enumerated(EnumType.STRING)
    private Estado estado;

    @Column(name = "creado_en", updatable = false)
    private LocalDateTime creadoEn;

    public enum Estado {
        pendiente, completado
    }
}