package com.uade.tpo.marketplace.entity.dto;

import java.util.Date;

import lombok.Data;

@Data
public class CategoryRequest {
    private Long id;
    private String nombre;
    private String slug;
    private int orden;
    private Boolean activa;
    private Date fechaCreacion;
    private Date fechaActualizacion;
}
