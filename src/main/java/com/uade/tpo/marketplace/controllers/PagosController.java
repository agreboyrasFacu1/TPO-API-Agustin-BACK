package com.uade.tpo.marketplace.controllers;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.uade.tpo.marketplace.entity.dto.PagoDTO;
import com.uade.tpo.marketplace.service.PagoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/pagos")
@RequiredArgsConstructor
public class PagosController {

    private final PagoService pagoService;

    /** Inicia (o reinicia) el pago para una orden */
    @PostMapping("/orden/{ordenId}/iniciar")
    public ResponseEntity<PagoDTO> iniciar(Principal principal, @PathVariable Long ordenId) {
        return ResponseEntity.ok(pagoService.iniciarPago(principal.getName(), ordenId));
    }

    /** Obtiene el pago de una orden */
    @GetMapping("/orden/{ordenId}")
    public ResponseEntity<PagoDTO> obtener(Principal principal, @PathVariable Long ordenId) {
        return ResponseEntity.ok(pagoService.obtenerPagoDeOrden(principal.getName(), ordenId));
    }

    /** Lista todos mis pagos */
    @GetMapping
    public ResponseEntity<List<PagoDTO>> misPagos(Principal principal) {
        return ResponseEntity.ok(pagoService.misPagos(principal.getName()));
    }

    /** Marca el pago como aprobado */
    @PostMapping("/orden/{ordenId}/aprobar")
    public ResponseEntity<PagoDTO> aprobar(Principal principal, @PathVariable Long ordenId) {
        return ResponseEntity.ok(pagoService.aprobar(principal.getName(), ordenId));
    }

    /** Marca el pago como rechazado */
    @PostMapping("/orden/{ordenId}/rechazar")
    public ResponseEntity<PagoDTO> rechazar(Principal principal, @PathVariable Long ordenId) {
        return ResponseEntity.ok(pagoService.rechazar(principal.getName(), ordenId));
    }
}
