package JavaExceptions.Assignment1.BankingSystem;

/*
Write a Java program to simulate a banking system that handles invalid withdrawal amounts and insufficient balance using custom and built-in exceptions.

Hint =>
1. Create a custom checked exception InsufficientBalanceException extending Exception.
2. Create a BankAccount class with a balance field and a withdraw method that throws IllegalArgumentException for negative amounts and InsufficientBalanceException when withdrawal exceeds balance.
3. In main, instantiate a BankAccount, invoke withdraw inside a try block, and handle both exception types in separate catch blocks.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Main class and entry point to test banking withdrawal exception handling
public class Bankingsystem {    public static void main(String[] args) {
        // Create a bank account with an initial balance of 5000
        BankAccount account = new BankAccount(5000);

        // Attempt a withdrawal and handle potential exceptions
        try {
            // Withdraw 2000 from the account
            account.withdraw(2000);

        // Catch insufficient balance exception if funds are too low
        } catch (InsufficientBalanceException e) {
            // Print the custom insufficient balance error message
            System.out.println(e.getMessage());
        
        // Catch illegal argument exception if withdrawal amount is negative
        } catch (IllegalArgumentException e) {
            // Print the invalid amount error message
            System.out.println(e.getMessage());
        }
    }
}
// Custom checked exception for insufficient account balance
class InsufficientBalanceException extends Exception {
    // Constructor accepting an error message
    public InsufficientBalanceException(String message) {
        // Pass the message to the parent Exception class
        super(message);
    }
}

// Represents a bank account supporting withdrawals
class BankAccount {
    // Stores the current account balance
    private double balance;

    // Constructor to initialize the account balance
    public BankAccount(double balance) {
        // Assign the initial balance
        this.balance = balance;
    }

    // Method to withdraw money that may throw InsufficientBalanceException
    public void withdraw(double amount)
            throws InsufficientBalanceException {

        // Check if the withdrawal amount is negative
        if (amount < 0) {
            // Throw an unchecked exception for negative amounts
            throw new IllegalArgumentException("Invalid amount!");
        }

        // Check if the withdrawal amount exceeds the available balance
        if (amount > balance) {
            // Throw the custom checked exception for insufficient funds
            throw new InsufficientBalanceException("Insufficient balance!");
        }

        // Deduct the withdrawn amount from the balance
        balance -= amount;
        // Print the confirmation message with the updated balance
        System.out.println(
            "Withdrawal successful, new balance: " + balance
        );
    }
}
