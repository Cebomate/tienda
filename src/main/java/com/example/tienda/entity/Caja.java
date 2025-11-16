package com.example.tienda.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cajas")
public class Caja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_caja;

    private LocalDateTime fecha_apertura;
    private LocalDateTime fecha_cierre;

    @ManyToOne
    @JoinColumn(name = "id_empleado")
    private Empleado empleado;

    // GETTERS y SETTERS
}

