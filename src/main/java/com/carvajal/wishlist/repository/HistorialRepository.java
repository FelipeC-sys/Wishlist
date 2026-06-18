package com.carvajal.wishlist.repository;

import com.carvajal.wishlist.entity.HistorialListaDeseos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistorialRepository
        extends JpaRepository<HistorialListaDeseos, Long> {
}