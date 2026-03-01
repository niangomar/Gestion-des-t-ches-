package com.unchk.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

// S'applique UNIQUEMENT aux @RestController (pas aux @Controller Thymeleaf)
@RestControllerAdvice(annotations = RestController.class)
public class GlobalExceptionHandler {

    @ExceptionHandler(TacheNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(TacheNotFoundException ex) {
        ex.printStackTrace();
        return buildError(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleAll(Exception ex) {
        // Affiche la VRAIE erreur dans la console IntelliJ
        System.err.println("=== ERREUR 500 ===");
        System.err.println("Type    : " + ex.getClass().getName());
        System.err.println("Message : " + ex.getMessage());
        if (ex.getCause() != null) {
            System.err.println("Cause   : " + ex.getCause().getMessage());
            if (ex.getCause().getCause() != null) {
                System.err.println("Cause2  : " + ex.getCause().getCause().getMessage());
            }
        }
        ex.printStackTrace();

        // Retourne les détails dans le JSON
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status",    500);
        body.put("timestamp", LocalDateTime.now());
        body.put("erreur",    ex.getClass().getSimpleName());
        body.put("message",   ex.getMessage());
        body.put("cause",     ex.getCause() != null ? ex.getCause().getMessage() : null);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

    private ResponseEntity<Map<String, Object>> buildError(String msg, HttpStatus status) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status",    status.value());
        body.put("timestamp", LocalDateTime.now());
        body.put("message",   msg);
        return ResponseEntity.status(status).body(body);
    }
}