package com.uade.tpo.marketplace.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uade.tpo.marketplace.entity.Direccion;
import com.uade.tpo.marketplace.entity.Usuario;
import com.uade.tpo.marketplace.entity.dto.DireccionDTO;
import com.uade.tpo.marketplace.entity.dto.DireccionRequest;
import com.uade.tpo.marketplace.entity.mappers.DireccionMapper;
import com.uade.tpo.marketplace.repository.DireccionRepository;
import com.uade.tpo.marketplace.repository.UsuarioRepository;

import jakarta.transaction.Transactional;

@Service
public class DireccionServiceImp implements DireccionService{
    @Autowired
    private DireccionRepository direccionRepository;
    @Autowired
    private UsuarioRepository usuarioRepository; 


    @Override
    public Direccion getMiDireccion(String emailUsuario) {
        Usuario usuario = usuarioRepository.findByEmail(emailUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con email: " + emailUsuario));

        return direccionRepository.findByUsuario(usuario)
                .orElseThrow(() -> new RuntimeException("Dirección no encontrada para el usuario"));
    }

    @Override
    public Direccion createMiDireccion(String emailUsuario, DireccionRequest request) {
        Usuario usuario = usuarioRepository.findByEmail(emailUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con email: " + emailUsuario));

        // Si ya tiene dirección, evitamos duplicar
        if (direccionRepository.findByUsuario(usuario).isPresent()) {
            throw new RuntimeException("El usuario ya tiene una dirección asignada");
        }

        Direccion direccion = new Direccion(usuario, request.getCalle(), request.getActiva());
        return direccionRepository.save(direccion);
    }

    @Override
    public Direccion updateMiDireccion(String emailUsuario, DireccionRequest request) {
        Usuario usuario = usuarioRepository.findByEmail(emailUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con email: " + emailUsuario));

        Direccion direccion = direccionRepository.findByUsuario(usuario)
                .orElseThrow(() -> new RuntimeException("Dirección no encontrada para el usuario"));

        direccion.setCalle(request.getCalle());
        direccion.setActiva(request.getActiva());
        return direccionRepository.save(direccion);
    }

    @Override
    @Transactional
    public void deleteMiDireccion(String emailUsuario) {
        Long usuarioId = usuarioRepository.findByEmail(emailUsuario)
            .map(Usuario::getId)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con email: " + emailUsuario));

        int rows = direccionRepository.deleteByUsuarioId(usuarioId);
        if (rows == 0) {
            throw new RuntimeException("No existe dirección para el usuario con id " + usuarioId);
    }
    }

    @Override
    public List<DireccionDTO> getAllDirecciones() {
        return direccionRepository.findAll()
                .stream()
                .map(DireccionMapper::toDTO)
                .toList();
    }
}
