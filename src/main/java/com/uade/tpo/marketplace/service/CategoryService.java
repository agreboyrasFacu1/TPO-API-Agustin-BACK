package com.uade.tpo.marketplace.service;


import java.util.List;
import java.util.Optional;

import com.uade.tpo.marketplace.entity.Category;
import com.uade.tpo.marketplace.exceptions.CategoryDuplicateException;


public interface CategoryService {

    public List<Category> getCategories();
    
    public Optional<Category> getCategoryById(Long categoryId);
    
    public Category createCategory(String nombre, String slug,int Orden) throws CategoryDuplicateException;

    Category updateCategory(Long id, String nombre, String slug, int orden, Boolean activa) throws CategoryDuplicateException;

    void deleteCategory(Long id);
}
