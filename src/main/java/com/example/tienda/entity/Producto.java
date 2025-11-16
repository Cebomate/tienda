package com.example.tienda.entity;

import jakarta.persistence.*;

// se declara la clase producto, Entity entidad persistente, Table nombre de la tabla
// en la base de datos 
@Entity
@Table(name = "productos")
public class Producto {

    //id Id definicion de la primary key 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    //clave primaria de la tabla 
    private Integer id_producto;

    //variables de los campos simples de la tabla (nombre,descripcion,precio,stock, creado_por)
    private String nombre;

    //forzar el tipo de dato a texto con Colummn
    @Column(columnDefinition = "TEXT")
    private String descripcion;

    private double precio;

    private int stock;

    private int creado_por;

    // GETTERS y SETTERS
    public Integer getId_producto() {
        return id_producto;
    }

    public void setId_producto(Integer id_producto) {
        this.id_producto = id_producto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getCreado_por() {
        return creado_por;
    }

    public void setCreado_por(int creado_por) {
        this.creado_por = creado_por;
    }
}
