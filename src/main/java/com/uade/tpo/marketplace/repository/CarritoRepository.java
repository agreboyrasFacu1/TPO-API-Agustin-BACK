package com.uade.tpo.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uade.tpo.marketplace.entity.Carrito;
import com.uade.tpo.marketplace.entity.Usuario;

import java.util.List;
import java.util.Optional;


@Repository
public interface CarritoRepository extends JpaRepository<Carrito,Long>{
    Optional<Carrito> findByUsuario(Usuario usuario);
}
