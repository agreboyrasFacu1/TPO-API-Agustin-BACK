package com.uade.tpo.marketplace.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class Pago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    @JoinColumn(name = "id_orden",nullable = false)
    private Orden orden;
    @Column
    private String descripcion;
    @Column
    private Double monto;
    @Column
    private String moneda;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPago estado;
    @Column
    private Date fecha;
    @Column
    private String transaccionRef;

    public Pago() {}

    public Pago(Orden orden, String descripcion, Double monto, String moneda,
             Date fecha, String transaccionRef) {
    this.orden = orden;
    this.descripcion = descripcion;
    this.monto = monto;
    this.moneda = moneda;
    this.estado = EstadoPago.PENDIENTE;
    this.fecha = fecha;
    this.transaccionRef = transaccionRef;
    }
}
