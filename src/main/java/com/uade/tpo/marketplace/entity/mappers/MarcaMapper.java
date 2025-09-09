package com.uade.tpo.marketplace.entity.mappers;

import java.util.List;

import com.uade.tpo.marketplace.entity.Marca;
import com.uade.tpo.marketplace.entity.dto.MarcaDTO;

public class MarcaMapper {
    public static MarcaDTO toDTO(Marca marca) {
        return new MarcaDTO(
                marca.getId(),
                marca.getNombre(),
                marca.getSlug()
        );
    }

    public static List<MarcaDTO> toDTOList(List<Marca> marcas) {
        return marcas.stream()
                .map(MarcaMapper::toDTO)
                .toList();
    }
}
