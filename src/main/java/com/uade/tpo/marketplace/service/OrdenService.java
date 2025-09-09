package com.uade.tpo.marketplace.service;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.uade.tpo.marketplace.entity.*;
import com.uade.tpo.marketplace.repository.*;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class OrdenService {

    private final CarritoService carritoService;
    private final UsuarioRepository usuarioRepo;
    private final OrdenRepository ordenRepo;
    private final ItemOrdenRepository itemOrdenRepo;
    private final ProductoRepository productoRepo;
    private final PagoRepository pagoRepo;

    /** Crea una orden desde el carrito del usuario (por email), descuenta stock y vacía carrito */
    public Orden crearDesdeCarrito(String email) {
        Usuario u = usuarioRepo.findByEmail(email)
            .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + email));

        Carrito carrito = carritoService.getOrCreateCartByEmail(email);
        List<ItemCarrito> itemsCarrito = carrito.getItems();
        if (itemsCarrito == null || itemsCarrito.isEmpty()) {
            throw new IllegalStateException("El carrito está vacío");
        }

        // validar stock
        for (ItemCarrito ic : itemsCarrito) {
            Producto p = ic.getProducto();
            long cant = ic.getCantidad();
            if (p.getStock() < (int)cant) {
                throw new IllegalStateException("Stock insuficiente para " + p.getNombre());
            }
        }

        long total = Math.round(
            itemsCarrito.stream()
                .mapToDouble(ic -> ic.getProducto().getPrecio() * ic.getCantidad())
                .sum()
        );

        // crear orden
        Orden orden = new Orden(u, total, new Date(System.currentTimeMillis()));
        orden = ordenRepo.save(orden);

        // crear items + descontar stock
        List<ItemOrden> itemsOrden = new ArrayList<>();
        for (ItemCarrito ic : itemsCarrito) {
            Producto p = ic.getProducto();
            long cant = ic.getCantidad();

            p.setStock(p.getStock() - (int)cant);
            productoRepo.save(p);

            long precioUnit = Math.round(p.getPrecio());
            ItemOrden io = new ItemOrden(orden, p, cant, p.getNombre(), precioUnit);
            itemsOrden.add(itemOrdenRepo.save(io));
        }

        Pago pago = new Pago(
            orden,
            "Pago de orden " + orden.getId(),
            (double) total,
            "ARS",
            new java.util.Date(),
            "PAG-" + System.currentTimeMillis()
        );
        pago.setEstado(EstadoPago.PENDIENTE);
        pagoRepo.save(pago);

        // vaciar carrito (no uses checkout aquí para no descontar stock dos veces)
        carritoService.empty(email);

        return orden;
    }

    public List<Orden> misOrdenes(String email) {
        Usuario u = usuarioRepo.findByEmail(email)
            .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + email));
        return ordenRepo.findByUsuario(u);
    }

    public Orden miOrdenPorId(String email, Long ordenId) {
        Usuario u = usuarioRepo.findByEmail(email)
            .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + email));
        Orden o = ordenRepo.findById(ordenId)
            .orElseThrow(() -> new IllegalArgumentException("Orden no encontrada"));
        if (!o.getUsuario().getId().equals(u.getId())) {
            throw new IllegalStateException("No podés acceder a esta orden");
        }
        return o;
    }

    public List<Orden> getAllOrdenes() {
        return ordenRepo.findAll();
    }

    public Orden actualizarOrden(Long ordenId, EstadoOrden nuevoEstado) {
        Orden orden = ordenRepo.findById(ordenId)
                .orElseThrow(() -> new IllegalArgumentException("Orden no encontrada: " + ordenId));
        orden.setEstado(nuevoEstado);
        return ordenRepo.save(orden);
    }

    /** Elimina una orden (solo ADMIN o VENDEDOR) */
    public void eliminarOrden(Long ordenId) {
        Orden orden = ordenRepo.findById(ordenId)
                .orElseThrow(() -> new IllegalArgumentException("Orden no encontrada: " + ordenId));

        if (orden.getItems() != null) {
            itemOrdenRepo.deleteAll(orden.getItems());
        }
        if (orden.getPago() != null) {
            pagoRepo.delete(orden.getPago());
        }

        ordenRepo.delete(orden);
    }
}
