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
public class Direccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "id_usuario",nullable = false)
    private Usuario usuario;
    @Column
    private String calle;
    @Column
    private Boolean activa;

    public Direccion() {}

    public Direccion(Usuario usuario, String calle, Boolean activa) {
    this.usuario = usuario;
    this.calle = calle;
    this.activa = activa;
    }
}
