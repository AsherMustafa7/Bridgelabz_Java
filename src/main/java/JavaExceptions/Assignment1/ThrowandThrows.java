package JavaExceptions.Assignment1;

/*
Write a Java program to demonstrate the use of throw and throws keywords while calculating simple interest.

Hint =>
1. Create a calculateInterest method declaring throws IllegalArgumentException.
2. Validate that amount, rate, and years are non-negative; throw IllegalArgumentException if any is negative.
3. Call calculateInterest from main inside a try-catch block to display the interest or handle invalid input.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Main class demonstrating throw and throws keywords
public class ThrowandThrows {
    // Method that calculates simple interest and declares IllegalArgumentException
    static double calculateInterest(double amount, double rate, int years)
            throws IllegalArgumentException {

        // Validate that amount, rate, and years are not negative
        if (amount < 0 || rate < 0 || years < 0) {
            // Explicitly throw IllegalArgumentException for invalid inputs
            throw new IllegalArgumentException(
                "Amount and rate must be positive"
            );
        }

        // Compute and return the simple interest
        return amount * rate * years / 100.0;
    }

    // Entry point of the program
    public static void main(String[] args) {
        // Attempt to calculate interest and handle invalid argument exceptions
        try {
            // Call calculateInterest with valid sample values
            double interest = calculateInterest(10000, 5, 2);
            // Print the calculated interest
            System.out.println("Interest: " + interest);

        // Catch IllegalArgumentException thrown by calculateInterest
        } catch (IllegalArgumentException e) {
            // Print the invalid input error message
            System.out.println("Invalid input: " + e.getMessage());
        }
    }
}
