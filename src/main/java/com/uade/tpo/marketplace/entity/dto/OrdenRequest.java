package com.uade.tpo.marketplace.entity.dto;

import java.util.Date;

import com.uade.tpo.marketplace.entity.EstadoOrden;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrdenRequest {
    private Long id;
    private Long usuarioId;
    private Long total;
    private EstadoOrden estado;
    private Date fechaCreacion;
}
