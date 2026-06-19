package ec.edu.espe.usuarios.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FondosInsuficientesException.class)
    public ResponseEntity<Map<String, Object>> handleFondosInsuficientes(FondosInsuficientesException ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("error", "Fondos insuficientes");
        body.put("detalle", String.format("El capital disponible ($%.2f) es insuficiente para adquirir cualquier producto de la lista.", ex.getCapitalDisponible()));
        body.put("capital_disponible", ex.getCapitalDisponible());
        body.put("producto_mas_barato", ex.getProductoMasBarato());
        body.put("diferencia_necesaria", ex.getDiferenciaNecesaria());
        body.put("recomendacion", "Aumente su capital o consulte productos con menor inversión mínima.");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<Map<String, Object>> handleEmailAlreadyExists(EmailAlreadyExistsException ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("error", "Email ya registrado");
        body.put("detalle", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    @ExceptionHandler(CapitalExcedeLimiteException.class)
    public ResponseEntity<Map<String, Object>> handleCapitalExcedeLimite(CapitalExcedeLimiteException ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("error", "Capital excedido");
        body.put("detalle", ex.getMessage());
        body.put("capital_solicitado", ex.getCapitalSolicitado());
        body.put("capital_disponible_usuario", ex.getCapitalDisponible());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("error", "Error de validación de datos");
        
        Map<String, String> errors = ex.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        error -> error.getDefaultMessage() != null ? error.getDefaultMessage() : "Valor inválido",
                        (existing, replacement) -> existing + ", " + replacement,
                        LinkedHashMap::new
                ));
        body.put("validaciones", errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> handleRuntimeExceptions(RuntimeException ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("error", "Error en el sistema");
        body.put("detalle", ex.getMessage());
        
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        if (ex.getMessage() != null && ex.getMessage().contains("not found")) {
            status = HttpStatus.NOT_FOUND;
        }
        return ResponseEntity.status(status).body(body);
    }
}

