package com.uade.tpo.marketplace.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class ItemOrden {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "id_orden")
    private Orden orden;
    @ManyToOne
    @JoinColumn(name = "id_producto", nullable = false)
    private Producto producto;
    @OneToOne
    @JoinColumn(name = "id_carrito")
    private Carrito carrito;
    @Column(nullable = false)
    private Long cantidad; 
    @Column
    private String tituloSnapshot;
    @Column
    private Long precioSnapshot;

    public ItemOrden() {}

    public ItemOrden(Orden orden, Producto producto, Long cantidad, String tituloSnapshot, Long precioSnapshot) {
        this.orden = orden;
        this.producto = producto;
        this.cantidad = cantidad;
        this.tituloSnapshot = tituloSnapshot;
        this.precioSnapshot = precioSnapshot;
    }
}
