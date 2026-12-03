package JavaConstructor.Extras;

/*
 * Question:
 * Bank Account Management: Create BankAccount with accountNumber public, accountHolder protected, and balance private. Access and modify balance using public methods. Create SavingsAccount to demonstrate public and protected access.
 *
 * Hint:
 * Use getter/setter for private balance. Create SavingsAccount as a subclass and access accountNumber and accountHolder.
 *
 * Author: Asher Mustafa
 * Date: 30 - 09 - 2026
 */

// Define the BankAccount class demonstrating access modifiers
public class BankAccount {
    // Declare a public field to store the account number
    public int accountNumber;
    // Declare a protected field to store the account holder's name
    protected String accountHolder;
    // Declare a private field to store the account balance
    private double balance;

    // Parameterized constructor to initialize account details
    public BankAccount(int accountNumber, String accountHolder, double balance) {
        // Assign the account number to the instance variable
        this.accountNumber = accountNumber;
        // Assign the account holder name to the instance variable
        this.accountHolder = accountHolder;
        // Assign the initial balance to the instance variable
        this.balance = balance;
    }

    // Getter method to retrieve the private balance
    public double getBalance() { return balance; }
    // Setter method to update the private balance
    public void setBalance(double balance) { this.balance = balance; }

    // Method to display all account details
    public void displayDetails() {
        // Print the account number
        System.out.println("Account Number: " + accountNumber);
        // Print the account holder's name
        System.out.println("Account Holder: " + accountHolder);
        // Print the current balance
        System.out.println("Balance: " + balance);
    }

    // Main method to test BankAccount and SavingsAccount access modifiers
    public static void main(String[] args) {
        // Create a SavingsAccount object with initial details
        SavingsAccount account = new SavingsAccount(1001, "Asher", 50000.0);
        // Display the initial account details
        account.displayDetails();
        // Update the private balance using the public setter method
        account.setBalance(65000.0);
        // Display the updated account details
        account.displayDetails();
        // Display the public and protected members inherited by SavingsAccount
        account.displayInheritedMembers();
    }
}

// Define SavingsAccount as a subclass of BankAccount
class SavingsAccount extends BankAccount {
    // Constructor passing parameters to the parent BankAccount constructor
    public SavingsAccount(int accountNumber, String accountHolder, double balance) {
        // Call the superclass constructor to initialize inherited fields
        super(accountNumber, accountHolder, balance);
    }

    // Method to demonstrate access to public and protected superclass members
    public void displayInheritedMembers() {
        // Access and print the public accountNumber field from BankAccount
        System.out.println("Public Account Number: " + accountNumber);
        // Access and print the protected accountHolder field from BankAccount
        System.out.println("Protected Account Holder: " + accountHolder);
    }
}
