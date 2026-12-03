package JavaExceptions.Assignment1.CustomExceptionAge;

/*
Write a Java program to validate a user's age using a custom checked exception InvalidAgeException.

Hint =>
1. Define a custom checked exception class InvalidAgeException extending Exception.
2. Create a validateAge method that throws InvalidAgeException if age is less than 18.
3. Read the user's age with Scanner, call validateAge inside a try-catch block, and handle both InvalidAgeException and InputMismatchException.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Import Scanner to read user input from the console
import java.util.Scanner;

// Custom checked exception thrown when an age is below 18
class InvalidAgeException extends Exception {
    // Constructor passing the custom error message to Exception
    public InvalidAgeException(String message) {
        // Call the superclass constructor with the error message
        super(message);
    }
}

// Main class to validate age input using a custom exception
public class CustomExceptionAge {
    // Method to validate whether the given age is 18 or older
    static void validateAge(int age) throws InvalidAgeException {
        // Check if age is under the minimum allowed limit
        if (age < 18) {
            // Throw InvalidAgeException with an explanatory message
            throw new InvalidAgeException("Age must be 18 or above");
        }
    }

    // Entry point of the program
    public static void main(String[] args) {
        // Create Scanner inside try-with-resources for automatic closure
        try (Scanner sc = new Scanner(System.in)) {
            // Prompt the user to enter their age
            System.out.print("Enter age: ");
            // Read the integer age from standard input
            int age = sc.nextInt();

            // Validate the entered age and handle InvalidAgeException
            try {
                // Call validateAge to check age eligibility
                validateAge(age);
                // Print confirmation if age validation succeeds
                System.out.println("Access granted!");
            // Catch custom exception when age is under 18
            } catch (InvalidAgeException e) {
                // Print the exception message
                System.out.println(e.getMessage());
            }
        // Catch InputMismatchException if non-integer input is entered
        } catch (java.util.InputMismatchException e) {
            // Inform the user to provide a valid integer
            System.out.println("Please enter a valid integer age.");
        }
    }
}
