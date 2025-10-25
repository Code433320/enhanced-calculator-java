package com.example.calculator;

import com.example.exceptions.CalculatorException;

/**
 * ScientificCalculator class handles advanced mathematical operations
 * @author Your Name
 * @version 1.0
 */
public class ScientificCalculator {
    
    /**
     * Calculates square root of a number
     * @param number Input number
     * @return Square root of the number
     * @throws CalculatorException if number is negative
     */
    public double squareRoot(double number) throws CalculatorException {
        if (number < 0) {
            throw new CalculatorException("Cannot calculate square root of negative number!");
        }
        return Math.sqrt(number);
    }
    
    /**
     * Calculates power of a number
     * @param base Base number
     * @param exponent Exponent value
     * @return base raised to the power of exponent
     */
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }
    
    /**
     * Calculates sine of an angle
     * @param angleInDegrees Angle in degrees
     * @return Sine value
     */
    public double sine(double angleInDegrees) {
        double radians = Math.toRadians(angleInDegrees);
        return Math.sin(radians);
    }
    
    /**
     * Calculates cosine of an angle
     * @param angleInDegrees Angle in degrees
     * @return Cosine value
     */
    public double cosine(double angleInDegrees) {
        double radians = Math.toRadians(angleInDegrees);
        return Math.cos(radians);
    }
    
    /**
     * Calculates tangent of an angle
     * @param angleInDegrees Angle in degrees
     * @return Tangent value
     */
    public double tangent(double angleInDegrees) {
        double radians = Math.toRadians(angleInDegrees);
        return Math.tan(radians);
    }
    
    /**
     * Calculates base-10 logarithm
     * @param number Input number
     * @return Logarithm value
     * @throws CalculatorException if number is non-positive
     */
    public double logarithm(double number) throws CalculatorException {
        if (number <= 0) {
            throw new CalculatorException("Logarithm undefined for non-positive numbers!");
        }
        return Math.log10(number);
    }
    
    /**
     * Calculates natural logarithm (base e)
     * @param number Input number
     * @return Natural logarithm value
     * @throws CalculatorException if number is non-positive
     */
    public double naturalLog(double number) throws CalculatorException {
        if (number <= 0) {
            throw new CalculatorException("Natural log undefined for non-positive numbers!");
        }
        return Math.log(number);
    }
    
    /**
     * Calculates factorial of a number
     * @param n Input number
     * @return Factorial of n
     * @throws CalculatorException if n is negative
     */
    public double factorial(int n) throws CalculatorException {
        if (n < 0) {
            throw new CalculatorException("Factorial not defined for negative numbers!");
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        
        double result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
