package com.example.tienda.service;

import com.example.tienda.entity.ProductoCaja;
import java.util.List;

public interface ProductoCajaService {
    List<ProductoCaja> findAll();
    ProductoCaja save(ProductoCaja productoCaja);
    ProductoCaja findById(Integer id);
    void delete(Integer id);
}
