package com.uade.tpo.marketplace.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uade.tpo.marketplace.entity.ImagenProducto;

@Repository
public interface ImagenProductoRepository extends JpaRepository <ImagenProducto, Long>{
    List<ImagenProducto> findByProductoId(Long productoId);
}
