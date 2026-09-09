package com.example.patientcrud.exception;

/**
 * Thrown when a requested patient ID doesn't exist. Caught
 * globally by GlobalExceptionHandler and turned into HTTP 404.
 */
public class PatientNotFoundException extends RuntimeException {
    public PatientNotFoundException(Object id) {
        super("Patient not found with id: " + id);
    }
}
