package com.uade.tpo.marketplace.controllers;

import java.security.Principal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.uade.tpo.marketplace.entity.dto.CarritoDTO;
import com.uade.tpo.marketplace.entity.dto.CarritoItemRequest;
import com.uade.tpo.marketplace.entity.mappers.CarritoMapper;
import com.uade.tpo.marketplace.service.CarritoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/carrito") // protegido en SecurityConfig para rol CLIENTE
@RequiredArgsConstructor
public class CarritoController {

    private final CarritoService service;

    @GetMapping
    public ResponseEntity<CarritoDTO> getMyCart(Principal principal) {
        var c = service.getOrCreateCartByEmail(principal.getName());
        return ResponseEntity.ok(CarritoMapper.toDTO(c));
    }

    @PostMapping("/items")
    public ResponseEntity<CarritoDTO> addItem(@RequestBody CarritoItemRequest req, Principal principal) {
        var c = service.addItem(principal.getName(), req.getProductoId(), req.getCantidad());
        return ResponseEntity.ok(CarritoMapper.toDTO(c));
    }

    @PutMapping("/items/{itemId}")
    public ResponseEntity<CarritoDTO> updateItem(@PathVariable Long itemId,
                                                 @RequestBody CarritoItemRequest req,
                                                 Principal principal) {
        var c = service.updateItem(principal.getName(), itemId, req.getCantidad());
        return ResponseEntity.ok(CarritoMapper.toDTO(c));
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<CarritoDTO> removeItem(@PathVariable Long itemId, Principal principal) {
        var c = service.removeItem(principal.getName(), itemId);
        return ResponseEntity.ok(CarritoMapper.toDTO(c));
    }

    @DeleteMapping
    public ResponseEntity<Void> empty(Principal principal) {
        service.empty(principal.getName());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/checkout")
    public ResponseEntity<CarritoDTO> checkout(Principal principal) {
        var c = service.checkout(principal.getName());
        return ResponseEntity.ok(CarritoMapper.toDTO(c));
    }
}
