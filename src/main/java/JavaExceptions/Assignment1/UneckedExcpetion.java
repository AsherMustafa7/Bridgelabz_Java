package JavaExceptions.Assignment1;

/*
Write a Java program to demonstrate handling unchecked exceptions (ArithmeticException and InputMismatchException) during user-input division.

Hint =>
1. Read numerator and denominator integers from the console using Scanner inside try-with-resources.
2. Perform integer division and display the result.
3. Catch ArithmeticException for division by zero and InputMismatchException for invalid integer inputs.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Import InputMismatchException to handle non-integer input
import java.util.InputMismatchException;
// Import Scanner to read user input from the console
import java.util.Scanner;

// Main class demonstrating unchecked exception handling
public class UneckedExcpetion {
    // Entry point of the program
    public static void main(String[] args) {
        // Open Scanner in try-with-resources for automatic cleanup
        try (Scanner sc = new Scanner(System.in)) {
            // Prompt the user to enter the numerator
            System.out.print("Enter numerator: ");
            // Read the numerator integer
            int a = sc.nextInt();

            // Prompt the user to enter the denominator
            System.out.print("Enter denominator: ");
            // Read the denominator integer
            int b = sc.nextInt();

            // Perform division and print the result
            System.out.println("Result: " + (a / b));

        // Catch unchecked ArithmeticException when dividing by zero
        } catch (ArithmeticException e) {
            // Display error message for division by zero
            System.out.println("Cannot divide by zero!");
        // Catch unchecked InputMismatchException when input is not an integer
        } catch (InputMismatchException e) {
            // Display error message for invalid integer input
            System.out.println("Please enter valid integers.");
        }
    }
}
