package JavaExceptions.Assignment3.ExceptionHandlinginNestedTryBlocks;

/*
 * Problem Statement: Demonstrate exception handling using nested try-catch blocks while reading a file and parsing its lines.
 * Hint => Use an inner try-with-resources block to handle parsing exceptions and an outer try-catch block to handle IOException.
 * Author: Asher Mustafa
 * Date: 21-10-2026
 */

// Import BufferedReader for reading text lines from a character stream
import java.io.BufferedReader;
// Import FileReader for reading character files
import java.io.FileReader;
// Import IOException for handling file I/O errors
import java.io.IOException;

// Class demonstrating nested try-catch exception handling
public class NestedTryExample {
    // Method to read a file line by line with nested exception handling
    public void readFile(String filePath) {
        // Outer try block to catch file I/O exceptions
        try {

            // Inner try-with-resources block to automatically close the BufferedReader
            try (BufferedReader reader = new BufferedReader(new

            FileReader(filePath))) {
                // Variable to store each line read from the file
                String line;
                // Read lines until end of file is reached
                while ((line = reader.readLine()) != null) {
                    // Simulate potential parsing error
                    // Check if the current line contains the word "error"
                    if (line.contains("error")) {
                        // Throw a NumberFormatException to simulate a parsing failure
                        throw new NumberFormatException("Parsing error in line");

                    }
                    // Print the valid line to standard output
                    System.out.println(line);
                }
            // Inner catch block handling parsing exceptions
            } catch (NumberFormatException e) {
                // Display the inner exception message on standard error
                System.err.println("Inner exception: " +

                        e.getMessage());
            }
        // Outer catch block handling file I/O exceptions
        } catch (IOException e) {
            // Display the outer exception message on standard error
            System.err.println("Outer exception: " + e.getMessage());
        }
    }

    // Main entry point of the program
    public static void main(String[] args) {
        // Create an instance of NestedTryExample
        NestedTryExample example = new NestedTryExample();
        // Attempt to read the specified file
        example.readFile("example.txt");
    }
}