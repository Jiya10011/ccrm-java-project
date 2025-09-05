package edu.ccrm.service;

/**
 * Thrown when a student, course, or enrollment is not found.
 */
public class NotFoundException extends Exception {
    public NotFoundException(String message) {
        super(message);
    }
}

