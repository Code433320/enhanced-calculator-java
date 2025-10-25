package com.example.calculator;

import com.example.exceptions.CalculatorException;

/**
 * BasicCalculator class handles basic arithmetic operations
 * @author Your Name
 * @version 1.0
 */
public class BasicCalculator {
    
    /**
     * Adds two numbers
     * @param a First number
     * @param b Second number
     * @return Sum of a and b
     */
    public double add(double a, double b) {
        return a + b;
    }
    
    /**
     * Subtracts second number from first
     * @param a First number
     * @param b Second number
     * @return Difference of a and b
     */
    public double subtract(double a, double b) {
        return a - b;
    }
    
    /**
     * Multiplies two numbers
     * @param a First number
     * @param b Second number
     * @return Product of a and b
     */
    public double multiply(double a, double b) {
        return a * b;
    }
    
    /**
     * Divides first number by second
     * @param a Dividend
     * @param b Divisor
     * @return Quotient of a divided by b
     * @throws CalculatorException if divisor is zero
     */
    public double divide(double a, double b) throws CalculatorException {
        if (b == 0) {
            throw new CalculatorException("Division by zero is not allowed!");
        }
        return a / b;
    }
    
    /**
     * Calculates modulus of two numbers
     * @param a First number
     * @param b Second number
     * @return Remainder of a divided by b
     * @throws CalculatorException if divisor is zero
     */
    public double modulus(double a, double b) throws CalculatorException {
        if (b == 0) {
            throw new CalculatorException("Modulus by zero is not allowed!");
        }
        return a % b;
    }
}
