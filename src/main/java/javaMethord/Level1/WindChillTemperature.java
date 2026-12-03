package javaMethord.Level1;/*
11. Write a program calculate the wind chill temperature given the temperature and wind speed

Hint =>
1. Write a method to calculate the wind chill temperature using the formula

windChill = 35.74 + 0.6215 * temp + (0.4275 * temp - 35.75) * windSpeed^0.16
public double calculateWindChill(double temperature, double windSpeed)
* Author: Asher Mustafa
* Date: 24-09-2026
*/

// Import Scanner class to read user input
import java.util.Scanner;

// Define the WindChillTemperature class
public class WindChillTemperature {
    // Method to calculate wind chill temperature from temperature (F) and wind speed (mph)
    public double calculateWindChill(double temperature, double windSpeed) {
        // Apply the wind chill formula using Math.pow for windSpeed^0.16 and return the result
        return 35.74
                + 0.6215 * temperature
                + (0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16);
    }

    // Main method to execute the program
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner sc = new Scanner(System.in);
        // Create an instance of WindChillTemperature
        WindChillTemperature windChillTemperature = new WindChillTemperature();

        // Prompt the user to enter the temperature in Fahrenheit
        System.out.print("Enter temperature in Fahrenheit: ");
        // Read the temperature as a double
        double temperature = sc.nextDouble();
        // Prompt the user to enter the wind speed in miles per hour
        System.out.print("Enter wind speed in mph: ");
        // Read the wind speed as a double
        double windSpeed = sc.nextDouble();

        // Call the method to compute the wind chill temperature
        double windChill = windChillTemperature.calculateWindChill(temperature, windSpeed);

        // Display the computed wind chill temperature
        System.out.println("Wind Chill Temperature: " + windChill);

        // Close the Scanner to release input resources
        sc.close();
    }
}
