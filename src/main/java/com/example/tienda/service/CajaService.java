package com.example.tienda.service;

import com.example.tienda.entity.Caja;
import java.util.List;

public interface CajaService {
    List<Caja> findAll();
    Caja save(Caja caja);
    Caja findById(Integer id);
    void delete(Integer id);
}

