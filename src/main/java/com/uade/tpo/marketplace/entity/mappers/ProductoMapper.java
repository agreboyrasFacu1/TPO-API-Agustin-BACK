package com.uade.tpo.marketplace.entity.mappers;

import com.uade.tpo.marketplace.entity.Producto;
import com.uade.tpo.marketplace.entity.dto.ProductoDTO;

public class ProductoMapper {

    public static ProductoDTO toDTO(Producto p) {
        return new ProductoDTO(
                p.getId(),
                p.getNombre(),
                p.getDescripcion(),
                p.getPrecio(),
                p.getStock(),
                p.getActivo(),
                p.getDescuento(),
                p.getMarca().getId(),
                p.getMarca().getNombre(),
                p.getCategoria().getId(),
                p.getCategoria().getNombre()
        );
    }
}