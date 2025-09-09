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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Categoria")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;
    @Column
    private String slug;
    @Column
    private int orden;
    @Column
    private Boolean activa;
    @Column
    private Date fechaCreacion;
    @Column
    private Date fechaActualizacion;

    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Producto> productos;

    public Category(String nombre,String slug,int orden){
        this.nombre=nombre;
        this.slug=slug;
        this.orden=orden;
        this.activa=true;
        this.fechaCreacion= new Date();
    }

    public Category(){}

}

