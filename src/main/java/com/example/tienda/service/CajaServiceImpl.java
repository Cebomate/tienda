package com.example.tienda.service;

import com.example.tienda.entity.Caja;
import com.example.tienda.repository.CajaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CajaServiceImpl implements CajaService {

    private final CajaRepository repo;

    public CajaServiceImpl(CajaRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Caja> findAll() {
        return (List<Caja>) repo.findAll();
    }

    @Override
    public Caja save(Caja caja) {
        return repo.save(caja);
    }

    @Override
    public Caja findById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }
}
