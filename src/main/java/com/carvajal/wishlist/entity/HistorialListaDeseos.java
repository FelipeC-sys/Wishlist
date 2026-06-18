package com.carvajal.wishlist.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "historial_lista_deseos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistorialListaDeseos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long usuarioId;

    private Long productoId;

    private String accion;

    private LocalDateTime fecha;

}