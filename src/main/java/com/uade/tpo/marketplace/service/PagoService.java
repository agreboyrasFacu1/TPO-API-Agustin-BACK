package com.uade.tpo.marketplace.service;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.uade.tpo.marketplace.entity.EstadoPago;
import com.uade.tpo.marketplace.entity.Orden;
import com.uade.tpo.marketplace.entity.Pago;
import com.uade.tpo.marketplace.entity.Usuario;
import com.uade.tpo.marketplace.entity.dto.PagoDTO;
import com.uade.tpo.marketplace.entity.mappers.PagoMapper;
import com.uade.tpo.marketplace.repository.OrdenRepository;
import com.uade.tpo.marketplace.repository.PagoRepository;
import com.uade.tpo.marketplace.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PagoService {

    private final PagoRepository pagoRepo;
    private final OrdenRepository ordenRepo;
    private final UsuarioRepository usuarioRepo;

    private Orden getOrdenPropia(String email, Long ordenId) {
        Usuario u = usuarioRepo.findByEmail(email)
            .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + email));
        Orden o = ordenRepo.findById(ordenId)
            .orElseThrow(() -> new IllegalArgumentException("Orden no encontrada: " + ordenId));
        if (!o.getUsuario().getId().equals(u.getId())) {
            throw new IllegalStateException("No podés operar pagos de otra persona");
        }
        return o;
    }

    /** Inicia (o reinicia) un pago en estado PENDIENTE para la orden del usuario */
    public PagoDTO iniciarPago(String email, Long ordenId) {
        Orden o = getOrdenPropia(email, ordenId);

        Pago p = pagoRepo.findByOrden(o).orElseGet(() -> {
            Pago nuevo = new Pago();
            nuevo.setOrden(o);
            return nuevo;
        });

        p.setDescripcion("Pago de orden " + o.getId());
        p.setMonto(o.getTotal() != null ? o.getTotal().doubleValue() : 0.0);
        p.setMoneda("ARS");
        p.setEstado(EstadoPago.PENDIENTE); 
        p.setFecha(new Date());
        p.setTransaccionRef("PAG-" + System.currentTimeMillis());

        return PagoMapper.toDTO(pagoRepo.save(p));
    }

    public PagoDTO obtenerPagoDeOrden(String email, Long ordenId) {
        Orden o = getOrdenPropia(email, ordenId);
        Pago p = pagoRepo.findByOrden(o)
                .orElseThrow(() -> new IllegalStateException("La orden no tiene pago iniciado"));
        return PagoMapper.toDTO(p);
    }

    public List<PagoDTO> misPagos(String email) {
        Usuario u = usuarioRepo.findByEmail(email)
            .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + email));
        return pagoRepo.findAll().stream()
            .filter(p -> p.getOrden() != null && p.getOrden().getUsuario().getId().equals(u.getId()))
            .map(PagoMapper::toDTO)
            .toList();
    }

    public PagoDTO aprobar(String email, Long ordenId) {
        Orden o = getOrdenPropia(email, ordenId);
        Pago p = pagoRepo.findByOrden(o)
                .orElseThrow(() -> new IllegalStateException("La orden no tiene pago iniciado"));
        p.setEstado(EstadoPago.APROBADO);
        p.setFecha(new Date());
        return PagoMapper.toDTO(pagoRepo.save(p));
    }

    public PagoDTO rechazar(String email, Long ordenId) {
        Orden o = getOrdenPropia(email, ordenId);
        Pago p = pagoRepo.findByOrden(o)
                .orElseThrow(() -> new IllegalStateException("La orden no tiene pago iniciado"));
        p.setEstado(EstadoPago.RECHAZADO);
        p.setFecha(new Date());
        return PagoMapper.toDTO(pagoRepo.save(p));
    }
}
