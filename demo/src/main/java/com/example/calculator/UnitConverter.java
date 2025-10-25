package com.example.calculator;

/**
 * UnitConverter class handles various unit conversions
 * @author Your Name
 * @version 1.0
 */
public class UnitConverter {
    
    // Currency conversion rates (as of October 2025)
    private static final double USD_TO_INR = 85.04;
    private static final double EUR_TO_INR = 88.43;
    private static final double GBP_TO_INR = 104.72;
    
    // Temperature Conversions
    
    /**
     * Converts Celsius to Fahrenheit
     * @param celsius Temperature in Celsius
     * @return Temperature in Fahrenheit
     */
    public double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }
    
    /**
     * Converts Fahrenheit to Celsius
     * @param fahrenheit Temperature in Fahrenheit
     * @return Temperature in Celsius
     */
    public double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }
    
    /**
     * Converts Celsius to Kelvin
     * @param celsius Temperature in Celsius
     * @return Temperature in Kelvin
     */
    public double celsiusToKelvin(double celsius) {
        return celsius + 273.15;
    }
    
    /**
     * Converts Kelvin to Celsius
     * @param kelvin Temperature in Kelvin
     * @return Temperature in Celsius
     */
    public double kelvinToCelsius(double kelvin) {
        return kelvin - 273.15;
    }
    
    // Currency Conversions
    
    /**
     * Converts USD to INR
     * @param usd Amount in USD
     * @return Amount in INR
     */
    public double usdToInr(double usd) {
        return usd * USD_TO_INR;
    }
    
    /**
     * Converts INR to USD
     * @param inr Amount in INR
     * @return Amount in USD
     */
    public double inrToUsd(double inr) {
        return inr / USD_TO_INR;
    }
    
    /**
     * Converts EUR to INR
     * @param eur Amount in EUR
     * @return Amount in INR
     */
    public double eurToInr(double eur) {
        return eur * EUR_TO_INR;
    }
    
    /**
     * Converts GBP to INR
     * @param gbp Amount in GBP
     * @return Amount in INR
     */
    public double gbpToInr(double gbp) {
        return gbp * GBP_TO_INR;
    }
    
    // Length Conversions
    
    /**
     * Converts meters to feet
     * @param meters Length in meters
     * @return Length in feet
     */
    public double metersToFeet(double meters) {
        return meters * 3.28084;
    }
    
    /**
     * Converts feet to meters
     * @param feet Length in feet
     * @return Length in meters
     */
    public double feetToMeters(double feet) {
        return feet / 3.28084;
    }
    
    /**
     * Converts kilometers to miles
     * @param km Distance in kilometers
     * @return Distance in miles
     */
    public double kmToMiles(double km) {
        return km * 0.621371;
    }
    
    /**
     * Converts miles to kilometers
     * @param miles Distance in miles
     * @return Distance in kilometers
     */
    public double milesToKm(double miles) {
        return miles / 0.621371;
    }
}
