package com.andesfin.exception;

import com.andesfin.dto.ErrorResponseDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FondosInsuficientesException.class)
    public ResponseEntity<ErrorResponseDTO> handleFondosInsuficientesException(
            FondosInsuficientesException ex) {
        
        log.warn("Excepción de fondos insuficientes: {}", ex.getMessage());
        
        ErrorResponseDTO response = ErrorResponseDTO.builder()
            .error("Fondos insuficientes")
            .detalle("El capital disponible (" + String.format("$%.2f", ex.getCapitalDisponible()) + 
                    ") es insuficiente para adquirir cualquier producto de la lista.")
            .capital_disponible(ex.getCapitalDisponible())
            .producto_mas_barato(ex.getProductoMasBarato())
            .diferencia_necesaria(ex.getDiferenciaNecesaria())
            .recomendacion("Aumente su capital o consulte productos con menor inversión mínima.")
            .build();
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleResourceNotFoundException(
            ResourceNotFoundException ex, WebRequest request) {
        
        log.warn("Recurso no encontrado: {}", ex.getMessage());
        
        Map<String, String> response = new HashMap<>();
        response.put("error", "Recurso no encontrado");
        response.put("detalle", ex.getMessage());
        
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(
            MethodArgumentNotValidException ex) {
        
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        Map<String, Object> response = new HashMap<>();
        response.put("error", "Validación fallida");
        response.put("errores", errors);
        
        log.warn("Errores de validación: {}", errors);
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGlobalException(
            Exception ex, WebRequest request) {
        
        log.error("Error no manejado: {}", ex.getMessage(), ex);
        
        Map<String, String> response = new HashMap<>();
        response.put("error", "Error interno del servidor");
        response.put("detalle", ex.getMessage());
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
