package JavaExceptions.JavaExceptionQuestions;

/*
 * Problem Statement: Demonstrate handling a checked IOException when attempting to open and close a file using FileReader.
 * Hint => Open "data.txt" with FileReader inside a try block and catch IOException to display an error message.
 * Author: Asher Mustafa
 * Date: 21-10-2026
 */

// Import FileReader for reading character files
import java.io.FileReader;
// Import IOException for handling file access errors
import java.io.IOException;

// Class demonstrating checked IOException handling with FileReader
public class FileReaderExc {
    // Main entry point of the program
    public static void main(String[] args) {
        // Try opening and closing the file
        try {
            // Attempt to open "data.txt" for reading
            FileReader reader = new FileReader("data.txt");
            // Close the FileReader stream after opening
            reader.close();
        // Catch IOException if the file cannot be found or accessed
        } catch (IOException e) {
            // Print a user-friendly message on I/O failure
            System.out.println("Unable to access the file.");
        }
    }
}