package com.uade.tpo.marketplace.controllers;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.uade.tpo.marketplace.entity.Direccion;
import com.uade.tpo.marketplace.entity.dto.DireccionDTO;
import com.uade.tpo.marketplace.entity.dto.DireccionRequest;
import com.uade.tpo.marketplace.entity.mappers.DireccionMapper;
import com.uade.tpo.marketplace.service.DireccionService;

@RestController
@RequestMapping("/direcciones")
public class DireccionController {
    @Autowired
    private DireccionService direccionService;

    @GetMapping
    public ResponseEntity<List<DireccionDTO>> getAllDirecciones() {
        return ResponseEntity.ok(direccionService.getAllDirecciones());
    }

    @GetMapping("/mi-direccion")
    public ResponseEntity<DireccionDTO> getMiDireccion(Principal principal) {
        Direccion direccion = direccionService.getMiDireccion(principal.getName());
        return ResponseEntity.ok(DireccionMapper.toDTO(direccion));
    }

    @PostMapping("/mi-direccion")
    public ResponseEntity<DireccionDTO> createMiDireccion(@RequestBody DireccionRequest request,
                                                          Principal principal) {
        Direccion direccion = direccionService.createMiDireccion(principal.getName(), request);
        return ResponseEntity.ok(DireccionMapper.toDTO(direccion));
    }

    @PutMapping("/mi-direccion")
    public ResponseEntity<DireccionDTO> updateMiDireccion(@RequestBody DireccionRequest request,
                                                          Principal principal) {
        Direccion direccion = direccionService.updateMiDireccion(principal.getName(), request);
        return ResponseEntity.ok(DireccionMapper.toDTO(direccion));
    }

    @DeleteMapping("/mi-direccion")
    public ResponseEntity<Map<String, String>> deleteMiDireccion(Principal principal) {
        direccionService.deleteMiDireccion(principal.getName());
        Map<String, String> response = new HashMap<>();
        response.put("message", "Dirección eliminada con éxito");
        return ResponseEntity.ok(response);
    }
}
