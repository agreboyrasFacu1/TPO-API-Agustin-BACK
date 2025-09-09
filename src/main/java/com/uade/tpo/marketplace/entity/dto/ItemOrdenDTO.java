package com.uade.tpo.marketplace.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemOrdenDTO {
    private Long id;
    private Long productoId;
    private String tituloSnapshot;
    private Long precioSnapshot;
    private Long cantidad;
}
