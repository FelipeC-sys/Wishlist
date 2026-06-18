package com.carvajal.wishlist.repository;

import com.carvajal.wishlist.entity.ListaDeseos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ListaDeseosRepository
        extends JpaRepository<ListaDeseos, Long> {
}