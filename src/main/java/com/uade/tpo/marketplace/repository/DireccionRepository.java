package com.uade.tpo.marketplace.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.uade.tpo.marketplace.entity.Direccion;
import com.uade.tpo.marketplace.entity.Usuario;

@Repository
public interface DireccionRepository extends JpaRepository<Direccion, Long> {
    Optional<Direccion> findByUsuarioId(Long usuarioId);
    Optional<Direccion> findByUsuario(Usuario usuario);
    void deleteByUsuario(Usuario usuario);
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("delete from Direccion d where d.usuario.id = :usuarioId")
    int deleteByUsuarioId(@Param("usuarioId") Long usuarioId);
}
