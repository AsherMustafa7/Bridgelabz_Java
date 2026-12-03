package JavaExceptions.Assignment1;

/*
Write a Java program to demonstrate the execution of a finally block during division with exception handling.

Hint =>
1. Read numerator and denominator integers from the user using Scanner inside try-with-resources.
2. Perform integer division and handle ArithmeticException and InputMismatchException in catch blocks.
3. Add a finally block that always prints "Operation completed" regardless of whether an exception occurs.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Import Scanner to read user input
import java.util.Scanner;
// Import InputMismatchException to handle non-integer input
import java.util.InputMismatchException;

// Main class demonstrating try-catch-finally execution
public class Finallyblock {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize Scanner in try-with-resources for automatic closing
        try (Scanner sc = new Scanner(System.in)) {
            // Prompt the user for the numerator
            System.out.print("Enter numerator: ");
            // Read the numerator integer
            int a = sc.nextInt();

            // Prompt the user for the denominator
            System.out.print("Enter denominator: ");
            // Read the denominator integer
            int b = sc.nextInt();

            // Divide numerator by denominator and display the result
            System.out.println("Result: " + (a / b));

        // Handle division by zero error
        } catch (ArithmeticException e) {
            // Inform the user that division by zero is not allowed
            System.out.println("Cannot divide by zero!");

        // Handle invalid non-integer input error
        } catch (InputMismatchException e) {
            // Inform the user to enter valid integers
            System.out.println("Enter valid integers!");

        // Always execute this cleanup/completion block
        } finally {
            // Print completion message regardless of success or exception
            System.out.println("Operation completed");
        }
    }
}
