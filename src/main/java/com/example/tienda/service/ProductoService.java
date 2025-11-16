package com.example.tienda.service;

import com.example.tienda.entity.Producto;
import java.util.List;

public interface ProductoService {
    List<Producto> findAll();
    Producto save(Producto producto);
    Producto findById(Integer id);
    void delete(Integer id);
}
