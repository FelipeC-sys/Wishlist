package com.carvajal.wishlist.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ListaDeseosResponseDTO {

    private Long id;

    private String nombreProducto;

    private Integer stock;

    private String mensaje;

}