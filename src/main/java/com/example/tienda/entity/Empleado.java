package com.example.tienda.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "empleados")
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_empleado;

    private String nombre;
    private String usuario;
    private String clave;

    @Enumerated(EnumType.STRING)
    private Rol rol;

    public enum Rol {
        administrador,
        empleado
    }

    // GETTERS y SETTERS
}
