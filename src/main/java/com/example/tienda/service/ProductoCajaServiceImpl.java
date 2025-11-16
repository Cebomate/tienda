package com.example.tienda.service;

import com.example.tienda.entity.ProductoCaja;
import com.example.tienda.repository.ProductoCajaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoCajaServiceImpl implements ProductoCajaService {

    private final ProductoCajaRepository repo;

    public ProductoCajaServiceImpl(ProductoCajaRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<ProductoCaja> findAll() {
        return (List<ProductoCaja>) repo.findAll();
    }

    @Override
    public ProductoCaja save(ProductoCaja productoCaja) {
        return repo.save(productoCaja);
    }

    @Override
    public ProductoCaja findById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }
}
