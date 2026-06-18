package com.carvajal.wishlist.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.carvajal.wishlist.entity.HistorialListaDeseos;
import com.carvajal.wishlist.entity.ListaDeseos;
import com.carvajal.wishlist.entity.Producto;
import com.carvajal.wishlist.repository.HistorialRepository;
import com.carvajal.wishlist.repository.ListaDeseosRepository;
import com.carvajal.wishlist.repository.ProductoRepository;

@Service
public class ListaDeseosService {

    private final ListaDeseosRepository listaRepo;
    private final ProductoRepository productoRepo;
    private final HistorialRepository historialRepo;

    public ListaDeseosService(
            ListaDeseosRepository listaRepo,
            ProductoRepository productoRepo,
            HistorialRepository historialRepo) {

        this.listaRepo = listaRepo;
        this.productoRepo = productoRepo;
        this.historialRepo = historialRepo;
    }

    public List<ListaDeseos> listar() {
        return listaRepo.findAll();
    }

    public ListaDeseos agregar(Long productoId) {

        Producto producto = productoRepo.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        ListaDeseos deseo = new ListaDeseos();

        deseo.setUsuarioId(1L);
        deseo.setProducto(producto);
        deseo.setFechaAgregado(LocalDateTime.now());

        ListaDeseos guardado = listaRepo.save(deseo);

        guardarHistorial(productoId, "AGREGAR");

        return guardado;
    }

    public void eliminar(Long id) {

        ListaDeseos deseo = listaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Deseo no encontrado"));

        guardarHistorial(
                deseo.getProducto().getId(),
                "ELIMINAR");

        listaRepo.deleteById(id);
    }

    private void guardarHistorial(Long productoId, String accion) {

        HistorialListaDeseos historial =
                new HistorialListaDeseos();

        historial.setUsuarioId(1L);
        historial.setProductoId(productoId);
        historial.setAccion(accion);
        historial.setFecha(LocalDateTime.now());

        historialRepo.save(historial);
    }
}