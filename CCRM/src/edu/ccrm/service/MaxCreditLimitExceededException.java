package edu.ccrm.service;

/**
 * Thrown when a student exceeds the maximum credit limit in a semester.
 */
public class MaxCreditLimitExceededException extends Exception {
    public MaxCreditLimitExceededException(String message) {
        super(message);
    }
}

