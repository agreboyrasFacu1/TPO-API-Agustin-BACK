package com.uade.tpo.marketplace.controllers;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

import com.uade.tpo.marketplace.entity.EstadoOrden;
import com.uade.tpo.marketplace.entity.Marca;
import com.uade.tpo.marketplace.entity.Orden;
import com.uade.tpo.marketplace.entity.dto.MarcaRequest;
import com.uade.tpo.marketplace.entity.dto.OrdenDTO;
import com.uade.tpo.marketplace.entity.Usuario;
import com.uade.tpo.marketplace.service.OrdenService;

import lombok.RequiredArgsConstructor;

import com.uade.tpo.marketplace.entity.dto.OrdenRequest;
import com.uade.tpo.marketplace.entity.mappers.OrdenMapper;
import com.uade.tpo.marketplace.exceptions.MarcaDuplicateException;
import com.uade.tpo.marketplace.repository.OrdenRepository;
import com.uade.tpo.marketplace.repository.UsuarioRepository;

@RestController
@RequestMapping("/ordenes")
@RequiredArgsConstructor
public class OrdenController {

    private final OrdenService ordenService;

    /** Cliente crea orden desde su carrito */
    @PostMapping
    public ResponseEntity<OrdenDTO> crearOrden(Authentication auth) {
        String email = auth.getName(); // se obtiene del token
        Orden orden = ordenService.crearDesdeCarrito(email);

        return ResponseEntity
                .created(URI.create("/ordenes/" + orden.getId()))
                .body(OrdenMapper.toDTO(orden));
    }

    /** Cliente ve todas sus órdenes */
    @GetMapping
    public ResponseEntity<List<OrdenDTO>> misOrdenes(Authentication auth) {
        String email = auth.getName();
        List<Orden> ordenes = ordenService.misOrdenes(email);

        List<OrdenDTO> dtos = ordenes.stream()
                .map(OrdenMapper::toDTO)
                .toList();

        return ResponseEntity.ok(dtos);
    }

    /** Cliente ve una orden por ID (solo si es suya) */
    @GetMapping("/{ordenId}")
    public ResponseEntity<OrdenDTO> miOrdenPorId(Authentication auth, @PathVariable Long ordenId) {
        String email = auth.getName();
        Orden orden = ordenService.miOrdenPorId(email, ordenId);
        return ResponseEntity.ok(OrdenMapper.toDTO(orden));
    }

    /** ADMIN ve todas las órdenes */
    @GetMapping("/admin/todas")
    public ResponseEntity<List<OrdenDTO>> getAllOrdenes() {
        // Podés usar ordenRepo directamente en el service, no es necesario filtrar por usuario
        List<Orden> ordenes = ordenService.getAllOrdenes();
        List<OrdenDTO> dtos = ordenes.stream()
                .map(OrdenMapper::toDTO)
                .toList();
        return ResponseEntity.ok(dtos);
    }

    @PutMapping("/{ordenId}/estado")
    public ResponseEntity<OrdenDTO> actualizarOrden(
            @PathVariable Long ordenId,
            @RequestParam EstadoOrden estado) {
        Orden actualizada = ordenService.actualizarOrden(ordenId, estado);
        return ResponseEntity.ok(OrdenMapper.toDTO(actualizada));
    }

    /** Eliminar una orden */
    @DeleteMapping("/{ordenId}")
    public ResponseEntity<Map<String, String>> eliminarOrden(@PathVariable Long ordenId) {
        ordenService.eliminarOrden(ordenId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Orden eliminada con éxito (ID: " + ordenId + ")");
        return ResponseEntity.ok(response);
    }
}
