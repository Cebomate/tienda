package com.example.tienda.service;

import com.example.tienda.entity.Empleado;
import java.util.List;

public interface EmpleadoService {
    List<Empleado> findAll();
    Empleado save(Empleado empleado);
    Empleado findById(Integer id);
    void delete(Integer id);
}

