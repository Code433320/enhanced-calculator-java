package com.example.utils;

import java.util.Scanner;

/**
 * InputValidator class handles user input validation and error handling
 * @author Your Name
 * @version 1.0
 */
public class InputValidator {
    
    /**
     * Gets valid integer input from user
     * @param scanner Scanner object
     * @param prompt Prompt message to display
     * @return Valid integer input
     */
    public static int getIntInput(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine(); // consume newline
                return value;
            } catch (Exception e) {
                System.out.println("⚠ Invalid input! Please enter a valid integer.");
                scanner.nextLine(); // clear invalid input
            }
        }
    }
    
    /**
     * Gets valid double input from user
     * @param scanner Scanner object
     * @param prompt Prompt message to display
     * @return Valid double input
     */
    public static double getDoubleInput(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = scanner.nextDouble();
                scanner.nextLine(); // consume newline
                return value;
            } catch (Exception e) {
                System.out.println("⚠ Invalid input! Please enter a valid number.");
                scanner.nextLine(); // clear invalid input
            }
        }
    }
    
    /**
     * Gets valid string input from user
     * @param scanner Scanner object
     * @param prompt Prompt message to display
     * @return Valid string input
     */
    public static String getStringInput(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
