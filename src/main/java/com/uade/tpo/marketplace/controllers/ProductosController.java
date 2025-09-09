package com.uade.tpo.marketplace.controllers;

import java.security.Principal;
import java.util.List;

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

import com.uade.tpo.marketplace.entity.Producto;
import com.uade.tpo.marketplace.entity.dto.ProductoDTO;
import com.uade.tpo.marketplace.entity.dto.ProductoRequest;
import com.uade.tpo.marketplace.entity.mappers.ProductoMapper;
import com.uade.tpo.marketplace.service.ProductoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("productos")
public class ProductosController {
    @Autowired
    private ProductoService productoService;

    @PostMapping
    public ResponseEntity<ProductoDTO> create(@RequestBody ProductoRequest request, Principal principal) {
        Producto producto = productoService.createProducto(principal.getName(), request);
        return ResponseEntity.ok(ProductoMapper.toDTO(producto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.getProducto(id));
    }

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> getAll() {
        return ResponseEntity.ok(productoService.getAllProductos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> update(@PathVariable Long id, @RequestBody ProductoRequest req) {
        return ResponseEntity.ok(productoService.updateProducto(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productoService.deleteProducto(id);
        return ResponseEntity.noContent().build();
    }

    // Extra
    @GetMapping("/stock")
    public ResponseEntity<List<ProductoDTO>> getConStock() {
        return ResponseEntity.ok(productoService.getProductosConStock());
    }

    @GetMapping("/marca/{marcaId}")
    public ResponseEntity<List<ProductoDTO>> getPorMarca(@PathVariable Long marcaId) {
        return ResponseEntity.ok(productoService.getProductosPorMarca(marcaId));
    }

    @GetMapping("/categoria/{categoriaId}")
    public ResponseEntity<List<ProductoDTO>> getPorCategoria(@PathVariable Long categoriaId) {
        return ResponseEntity.ok(productoService.getProductosPorCategoria(categoriaId));
    }

}
