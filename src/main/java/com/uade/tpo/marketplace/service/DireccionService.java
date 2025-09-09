package com.uade.tpo.marketplace.service;

import java.util.List;

import com.uade.tpo.marketplace.entity.Direccion;
import com.uade.tpo.marketplace.entity.dto.DireccionDTO;
import com.uade.tpo.marketplace.entity.dto.DireccionRequest;

public interface DireccionService {
    Direccion getMiDireccion(String emailUsuario);
    Direccion createMiDireccion(String emailUsuario, DireccionRequest request);
    Direccion updateMiDireccion(String emailUsuario, DireccionRequest request);
    void deleteMiDireccion(String emailUsuario);
    List<DireccionDTO> getAllDirecciones();
}
