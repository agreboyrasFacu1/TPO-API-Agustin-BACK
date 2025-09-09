package com.uade.tpo.marketplace.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.uade.tpo.marketplace.entity.*;
import java.util.List;


@Repository
public interface CategoryRepository extends JpaRepository<Category, Long>{
    
    @Query("SELECT c FROM Category c WHERE c.nombre = ?1")
    List<Category> findByNombre(String nombre);

}
