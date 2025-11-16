package com.example.tienda.service;

import com.example.tienda.entity.Empleado;
import com.example.tienda.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

    private final EmpleadoRepository repo;

    public EmpleadoServiceImpl(EmpleadoRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Empleado> findAll() {
        return (List<Empleado>) repo.findAll();
    }

    @Override
    public Empleado save(Empleado empleado) {
        return repo.save(empleado);
    }

    @Override
    public Empleado findById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }
}
