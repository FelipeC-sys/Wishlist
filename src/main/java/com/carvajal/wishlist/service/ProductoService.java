package com.carvajal.wishlist.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.carvajal.wishlist.entity.Producto;
import com.carvajal.wishlist.repository.ProductoRepository;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listar() {
        return repository.findAll();
    }

    public Producto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }
}