package JavaExceptions.Assignment2.RethrowingWithCustomExceptions;

/*
Write a Java program to demonstrate catching an exception and rethrowing it wrapped inside a custom checked exception while preserving the original cause.

Hint =>
1. Define a custom checked exception TransactionException with a constructor accepting a message and Throwable cause.
2. Create a TransactionService class whose processTransaction method throws IllegalArgumentException for non-positive amounts, catches it, and rethrows it wrapped in TransactionException.
3. In main, invoke processTransaction inside a try-catch block and print both the custom exception message and its original cause.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Custom checked exception that supports exception chaining via a cause
class TransactionException extends Exception {
    // Constructor accepting an error message and the underlying cause
    public TransactionException(String message, Throwable cause) {
        // Pass message and cause to the Exception superclass
        super(message, cause);
    }
}

// Service class responsible for processing transactions
class TransactionService {
    // Validates and processes a transaction, throwing TransactionException on failure
    public void processTransaction(String transactionId, double amount)
            throws TransactionException {

        // Attempt to validate and execute the transaction
        try {
            // Check if the transaction amount is invalid (zero or negative)
            if (amount <= 0) {
                // Throw IllegalArgumentException for invalid amount
                throw new IllegalArgumentException(
                    "Amount must be greater than zero"
                );
            }

            // Print confirmation if the transaction is valid
            System.out.println("Transaction processed: " + transactionId);

        // Catch IllegalArgumentException and wrap it in a custom TransactionException
        } catch (IllegalArgumentException e) {
            // Rethrow TransactionException with context and the original exception as cause
            throw new TransactionException(
                "Transaction " + transactionId + " failed: "
                    + e.getMessage(),
                e
            );
        }
    }
}

// Main class demonstrating exception chaining with custom exceptions
public class RethrowingWithCustomExceptions {
    // Entry point of the program
    public static void main(String[] args) {
        // Instantiate TransactionService
        TransactionService service = new TransactionService();

        // Attempt a transaction with an invalid negative amount
        try {
            // Call processTransaction which triggers and wraps IllegalArgumentException
            service.processTransaction("TXN101", -500);

        // Catch the wrapped custom TransactionException
        } catch (TransactionException e) {
            // Print the custom exception message
            System.out.println(e.getMessage());
            // Print the message of the original underlying cause
            System.out.println("Original cause: " + e.getCause().getMessage());
        }
    }
}
