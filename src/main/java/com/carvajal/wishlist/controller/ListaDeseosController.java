package com.carvajal.wishlist.controller;

import java.util.List;

import com.carvajal.wishlist.entity.ListaDeseos;
import com.carvajal.wishlist.service.ListaDeseosService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/deseos")
@CrossOrigin("*")
public class ListaDeseosController {

    private final ListaDeseosService service;

    public ListaDeseosController(ListaDeseosService service) {
        this.service = service;
    }

    @GetMapping
    public List<ListaDeseos> listar() {
        return service.listar();
    }
}