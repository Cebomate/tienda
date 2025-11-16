package com.example.tienda.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.tienda.repository.ProductoRepository;
import com.example.tienda.entity.Producto;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repo;

    public ProductoServiceImpl(ProductoRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Producto> findAll() {
        return (List<Producto>) repo.findAll();
    }

    @Override
    public Producto save(Producto p) {
        return repo.save(p);
    }

    @Override
    public Producto findById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }
}

