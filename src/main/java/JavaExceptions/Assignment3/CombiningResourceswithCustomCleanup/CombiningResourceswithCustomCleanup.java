package JavaExceptions.Assignment3.CombiningResourceswithCustomCleanup;

/*
Write a Java program to combine multiple custom Closeable resources in a try-with-resources block to ensure automatic cleanup when an exception occurs.

Hint =>
1. Create DatabaseConnection and Transaction classes implementing Closeable with open/start and custom close methods.
2. Declare both resources inside a single try-with-resources block in manageDatabase and simulate an IOException during execution.
3. Catch the IOException and observe that both resources are closed automatically in reverse order of declaration.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Import Closeable interface for custom auto-closeable resources
import java.io.Closeable;
// Import IOException for I/O and resource cleanup exceptions
import java.io.IOException;
// Custom Closeable resource representing a database connection
class DatabaseConnection implements Closeable {
// Opens the simulated database connection
public void open() {
// Print confirmation that the database connection is open
System.out.println("Database connection opened.");
}
// Closes the database connection automatically on try-with-resources exit
public void close() throws IOException {
// Print confirmation that the database connection is closed
System.out.println("Database connection closed.");
}
}
// Custom Closeable resource representing a database transaction
class Transaction implements Closeable {
// Starts the simulated transaction
public void start() {
// Print confirmation that the transaction has started
System.out.println("Transaction started.");
}
// Ends the transaction automatically on try-with-resources exit
public void close() throws IOException {
// Print confirmation that the transaction has ended
System.out.println("Transaction ended.");
}
}
// Main class demonstrating multiple custom Closeable resources in try-with-resources
public class CombiningResourceswithCustomCleanup {
// Manages database connection and transaction lifecycle with automatic cleanup
public void manageDatabase() {
// Declare both custom Closeable resources in try-with-resources
try (DatabaseConnection connection = new DatabaseConnection();
Transaction transaction = new Transaction()) {

// Open the database connection
connection.open();
// Start the transaction
transaction.start();
// Simulate an operation that might fail
// Throw IOException to test automatic cleanup of both resources
throw new IOException("Simulated operation error");
// Catch IOException thrown during the simulated database operation
} catch (IOException e) {
// Print the error details to standard error
System.err.println("Exception during database operation: "

+ e.getMessage());

}
}
// Entry point of the program
public static void main(String[] args) {
// Create an instance of the database manager class
CombiningResourceswithCustomCleanup manager = new CombiningResourceswithCustomCleanup();
// Execute the database management workflow
manager.manageDatabase();
}
}
