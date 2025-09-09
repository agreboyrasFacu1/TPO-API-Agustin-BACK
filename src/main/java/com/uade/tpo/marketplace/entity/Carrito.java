/* src/main/java/com/uade/tpo/marketplace/entity/Carrito.java */
package com.uade.tpo.marketplace.entity;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

import lombok.Data;

@Data
@Entity
public class Carrito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @OneToMany(mappedBy = "carrito")
    private List<ItemCarrito> items = new ArrayList<>(); // <-- inicializada
    @OneToMany(mappedBy = "carrito")
    private List<ItemOrden> itemsOrden;
    @Column
    private Date fechaCreacion;

    @Column
    private Long cantProductos;

    @Column
    private Long costoTotal;

    public Carrito() {}

    public Carrito(Usuario usuario, Date fechaCreacion, Long cantProductos, Long costoTotal) {
        this.usuario = usuario;
        this.fechaCreacion = fechaCreacion;
        this.cantProductos = cantProductos;
        this.costoTotal = costoTotal;
    }

    public void setfechaCreacion (java.util.Date date){
        this.fechaCreacion=date;
    }
}
