package com.uade.tpo.marketplace.service;


import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uade.tpo.marketplace.repository.CategoryRepository;
import com.uade.tpo.marketplace.entity.*;
import com.uade.tpo.marketplace.exceptions.CategoryDuplicateException;

@Service
public class CategoryServiceImp implements CategoryService{
    
    @Autowired
    private CategoryRepository CategoryRepository;

    public List<Category> getCategories() {
        return CategoryRepository.findAll();
    }
    
    public Optional<Category> getCategoryById(Long categoryId) {
        return CategoryRepository.findById(categoryId);
    }
    

  
    public Category createCategory(String nombre, String slug,int orden) throws CategoryDuplicateException {
        List<Category> categories = CategoryRepository.findByNombre(nombre);
       if (!categories.isEmpty()) {
        throw new CategoryDuplicateException();
        }
        return CategoryRepository.save(new Category(nombre, slug, orden));
        
    }

    public Category updateCategory(Long id, String nombre, String slug, int orden, Boolean activa) throws CategoryDuplicateException {
        Optional<Category> optional = CategoryRepository.findById(id);
        if (optional.isEmpty()) {
            throw new RuntimeException("Categoría no encontrada con id: " + id);
        }

        Category category = optional.get();

        // Validar duplicado por nombre
        List<Category> existing = CategoryRepository.findByNombre(nombre);
        if (!existing.isEmpty() && !existing.get(0).getId().equals(id)) {
            throw new CategoryDuplicateException();
        }

        category.setNombre(nombre);
        category.setSlug(slug);
        category.setOrden(orden);
        category.setActiva(activa);
        category.setFechaActualizacion(new Date());

        return CategoryRepository.save(category);
    }

    public void deleteCategory(Long id) {
        if (!CategoryRepository.existsById(id)) {
            throw new RuntimeException("Categoría no encontrada con id: " + id);
        }
        CategoryRepository.deleteById(id);
    }
    
}
