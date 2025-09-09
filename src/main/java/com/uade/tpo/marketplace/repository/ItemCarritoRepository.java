package com.uade.tpo.marketplace.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uade.tpo.marketplace.entity.Carrito;
import com.uade.tpo.marketplace.entity.ItemCarrito;
import com.uade.tpo.marketplace.entity.Producto;

public interface ItemCarritoRepository extends JpaRepository<ItemCarrito,Long>{
    Optional<ItemCarrito> findByCarritoAndProducto(Carrito carrito, Producto producto);
}
