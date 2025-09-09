package com.uade.tpo.marketplace.controllers;

import java.io.IOException;
import java.util.Base64;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.uade.tpo.marketplace.service.ImagenProductoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/productos/{productoId}/imagenes")
@RequiredArgsConstructor
public class ImagenProductoController {

    private final ImagenProductoService imagenService;

    @PostMapping
    public ResponseEntity<String> uploadImage(
            @PathVariable Long productoId,
            @RequestParam("file") MultipartFile file) throws IOException {

        imagenService.saveImage(productoId, file);
        return ResponseEntity.ok("Imagen subida correctamente");
    }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable Long productoId, @PathVariable Long id) {
        byte[] data = imagenService.getImage(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, "image/jpeg") // o "image/png"
                .body(data);
    }

    @GetMapping
    public ResponseEntity<List<String>> getImagesByProducto(@PathVariable Long productoId) {
        List<String> base64Images = imagenService.getImagesByProducto(productoId)
                .stream()
                .map(bytes -> Base64.getEncoder().encodeToString(bytes))
                .toList();
        return ResponseEntity.ok(base64Images);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteImage(@PathVariable Long id) {
        imagenService.deleteImage(id);
        return ResponseEntity.noContent().build();
    }
}
