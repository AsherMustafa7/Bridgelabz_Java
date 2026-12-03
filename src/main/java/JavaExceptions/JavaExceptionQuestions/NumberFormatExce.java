package JavaExceptions.JavaExceptionQuestions;

/*
 * Problem Statement: Handle both NumberFormatException and ArithmeticException when parsing a string input and dividing by it.
 * Hint => Use Integer.parseInt inside a try block with separate catch blocks for NumberFormatException and ArithmeticException.
 * Author: Asher Mustafa
 * Date: 21-10-2026
 */

// Class demonstrating multiple catch blocks for parsing and arithmetic errors
public class NumberFormatExce {
    // Main entry point of the program
    public static void main(String[] args) {
        // Define a non-numeric string to test NumberFormatException
        String input = "Asher";

        // Try parsing the string and dividing 100 by the parsed integer
        try {
            // Parse the input string into an integer
            int divisor = Integer.parseInt(input);
            // Divide 100 by the parsed divisor
            int result = 100 / divisor;

            // Print the division result
            System.out.println(result);
        // Catch invalid integer format errors
        } catch (NumberFormatException e) {
            // Prompt the user to provide a valid integer
            System.out.println("Please enter a valid integer.");
        // Catch division-by-zero errors
        } catch (ArithmeticException e) {
            // Inform the user that division by zero is not permitted
            System.out.println("Cannot divide by zero.");
        }

        // Print final message showing normal program continuation
        System.out.println("End of program.");
    }
}