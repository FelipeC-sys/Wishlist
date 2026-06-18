package com.carvajal.wishlist.config;

import com.carvajal.wishlist.entity.Producto;
import com.carvajal.wishlist.repository.ProductoRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner cargarProductos(
            ProductoRepository repo) {

        return args -> {

            if(repo.count() == 0){

                repo.save(new Producto(
                        null,
                        "Cuaderno",
                        "Cuaderno argollado",
                        12000.0,
                        15));

                repo.save(new Producto(
                        null,
                        "Lapiz",
                        "Lapiz HB",
                        2000.0,
                        0));

                repo.save(new Producto(
                        null,
                        "Marcador",
                        "Marcador Permanente",
                        5000.0,
                        10));
            }
        };
    }
}