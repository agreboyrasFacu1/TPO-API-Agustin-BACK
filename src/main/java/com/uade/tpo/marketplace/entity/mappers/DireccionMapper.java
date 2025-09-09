package com.uade.tpo.marketplace.entity.mappers;

import java.util.List;

import com.uade.tpo.marketplace.entity.Direccion;
import com.uade.tpo.marketplace.entity.dto.DireccionDTO;

public class DireccionMapper {
    public static DireccionDTO toDTO(Direccion direccion) {
        return new DireccionDTO(
                direccion.getId(),
                direccion.getCalle(),
                direccion.getActiva(),
                direccion.getUsuario().getId()
        );
    }

    public static List<DireccionDTO> toDTOList(List<Direccion> direcciones) {
        return direcciones.stream()
                .map(DireccionMapper::toDTO)
                .toList();
    }
}
