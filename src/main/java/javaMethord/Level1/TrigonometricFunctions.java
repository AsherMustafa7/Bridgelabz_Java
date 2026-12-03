package javaMethord.Level1;/*
12. Write a program to calculate various trigonometric functions using Math class given an angle in degrees

Hint =>
1. Method to calculate various trigonometric functions, Firstly convert to radians and then use Math function to find sine, cosine and tangent.

public double[] calculateTrigonometricFunctions(double angle)
* Author: Asher Mustafa
* Date: 24-09-2026
*/

// Import Scanner class to read user input
import java.util.Scanner;

// Define the TrigonometricFunctions class
public class TrigonometricFunctions {
    // Method to compute sine, cosine, and tangent for an angle given in degrees
    public double[] calculateTrigonometricFunctions(double angle) {
        // Convert the angle from degrees to radians
        double radians = Math.toRadians(angle);

        // Compute the sine of the angle
        double sine = Math.sin(radians);
        // Compute the cosine of the angle
        double cosine = Math.cos(radians);
        // Compute the tangent of the angle
        double tangent = Math.tan(radians);

        // Return sine, cosine, and tangent values in a double array
        return new double[]{sine, cosine, tangent};
    }

    // Main method to execute the program
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner sc = new Scanner(System.in);
        // Create an instance of TrigonometricFunctions
        TrigonometricFunctions trigonometricFunctions = new TrigonometricFunctions();

        // Prompt the user to enter an angle in degrees
        System.out.print("Enter angle in degrees: ");
        // Read the angle as a double
        double angle = sc.nextDouble();

        // Call the method to compute trigonometric values for the angle
        double[] result = trigonometricFunctions.calculateTrigonometricFunctions(angle);

        // Display the sine value stored at index 0
        System.out.println("Sine: " + result[0]);
        // Display the cosine value stored at index 1
        System.out.println("Cosine: " + result[1]);
        // Display the tangent value stored at index 2
        System.out.println("Tangent: " + result[2]);

        // Close the Scanner to release input resources
        sc.close();
    }
}
