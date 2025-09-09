package com.uade.tpo.marketplace.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uade.tpo.marketplace.entity.Orden;
import com.uade.tpo.marketplace.entity.Pago;

public interface PagoRepository extends JpaRepository<Pago, Long> {
    Optional<Pago> findByOrden(Orden orden);
}
