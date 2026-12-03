package JavaExceptions.Assignment3.RethrowingExceptionswithDifferentTypes;

/*
 * Problem Statement: Demonstrate catching one custom exception type during transaction processing and rethrowing it as a different custom exception type.
 * Hint => Catch InvalidTransactionException in handleTransaction and throw a new TransactionException with details from the caught exception.
 * Author: Asher Mustafa
 * Date: 21-10-2026
 */

// Custom checked exception representing a general transaction error
class TransactionException extends Exception {
    // Constructor accepting an error message
    public TransactionException(String message) {
        // Initialize parent Exception with the message
        super(message);
    }
}

// Custom checked exception representing an invalid transaction amount
class InvalidTransactionException extends Exception {
    // Constructor accepting an error message
    public InvalidTransactionException(String message) {
        // Initialize parent Exception with the message
        super(message);
    }
}

// Class responsible for validating and handling transactions
public class TransactionHandler {

    // Validate the transaction amount and throw specific exceptions for invalid values
    public void processTransaction(double amount)
            throws TransactionException, InvalidTransactionException {

        // Check if the transaction amount is negative
        if (amount < 0) {
            // Throw InvalidTransactionException for negative amounts
            throw new InvalidTransactionException(
                "Negative amount: " + amount
            );
        }

        // Check if the transaction amount is zero
        if (amount == 0) {
            // Throw TransactionException for zero amounts
            throw new TransactionException(
                "Zero amount is not allowed"
            );
        }
    }

    // Handle transaction processing and translate InvalidTransactionException into TransactionException
    public void handleTransaction(double amount)
            throws TransactionException {

        // Attempt to process the transaction
        try {
            // Invoke validation and processing logic
            processTransaction(amount);

        // Catch InvalidTransactionException and rethrow as TransactionException
        } catch (InvalidTransactionException e) {
            // Rethrow a new TransactionException containing the original error message
            throw new TransactionException(
                "Failed processing transaction: " + e.getMessage()
            );

        // Catch and log TransactionException directly
        } catch (TransactionException e) {
            // Print the transaction error message to standard error
            System.err.println("Transaction error: " + e.getMessage());
        }
    }

    // Main entry point of the program
    public static void main(String[] args) {
        // Create an instance of TransactionHandler
        TransactionHandler handler = new TransactionHandler();

        // Attempt to handle a transaction with a negative amount
        try {
            // Trigger InvalidTransactionException which gets rethrown as TransactionException
            handler.handleTransaction(-100);
        // Catch the rethrown TransactionException
        } catch (TransactionException e) {
            // Print the caught exception message to standard error
            System.err.println(e.getMessage());
        }
    }
}