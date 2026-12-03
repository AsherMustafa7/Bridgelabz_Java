package JavaExceptions.Assignment3.CustomExceptionPropagation;

/*
 * Problem Statement: Demonstrate custom checked exception propagation across methods in a calculation service.
 * Hint => Create a custom checked exception, declare throws on the calculation method, and catch it in the caller method.
 * Author: Asher Mustafa
 * Date: 21-10-2026
 */

// Define a custom checked exception for calculation errors
class CalculationException extends Exception {
    // Constructor accepting an error message
    public CalculationException(String message) {
        // Pass the error message to the parent Exception constructor
        super(message);

    }
}

// Service class demonstrating custom exception propagation
public class CalculationService {
    // Validate input and perform a calculation, propagating CalculationException to the caller
    public void performCalculation(int value) throws CalculationException {
        // Check if the input value is negative
        if (value < 0) {
            // Throw custom exception for negative input
            throw new CalculationException("Value must be non-negative");
        }
        // Simulate calculation
        // Check if the input value is zero
        if (value == 0) {
            // Throw custom exception when the value is zero
            throw new CalculationException("Calculation resulted in zero");
        }
        // Print the doubled calculation result
        System.out.println("Calculation result: " + (value * 2));
    }

    // Invoke performCalculation and handle any propagated CalculationException
    public void process() {
        // Wrap the method call in a try block to catch checked exceptions
        try {
            // Call performCalculation with a negative argument to trigger the exception
            performCalculation(-5);
        // Catch the propagated CalculationException
        } catch (CalculationException e) {
            // Print the caught exception message to standard error
            System.err.println("Exception caught in process: " +

                    e.getMessage());
        }
    }

    // Main entry point of the program
    public static void main(String[] args) {
        // Create an instance of CalculationService
        CalculationService service = new CalculationService();
        // Start processing to demonstrate exception propagation
        service.process();
    }
}