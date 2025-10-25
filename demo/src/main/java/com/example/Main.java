package com.example;
import com.example.calculator.*;
import com.example.exceptions.CalculatorException;
import com.example.utils.InputValidator;

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static BasicCalculator basicCalc = new BasicCalculator();
    private static ScientificCalculator sciCalc = new ScientificCalculator();
    private static UnitConverter converter = new UnitConverter();

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("  ENHANCED CONSOLE-BASED CALCULATOR PROJECT  ");
        System.out.println("==============================================\n");

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = InputValidator.getIntInput(scanner, "Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        handleBasicArithmetic();
                        break;
                    case 2:
                        handleScientificCalculations();
                        break;
                    case 3:
                        handleUnitConversions();
                        break;
                    case 4:
                        System.out.println("\n-> Thank you for using Enhanced Calculator!");
                        running = false;
                        break;
                    default:
                        System.out.println("!! Invalid choice! Please select 1-4.");
                }
            } catch (CalculatorException e) {
                System.out.println("!! Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("!! Unexpected error: " + e.getMessage());
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Basic Arithmetic Operations");
        System.out.println("2. Scientific Calculations");
        System.out.println("3. Unit Conversions");
        System.out.println("4. Exit");
        System.out.println("================================");
    }

    private static void handleBasicArithmetic() throws CalculatorException {
        System.out.println("\n--- Basic Arithmetic Operations ---");
        double num1 = InputValidator.getDoubleInput(scanner, "Enter first number: ");
        double num2 = InputValidator.getDoubleInput(scanner, "Enter second number: ");
        
        System.out.println("\nOperations: (+) Add  (-) Subtract  (*) Multiply  (/) Divide");
        System.out.print("Choose operation: ");
        char operation = scanner.next().charAt(0);
        scanner.nextLine(); // consume newline

        double result = 0;
        switch (operation) {
            case '+':
                result = basicCalc.add(num1, num2);
                System.out.println("\n-> Result: " + num1 + " + " + num2 + " = " + result);
                break;
            case '-':
                result = basicCalc.subtract(num1, num2);
                System.out.println("\n-> Result: " + num1 + " - " + num2 + " = " + result);
                break;
            case '*':
                result = basicCalc.multiply(num1, num2);
                System.out.println("\n-> Result: " + num1 + " * " + num2 + " = " + result);
                break;
            case '/':
                result = basicCalc.divide(num1, num2);
                System.out.println("\n-> Result: " + num1 + " ÷ " + num2 + " = " + result);
                break;
            default:
                throw new CalculatorException("Invalid operation! Use +, -, *, or /");
        }
    }

    private static void handleScientificCalculations() throws CalculatorException {
        System.out.println("\n--- Scientific Calculations ---");
        System.out.println("1. Square Root (√)");
        System.out.println("2. Power (xⁿ)");
        System.out.println("3. Sine (sin)");
        System.out.println("4. Cosine (cos)");
        System.out.println("5. Tangent (tan)");
        System.out.println("6. Logarithm (log)");
        System.out.println("7. Natural Logarithm (ln)");
        System.out.println("8. Factorial (n!)");
        
        int choice = InputValidator.getIntInput(scanner, "Choose operation: ");
        
        switch (choice) {
            case 1:
                double num = InputValidator.getDoubleInput(scanner, "Enter number: ");
                double sqrtResult = sciCalc.squareRoot(num);
                System.out.println("\n-> √" + num + " = " + sqrtResult);
                break;
            case 2:
                double base = InputValidator.getDoubleInput(scanner, "Enter base: ");
                double exponent = InputValidator.getDoubleInput(scanner, "Enter exponent: ");
                double powerResult = sciCalc.power(base, exponent);
                System.out.println("\n-> " + base + "^" + exponent + " = " + powerResult);
                break;
            case 3:
                double angle = InputValidator.getDoubleInput(scanner, "Enter angle (degrees): ");
                double sinResult = sciCalc.sine(angle);
                System.out.println("\n-> sin(" + angle + "°) = " + sinResult);
                break;
            case 4:
                double cosAngle = InputValidator.getDoubleInput(scanner, "Enter angle (degrees): ");
                double cosResult = sciCalc.cosine(cosAngle);
                System.out.println("\n-> cos(" + cosAngle + "°) = " + cosResult);
                break;
            case 5:
                double tanAngle = InputValidator.getDoubleInput(scanner, "Enter angle (degrees): ");
                double tanResult = sciCalc.tangent(tanAngle);
                System.out.println("\n-> tan(" + tanAngle + "°) = " + tanResult);
                break;
            case 6:
                double logNum = InputValidator.getDoubleInput(scanner, "Enter number: ");
                double logResult = sciCalc.logarithm(logNum);
                System.out.println("\n-> log(" + logNum + ") = " + logResult);
                break;
            case 7:
                double lnNum = InputValidator.getDoubleInput(scanner, "Enter number: ");
                double lnResult = sciCalc.naturalLog(lnNum);
                System.out.println("\n-> ln(" + lnNum + ") = " + lnResult);
                break;
            case 8:
                int factNum = InputValidator.getIntInput(scanner, "Enter number: ");
                double factResult = sciCalc.factorial(factNum);
                System.out.println("\n-> " + factNum + "! = " + factResult);
                break;
            default:
                throw new CalculatorException("Invalid choice! Select 1-8.");
        }
    }

    private static void handleUnitConversions() throws CalculatorException {
        System.out.println("\n--- Unit Conversions ---");
        System.out.println("1. Temperature Conversion");
        System.out.println("2. Currency Conversion");
        System.out.println("3. Length Conversion");
        
        int choice = InputValidator.getIntInput(scanner, "Choose conversion type: ");
        
        switch (choice) {
            case 1:
                handleTemperatureConversion();
                break;
            case 2:
                handleCurrencyConversion();
                break;
            case 3:
                handleLengthConversion();
                break;
            default:
                throw new CalculatorException("Invalid choice! Select 1-3.");
        }
    }

    private static void handleTemperatureConversion() {
        System.out.println("\n1. Celsius -> Fahrenheit");
        System.out.println("2. Fahrenheit -> Celsius");
        System.out.println("3. Celsius -> Kelvin");
        System.out.println("4. Kelvin -> Celsius");
        
        int choice = InputValidator.getIntInput(scanner, "Choose: ");
        double temp = InputValidator.getDoubleInput(scanner, "Enter temperature: ");
        
        switch (choice) {
            case 1:
                System.out.println("\n-> " + temp + "°C = " + converter.celsiusToFahrenheit(temp) + "°F");
                break;
            case 2:
                System.out.println("\n-> " + temp + "°F = " + converter.fahrenheitToCelsius(temp) + "°C");
                break;
            case 3:
                System.out.println("\n-> " + temp + "°C = " + converter.celsiusToKelvin(temp) + "K");
                break;
            case 4:
                System.out.println("\n-> " + temp + "K = " + converter.kelvinToCelsius(temp) + "°C");
                break;
        }
    }

    private static void handleCurrencyConversion() {
        System.out.println("\n1. USD -> INR");
        System.out.println("2. INR -> USD");
        System.out.println("3. EUR -> INR");
        System.out.println("4. GBP -> INR");
        
        int choice = InputValidator.getIntInput(scanner, "Choose: ");
        double amount = InputValidator.getDoubleInput(scanner, "Enter amount: ");
        
        switch (choice) {
            case 1:
                System.out.println("\n-> $" + amount + " = ₹" + String.format("%.2f", converter.usdToInr(amount)));
                break;
            case 2:
                System.out.println("\n-> ₹" + amount + " = $" + String.format("%.2f", converter.inrToUsd(amount)));
                break;
            case 3:
                System.out.println("\n-> €" + amount + " = ₹" + String.format("%.2f", converter.eurToInr(amount)));
                break;
            case 4:
                System.out.println("\n-> £" + amount + " = ₹" + String.format("%.2f", converter.gbpToInr(amount)));
                break;
        }
    }

    private static void handleLengthConversion() {
        System.out.println("\n1. Meters -> Feet");
        System.out.println("2. Feet -> Meters");
        System.out.println("3. Kilometers -> Miles");
        System.out.println("4. Miles -> Kilometers");
        
        int choice = InputValidator.getIntInput(scanner, "Choose: ");
        double length = InputValidator.getDoubleInput(scanner, "Enter length: ");
        
        switch (choice) {
            case 1:
                System.out.println("\n-> " + length + "m = " + String.format("%.2f", converter.metersToFeet(length)) + " feet");
                break;
            case 2:
                System.out.println("\n-> " + length + " feet = " + String.format("%.2f", converter.feetToMeters(length)) + "m");
                break;
            case 3:
                System.out.println("\n-> " + length + "km = " + String.format("%.2f", converter.kmToMiles(length)) + " miles");
                break;
            case 4:
                System.out.println("\n-> " + length + " miles = " + String.format("%.2f", converter.milesToKm(length)) + "km");
                break;
        }
    }
}
