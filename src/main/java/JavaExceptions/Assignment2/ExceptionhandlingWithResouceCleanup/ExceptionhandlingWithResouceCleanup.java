package JavaExceptions.Assignment2.ExceptionhandlingWithResouceCleanup;

/*
Write a Java program to demonstrate exception handling with guaranteed resource cleanup using a finally block.

Hint =>
1. Create a MyConnection class with connect(), process() (which throws a RuntimeException), and close() methods.
2. Open the connection and process data inside a try block, and catch RuntimeException to report the failure.
3. Call connection.close() inside the finally block so the resource is always cleaned up.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Simulates a connection resource requiring explicit cleanup
class MyConnection {
    // Opens the connection
    public void connect() {
        // Print message indicating the connection is opened
        System.out.println("Connection opened");
    }

    // Simulates data processing that throws a runtime error
    public void process() {
        // Print message indicating processing has started
        System.out.println("Processing data");
        // Throw a RuntimeException to simulate a processing failure
        throw new RuntimeException("Processing failed");
    }

    // Closes and cleans up the connection resource
    public void close() {
        // Print message indicating the connection is closed
        System.out.println("Connection closed");
    }
}

// Main class demonstrating try-catch-finally resource cleanup
public class ExceptionhandlingWithResouceCleanup {
    // Entry point of the program
    public static void main(String[] args) {
        // Instantiate the custom connection resource
        MyConnection connection = new MyConnection();

        // Attempt to open the connection and process data
        try {
            // Establish the connection
            connection.connect();
            // Process data, which triggers a RuntimeException
            connection.process();

        // Catch any RuntimeException thrown during processing
        } catch (RuntimeException e) {
            // Print the error message from the caught exception
            System.out.println("Error: " + e.getMessage());

        // Ensure the connection is always closed regardless of failure
        } finally {
            // Close the connection resource
            connection.close();
        }
    }
}
