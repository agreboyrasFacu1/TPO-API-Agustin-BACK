package com.uade.tpo.marketplace.entity.mappers;

import java.util.List;

import com.uade.tpo.marketplace.entity.Orden;
import com.uade.tpo.marketplace.entity.dto.ItemOrdenDTO;
import com.uade.tpo.marketplace.entity.dto.OrdenDTO;

public class OrdenMapper {

    public static OrdenDTO toDTO(Orden orden) {
        List<ItemOrdenDTO> itemDtos = orden.getItems() != null
            ? orden.getItems().stream()
                .map(io -> new ItemOrdenDTO(
                    io.getId(),
                    io.getProducto() != null ? io.getProducto().getId() : null,
                    io.getTituloSnapshot(),
                    io.getPrecioSnapshot(),
                    io.getCantidad()
                ))
                .toList()
            : List.of();

        return new OrdenDTO(
            orden.getId(),
            orden.getUsuario().getId(),
            orden.getTotal(),
            orden.getEstado(),
            itemDtos
        );
    }
}
