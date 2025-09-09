package com.uade.tpo.marketplace.controllers;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uade.tpo.marketplace.entity.Marca;
import com.uade.tpo.marketplace.entity.dto.MarcaDTO;
import com.uade.tpo.marketplace.entity.dto.MarcaRequest;
import com.uade.tpo.marketplace.entity.mappers.MarcaMapper;
import com.uade.tpo.marketplace.exceptions.MarcaDuplicateException;
import com.uade.tpo.marketplace.service.MarcaService;

@RestController
@RequestMapping("marcas")
public class MarcaController {
    @Autowired
    private MarcaService marcaService;

    @GetMapping
    public ResponseEntity<List<MarcaDTO>> getMarcas() {
        return ResponseEntity.ok(MarcaMapper.toDTOList(marcaService.getMarcas()));
    }

    @GetMapping("/{marcaId}")
    public ResponseEntity<MarcaDTO> getMarcaById(@PathVariable Long marcaId) {
        return marcaService.getMarcaById(marcaId)
            .map(MarcaMapper::toDTO)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.noContent().build());
    }

    @PostMapping
    public ResponseEntity<Object> createMarca(@RequestBody MarcaRequest marcaRequest)
            throws MarcaDuplicateException {
        Marca result = marcaService.createMarca(marcaRequest.getNombre(), marcaRequest.getSlug());
        return ResponseEntity.created(URI.create("/marcas/" + result.getId())).body(result);
    }

    @PutMapping("/{marcaId}")
    public ResponseEntity<Marca> updateMarca(@PathVariable Long marcaId,
                                             @RequestBody MarcaRequest marcaRequest)
            throws MarcaDuplicateException {
        Marca result = marcaService.updateMarca(marcaId, marcaRequest.getNombre(), marcaRequest.getSlug());
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{marcaId}")
    public ResponseEntity<Map<String, String>> deleteMarca(@PathVariable Long marcaId) {
    try {
        marcaService.deleteMarca(marcaId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Marca eliminada con éxito (ID: " + marcaId + ")");
        return ResponseEntity.ok(response);
    } catch (RuntimeException e) {
        Map<String, String> response = new HashMap<>();
        response.put("error", e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
}
