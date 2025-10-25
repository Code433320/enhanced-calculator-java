package com.example.exceptions;

/**
 * Custom exception class for calculator-related errors
 * @author Your Name
 * @version 1.0
 */
public class CalculatorException extends Exception {
    
    /**
     * Constructor with error message
     * @param message Error message
     */
    public CalculatorException(String message) {
        super(message);
    }
    
    /**
     * Constructor with error message and cause
     * @param message Error message
     * @param cause Throwable cause
     */
    public CalculatorException(String message, Throwable cause) {
        super(message, cause);
    }
}
