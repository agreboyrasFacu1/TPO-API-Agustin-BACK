package com.uade.tpo.marketplace.service;

import java.util.Date;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.uade.tpo.marketplace.entity.Carrito;
import com.uade.tpo.marketplace.entity.ItemCarrito;
import com.uade.tpo.marketplace.entity.Producto;
import com.uade.tpo.marketplace.entity.Usuario;
import com.uade.tpo.marketplace.repository.CarritoRepository;
import com.uade.tpo.marketplace.repository.ItemCarritoRepository;
import com.uade.tpo.marketplace.repository.ProductoRepository;
import com.uade.tpo.marketplace.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CarritoService {

    private final CarritoRepository carritoRepo;
    private final ItemCarritoRepository itemRepo;
    private final UsuarioRepository usuarioRepo;
    private final ProductoRepository productoRepo;

    public Carrito getOrCreateCartByEmail(String email) {
        Usuario u = usuarioRepo.findByEmail(email)
            .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + email));
        return carritoRepo.findByUsuario(u).orElseGet(() -> {
            Carrito c = new Carrito(u, new java.sql.Date(new Date().getTime()), 0L, 0L);
            return carritoRepo.save(c);
        });
    }

    public Carrito addItem(String email, Long productoId, Long cantidad) {
        if (cantidad == null || cantidad <= 0) throw new IllegalArgumentException("Cantidad inválida");

        Carrito carrito = getOrCreateCartByEmail(email);
        Producto p = productoRepo.findById(productoId)
            .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        if (p.getStock() < cantidad.intValue())
            throw new IllegalStateException("Stock insuficiente");

        ItemCarrito existente = itemRepo.findByCarritoAndProducto(carrito, p).orElse(null);
        if (existente == null) {
            ItemCarrito item = new ItemCarrito(carrito, p, cantidad);
            itemRepo.save(item);
            carrito.getItems().add(item);
        } else {
            long nueva = existente.getCantidad() + cantidad;
            if (p.getStock() < nueva) throw new IllegalStateException("Stock insuficiente");
            existente.setCantidad(nueva);
            itemRepo.save(existente);
        }

        recalcCarrito(carrito);
        return carrito;
    }

    public Carrito updateItem(String email, Long itemId, Long nuevaCantidad) {
        if (nuevaCantidad == null || nuevaCantidad <= 0) throw new IllegalArgumentException("Cantidad inválida");

        Carrito carrito = getOrCreateCartByEmail(email);
        ItemCarrito item = carrito.getItems().stream()
            .filter(i -> i.getId().equals(itemId))
            .findFirst().orElseThrow(() -> new IllegalArgumentException("Item no encontrado"));

        if (item.getProducto().getStock() < nuevaCantidad.intValue())
            throw new IllegalStateException("Stock insuficiente");

        item.setCantidad(nuevaCantidad);
        itemRepo.save(item);
        recalcCarrito(carrito);
        return carrito;
    }

    public Carrito removeItem(String email, Long itemId) {
        Carrito carrito = getOrCreateCartByEmail(email);
        boolean removed = carrito.getItems().removeIf(i -> i.getId().equals(itemId));
        if (removed) itemRepo.deleteById(itemId);
        recalcCarrito(carrito);
        return carrito;
    }

    public void empty(String email) {
        Carrito carrito = getOrCreateCartByEmail(email);
        for (ItemCarrito i : carrito.getItems()) {
            itemRepo.deleteById(i.getId());
        }
        carrito.getItems().clear();
        recalcCarrito(carrito);
    }

    public Carrito checkout(String email) {
        Carrito carrito = getOrCreateCartByEmail(email);

        carrito.getItems().forEach(i -> {
            if (i.getProducto().getStock() < i.getCantidad().intValue())
                throw new IllegalStateException("Stock insuficiente para " + i.getProducto().getNombre());
        });

        carrito.getItems().forEach(i -> {
            Producto p = i.getProducto();
            p.setStock(p.getStock() - i.getCantidad().intValue());
            productoRepo.save(p);
        });

        empty(email);
        return carrito;
    }

    private void recalcCarrito(Carrito c) {
        long cant = (c.getItems() == null) ? 0L : c.getItems().stream().mapToLong(ItemCarrito::getCantidad).sum();
        double total = (c.getItems() == null) ? 0.0 : c.getItems().stream()
                .mapToDouble(i -> i.getProducto().getPrecio() * i.getCantidad()).sum();

        c.setCantProductos(cant);
        c.setCostoTotal(Math.round(total)); // tu campo es Long
        carritoRepo.save(c);
    }
}
