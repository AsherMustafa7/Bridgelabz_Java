package JavaExceptions.Assignment2.ThrowingHandlingCheckedAndUnchecked;

/*
Write a Java program to demonstrate throwing and handling both checked (IOException) and unchecked (IllegalArgumentException) exceptions from the same method.

Hint =>
1. Create a processData method declaring throws IOException.
2. Throw IllegalArgumentException for negative values, IOException for zero, and process positive values normally.
3. Iterate over an array of test values in main, calling processData inside a try block with separate catch blocks for IOException and IllegalArgumentException.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Import IOException for checked exception handling
import java.io.IOException;

// Main class demonstrating checked and unchecked exception handling
public class ThrowingHandlingCheckedAndUnchecked {
    // Processes an integer value and throws checked or unchecked exceptions for invalid inputs
    static void processData(int value) throws IOException {
        // Check for negative values and throw an unchecked exception
        if (value < 0) {
            // Throw IllegalArgumentException when value is negative
            throw new IllegalArgumentException(
                "Value cannot be negative"
            );
        }

        // Check for zero and throw a checked exception
        if (value == 0) {
            // Throw IOException when value is zero
            throw new IOException(
                "Cannot process zero value"
            );
        }

        // Print confirmation when a valid positive value is processed
        System.out.println("Data processed: " + value);
    }

    // Entry point of the program
    public static void main(String[] args) {
        // Define test input values covering negative, zero, and positive cases
        int[] values = {-5, 0, 10};

        // Iterate through each test value
        for (int value : values) {
            // Call processData and handle both checked and unchecked exceptions
            try {
                // Attempt to process the current value
                processData(value);

            // Catch the checked IOException
            } catch (IOException e) {
                // Print checked exception details
                System.out.println("Checked exception: " + e.getMessage());

            // Catch the unchecked IllegalArgumentException
            } catch (IllegalArgumentException e) {
                // Print unchecked exception details
                System.out.println("Unchecked exception: " + e.getMessage());
            }
        }
    }
}
