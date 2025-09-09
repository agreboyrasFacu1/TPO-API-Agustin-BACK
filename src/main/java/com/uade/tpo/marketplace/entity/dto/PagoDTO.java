package com.uade.tpo.marketplace.entity.dto;

import java.util.Date;

import com.uade.tpo.marketplace.entity.EstadoPago;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
public class PagoDTO {
    private Long id;
    private Long ordenId;
    private String descripcion;
    private Double monto;
    private String moneda;
    private EstadoPago estado;   // PENDEINTE, APROBADO, RECHAZADO
    private Date fecha;
    private String transaccionRef;
}
