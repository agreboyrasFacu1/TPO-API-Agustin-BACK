package com.uade.tpo.marketplace.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

public class CategoryExceptions {
    @ResponseStatus(code = HttpStatus.BAD_REQUEST, reason = "La categoría que se intenta agregar está duplicada")
    public static class CategoryDuplicateException extends RuntimeException {
        public CategoryDuplicateException(String message) {
            super(message);
        }
    }

    @ResponseStatus(code = HttpStatus.NOT_FOUND, reason = "La categoría no fue encontrada")
    public static class CategoryNotFoundException extends RuntimeException {
        public CategoryNotFoundException(String message) {
            super(message);
        }
    }

    @ResponseStatus(code = HttpStatus.BAD_REQUEST, reason = "Error en los datos de la categoría")
    public static class CategoryDataException extends RuntimeException {
        public CategoryDataException(String message) {
            super(message);
        }
    }
}
