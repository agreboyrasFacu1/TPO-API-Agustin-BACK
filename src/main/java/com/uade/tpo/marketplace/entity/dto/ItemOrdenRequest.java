package com.uade.tpo.marketplace.entity.dto;

import lombok.Data;

@Data
public class ItemOrdenRequest {
    private Long ordenId;
    private Long productoId;
    private Long carritoId;
}
