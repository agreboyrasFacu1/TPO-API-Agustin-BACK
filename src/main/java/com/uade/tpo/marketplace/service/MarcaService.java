package com.uade.tpo.marketplace.service;

import java.util.List;
import java.util.Optional;

import com.uade.tpo.marketplace.entity.Marca;
import com.uade.tpo.marketplace.exceptions.MarcaDuplicateException;

public interface MarcaService {
    List<Marca> getMarcas();

    Optional<Marca> getMarcaById(Long marcaId);

    Marca createMarca(String nombre, String slug) throws MarcaDuplicateException;

    Marca updateMarca(Long id, String nombre, String slug) throws MarcaDuplicateException;

    void deleteMarca(Long marcaId);
}
