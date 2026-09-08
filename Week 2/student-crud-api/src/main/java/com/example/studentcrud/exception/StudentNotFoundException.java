package com.example.studentcrud.exception;

/**
 * Custom (unchecked) exception thrown when a requested student
 * ID doesn't exist. Caught globally by GlobalExceptionHandler
 * and turned into a proper HTTP 404 response.
 */
public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(Object id) {
        super("Student not found with id: " + id);
    }
}
