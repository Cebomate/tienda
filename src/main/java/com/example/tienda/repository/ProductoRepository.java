package com.example.tienda.repository;

import org.springframework.data.repository.CrudRepository;
import com.example.tienda.entity.Producto;

public interface ProductoRepository extends CrudRepository<Producto, Integer> {
}

