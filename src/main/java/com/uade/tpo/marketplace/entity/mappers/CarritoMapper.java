package com.uade.tpo.marketplace.entity.mappers;

import java.util.Collections;
import java.util.List;

import com.uade.tpo.marketplace.entity.Carrito;
import com.uade.tpo.marketplace.entity.ItemCarrito;
import com.uade.tpo.marketplace.entity.dto.CarritoDTO;

public class CarritoMapper {

    public static CarritoDTO toDTO(Carrito c) {
        List<ItemCarrito> items = (c.getItems() == null) ? Collections.emptyList() : c.getItems();

        List<CarritoDTO.ItemDTO> dtoItems = items.stream().map(i -> {
            Double precio = i.getProducto().getPrecio();
            Long cantidad = i.getCantidad();
            Double subtotal = precio * cantidad;
            return new CarritoDTO.ItemDTO(
                i.getId(),                                  // getter de Lombok
                i.getProducto().getId(),
                i.getProducto().getNombre(),
                precio,
                cantidad,
                subtotal
            );
        }).toList();

        Double total = dtoItems.stream().mapToDouble(CarritoDTO.ItemDTO::getSubtotal).sum();
        Long cant = dtoItems.stream().mapToLong(CarritoDTO.ItemDTO::getCantidad).sum();

        return new CarritoDTO(
            c.getId(),
            c.getUsuario().getId(),
            cant,
            total,
            dtoItems
        );
    }
}
