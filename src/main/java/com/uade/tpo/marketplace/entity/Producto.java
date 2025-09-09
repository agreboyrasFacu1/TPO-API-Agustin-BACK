package com.uade.tpo.marketplace.entity;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Data;

@Data
@Entity
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "id_vendedor", nullable = false)
    private Usuario vendedor;
    @Column
    private String nombre;
    @Column
    private String descripcion;
    @Column
    private Double precio;
    @Column
    private Integer stock;
    @Column
    private Boolean activo;
    @ManyToOne
    @JoinColumn(name = "id_categoria",nullable = false)
    private Category categoria;
    @ManyToOne
    @JoinColumn(name = "id_marca",nullable = false)
    private Marca marca;
    @Column
    private Date fechaCreacion;
    @Column
    private Date fechaActualizacion;
    @Column
    private double descuento;
    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ImagenProducto> imagenes;
    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemCarrito> itemsCarrito;
    @OneToMany(mappedBy = "producto")
    private List<ItemOrden> itemsOrden;

    public Producto(){}

    public Producto(Usuario vendedor, String nombre, String descripcion,
                Double precio, Integer stock, Boolean activo,
                Category categoria, Marca marca,
                Date fechaCreacion, Date fechaActualizacion,
                double descuento) {
    this.vendedor = vendedor;
    this.nombre = nombre;
    this.descripcion = descripcion;
    this.precio = precio;
    this.stock = stock;
    this.activo = activo;
    this.categoria = categoria;
    this.marca = marca;
    this.fechaCreacion = fechaCreacion;
    this.fechaActualizacion = fechaActualizacion;
    this.descuento = descuento;
    }
}
