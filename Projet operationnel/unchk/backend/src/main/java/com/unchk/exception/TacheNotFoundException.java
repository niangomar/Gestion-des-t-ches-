package com.unchk.exception;

/**
 * Exception levée lorsqu'une tâche est introuvable en base de données.
 * Traduite en réponse HTTP 404 par le GlobalExceptionHandler.
 */
public class TacheNotFoundException extends RuntimeException {

    public TacheNotFoundException(String message) {
        super(message);
    }
}
