package javaMethord.Level1;/*
1. Write a program to input the Principal, Rate, and Time values and calculate Simple Interest.

Hint =>
1. Simple Interest = Principal * Rate * Time / 100
2. Take user input for principal, rate, time
3. Write a method to calculate the simple interest given principle, rate and time as parameters
4. Output The Simple Interest is ___ for Principal ___, Rate of Interest ___ and Time ___
* Author: Asher Mustafa
* Date: 24-09-2026
*/

// Import Scanner class to read user input
import java.util.Scanner;

// Define the SimpleInterest class
public class SimpleInterest {
    // Method to compute simple interest from principal, rate, and time
    public double calculateSimpleInterest(double principal, double rate, double time) {
        // Calculate and return (Principal * Rate * Time) / 100
        return principal * rate * time / 100;
    }

    // Main method to execute the program
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner sc = new Scanner(System.in);
        // Create an instance of SimpleInterest
        SimpleInterest simpleInterest = new SimpleInterest();

        // Prompt the user to enter the principal amount
        System.out.print("Enter Principal: ");
        // Read the principal value as a double
        double principal = sc.nextDouble();
        // Prompt the user to enter the rate of interest
        System.out.print("Enter Rate of Interest: ");
        // Read the rate of interest as a double
        double rate = sc.nextDouble();
        // Prompt the user to enter the time period
        System.out.print("Enter Time: ");
        // Read the time period as a double
        double time = sc.nextDouble();

        // Call the method to calculate the simple interest
        double interest = simpleInterest.calculateSimpleInterest(principal, rate, time);

        // Display the calculated simple interest along with the input values
        System.out.println("The Simple Interest is " + interest
                + " for Principal " + principal
                + ", Rate of Interest " + rate
                + " and Time " + time);

        // Close the Scanner to release input resources
        sc.close();
    }
}
