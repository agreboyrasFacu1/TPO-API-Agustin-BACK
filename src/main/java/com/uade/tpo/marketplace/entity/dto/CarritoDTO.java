package com.uade.tpo.marketplace.entity.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
public class CarritoDTO {
    private Long id;
    private Long usuarioId;
    private Long cantProductos;
    private Double costoTotal; // calculado a partir de ítems
    private List<ItemDTO> items;

    @Data @AllArgsConstructor @NoArgsConstructor
    public static class ItemDTO {
        private Long itemId;
        private Long productoId;
        private String nombre;
        private Double precio;
        private Long cantidad;
        private Double subtotal;
    }
}
