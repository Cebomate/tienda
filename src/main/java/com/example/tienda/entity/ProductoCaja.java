package com.example.tienda.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "productos_cajas")
public class ProductoCaja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_caja")
    private Caja caja;

    @ManyToOne
    @JoinColumn(name = "id_producto")
    private Producto producto;

    private int cantidad;

    // GETTERS y SETTERS
}

