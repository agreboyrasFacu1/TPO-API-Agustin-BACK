package com.uade.tpo.marketplace.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uade.tpo.marketplace.entity.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long>{
    List<Producto> findByStockGreaterThan(Integer stock);
    List<Producto> findByMarca_Id(Long marcaId);
    List<Producto> findByCategoria_Id(Long categoriaId);
}
