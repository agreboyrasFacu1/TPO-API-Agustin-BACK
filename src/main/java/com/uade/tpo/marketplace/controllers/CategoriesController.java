package com.uade.tpo.marketplace.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uade.tpo.marketplace.service.CategoryService;
import com.uade.tpo.marketplace.service.CategoryServiceImp;

import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.uade.tpo.marketplace.entity.*;
import com.uade.tpo.marketplace.entity.dto.CategoryDTO;
import com.uade.tpo.marketplace.entity.dto.CategoryRequest;
import com.uade.tpo.marketplace.entity.mappers.CategoryMapper;
import com.uade.tpo.marketplace.exceptions.CategoryDuplicateException;



@RestController
@RequestMapping("categories")
public class CategoriesController {

    @Autowired
    private CategoryService categoryService;


    @GetMapping
    public ResponseEntity<List<CategoryDTO>> getCategories() {
        return ResponseEntity.ok(CategoryMapper.toDTOList(categoryService.getCategories()));
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable Long categoryId) {
        return categoryService.getCategoryById(categoryId)
            .map(CategoryMapper::toDTO)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.noContent().build());
    }

    @PostMapping
    public ResponseEntity<Object> createCategory(@RequestBody CategoryRequest categoryRequest)
            throws CategoryDuplicateException {
        Category result = categoryService.createCategory(categoryRequest.getNombre(),categoryRequest.getSlug(),categoryRequest.getOrden());
        return ResponseEntity.created(URI.create("/categories/" + result.getId())).body(result);
    }

    @PutMapping("/{categoryId}")
    public ResponseEntity<Category> updateCategory(
            @PathVariable Long categoryId,
            @RequestBody CategoryRequest categoryRequest) throws CategoryDuplicateException {
        Category updated = categoryService.updateCategory(
                categoryId,
                categoryRequest.getNombre(),
                categoryRequest.getSlug(),
                categoryRequest.getOrden(),
                categoryRequest.getActiva()
        );
        return ResponseEntity.ok(updated);
    }

    
    @DeleteMapping("/{categoryId}")
    public ResponseEntity<Map<String, String>> deleteCategory(@PathVariable Long categoryId) {
    try {
        categoryService.deleteCategory(categoryId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Categoría eliminada con éxito (ID: " + categoryId + ")");
        return ResponseEntity.ok(response);
    } catch (RuntimeException e) {
        Map<String, String> response = new HashMap<>();
        response.put("error", e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
    
}
