package com.uade.tpo.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uade.tpo.marketplace.entity.ItemOrden;
@Repository
public interface ItemOrdenRepository extends JpaRepository<ItemOrden,Long>{
    boolean existsByProductoId(Long productoId);
}
