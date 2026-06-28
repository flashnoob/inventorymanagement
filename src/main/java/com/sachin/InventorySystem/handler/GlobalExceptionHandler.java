package com.sachin.InventorySystem.handler;


import com.sachin.InventorySystem.exception.DuplicateResourceException;
import com.sachin.InventorySystem.exception.ResourceNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler  {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(
        ResourceNotFoundException ex) {
return ResponseEntity.status(HttpStatus.NOT_FOUND).body( Map.of("message", ex.getMessage()));
}

    @ExceptionHandler(DataIntegrityViolationException.class)
    public    ResponseEntity<?> handleDataIntegrityException(DataIntegrityViolationException ex ){
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<Map<String, String>> handleConflictException(DuplicateResourceException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", ex.getMessage()));

    }



}
