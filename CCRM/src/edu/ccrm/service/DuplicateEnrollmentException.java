package edu.ccrm.service;

/**
 * Thrown when a student is already enrolled in the same course.
 */
public class DuplicateEnrollmentException extends Exception {
    public DuplicateEnrollmentException(String message) {
        super(message);
    }
}

