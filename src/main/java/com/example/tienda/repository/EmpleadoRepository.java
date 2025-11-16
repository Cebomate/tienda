package com.example.tienda.repository;

import org.springframework.data.repository.CrudRepository;
import com.example.tienda.entity.Empleado;

public interface EmpleadoRepository extends CrudRepository<Empleado, Integer> {
}
