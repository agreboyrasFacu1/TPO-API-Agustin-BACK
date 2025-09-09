package com.uade.tpo.marketplace.entity.mappers;

import com.uade.tpo.marketplace.entity.Pago;
import com.uade.tpo.marketplace.entity.dto.PagoDTO;

public class PagoMapper {
    public static PagoDTO toDTO(Pago p) {
        return new PagoDTO(
            p.getId(),
            p.getOrden() != null ? p.getOrden().getId() : null,
            p.getDescripcion(),
            p.getMonto(),
            p.getMoneda(),
            p.getEstado(),
            p.getFecha(),
            p.getTransaccionRef()
        );
    }
}
