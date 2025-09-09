package com.uade.tpo.marketplace.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uade.tpo.marketplace.entity.Marca;
import com.uade.tpo.marketplace.exceptions.MarcaDuplicateException;
import com.uade.tpo.marketplace.repository.MarcaRepository;

@Service
public class MarcaServiceImp implements MarcaService{
    @Autowired
    private MarcaRepository marcaRepository;

    @Override
    public List<Marca> getMarcas() {
        return marcaRepository.findAll();
    }

    @Override
    public Optional<Marca> getMarcaById(Long marcaId) {
        return marcaRepository.findById(marcaId);
    }

    @Override
    public Marca createMarca(String nombre, String slug) throws MarcaDuplicateException {
        List<Marca> marcas = marcaRepository.findByNombre(nombre);
        if (!marcas.isEmpty()) {
            throw new MarcaDuplicateException();
        }
        return marcaRepository.save(new Marca(nombre, slug));
    }

    @Override
    public Marca updateMarca(Long id, String nombre, String slug) throws MarcaDuplicateException {
        Optional<Marca> optionalMarca = marcaRepository.findById(id);
        if (optionalMarca.isEmpty()) {
            throw new RuntimeException("Marca no encontrada con id: " + id);
        }

        // Verifico duplicado por nombre (si cambia)
        List<Marca> existentes = marcaRepository.findByNombre(nombre);
        if (!existentes.isEmpty() && !existentes.get(0).getId().equals(id)) {
            throw new MarcaDuplicateException();
        }

        Marca marca = optionalMarca.get();
        marca.setNombre(nombre);
        marca.setSlug(slug);
        return marcaRepository.save(marca);
    }

    @Override
    public void deleteMarca(Long marcaId) {
        if (!marcaRepository.existsById(marcaId)) {
            throw new RuntimeException("Marca no encontrada con id: " + marcaId);
        }
        marcaRepository.deleteById(marcaId);
    }
}
