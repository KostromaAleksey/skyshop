package org.skypro.skyshop.model.controller;

import org.skypro.skyshop.model.dto.ShopError;
import org.skypro.skyshop.model.exception.NoSuchProductException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ShopControllerAdvice {

    @ExceptionHandler(NoSuchProductException.class)
    public ResponseEntity<ShopError> handleNoSuchProductException(NoSuchProductException e) {
        return ResponseEntity.badRequest().body(new ShopError("404", e.getMessage()));
    }
}
