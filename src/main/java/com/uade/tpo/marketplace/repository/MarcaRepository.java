package com.uade.tpo.marketplace.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.uade.tpo.marketplace.entity.Marca;

@Repository
public interface MarcaRepository extends JpaRepository<Marca,Long>{
    @Query("SELECT m FROM Marca m WHERE m.nombre = ?1")
    List<Marca> findByNombre(String nombre);
}
