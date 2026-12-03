package JavaExceptions.Assignment2.RethrowingExceptions;

/*
Write a Java program to demonstrate catching an exception in one method and rethrowing it with additional context to the caller.

Hint =>
1. Create performDivision to throw ArithmeticException if the denominator is zero, otherwise return the quotient.
2. Create calculate to invoke performDivision, catch ArithmeticException, and rethrow a new ArithmeticException with contextual details.
3. Call calculate from main inside a try-catch block to handle and print the rethrown exception message.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Import java.io classes
import java.io.*;
// Main class demonstrating exception rethrowing across methods
public class RethrowingExceptions {
    // Divides numerator by denominator and throws ArithmeticException if denominator is zero
    static int performDivision(int numerator, int denominator) throws ArithmeticException {
        // Guard against division by zero
        if (denominator == 0) {
            // Explicitly throw ArithmeticException with a descriptive message
            throw new ArithmeticException("Denominator cannot be zero");
        }

        // Return the integer division result
        return numerator / denominator;
    }

    // Invokes performDivision and rethrows ArithmeticException with added context
    static int calculate(int numerator, int denominator) throws ArithmeticException {
        // Attempt the division operation
        try {
            // Delegate division to performDivision
            return performDivision(numerator, denominator);

        // Catch ArithmeticException from performDivision
        } catch (ArithmeticException e) {
            // Rethrow a new ArithmeticException wrapping the original message
            throw new ArithmeticException("Calculation failed: " + e.getMessage());
        }
    }

    // Entry point of the program
    public static void main(String[] args) {
        // Call calculate inside a try-catch block to handle rethrown exceptions
        try {
            // Invoke calculate with a zero denominator to trigger the exception
            int result = calculate(10, 0);
            // Print the result if calculation succeeds
            System.out.println("Result: " + result);

        // Catch the rethrown ArithmeticException in main
        } catch (ArithmeticException e) {
            // Display the final error message
            System.out.println("Error: " + e.getMessage());
        }
    }
}
