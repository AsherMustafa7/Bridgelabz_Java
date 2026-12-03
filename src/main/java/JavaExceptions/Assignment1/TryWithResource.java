package JavaExceptions.Assignment1;

/*
Write a Java program to demonstrate reading the first line of a file using a try-with-resources block.

Hint =>
1. Open "info.txt" with BufferedReader and FileReader inside a try-with-resources statement.
2. Read the first line and print it if it is not null.
3. Catch IOException and print an error message if reading fails.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Import BufferedReader to read text from a character stream
import java.io.BufferedReader;
// Import FileReader to open a character file
import java.io.FileReader;
// Import IOException to handle file reading errors
import java.io.IOException;

// Main class demonstrating try-with-resources for file reading
public class TryWithResource {
    // Entry point of the program
    public static void main(String[] args) {
        // Open info.txt in try-with-resources so BufferedReader closes automatically
        try (BufferedReader br =
                 new BufferedReader(new FileReader("info.txt"))) {

            // Read the first line from the file
            String line = br.readLine();
            // Check that a line was actually read before printing
            if (line != null) {
                // Print the line to the console
                System.out.println(line);
            }

        // Handle IOException if the file does not exist or cannot be read
        } catch (IOException e) {
            // Display a file reading error message
            System.out.println("Error reading file");
        }
    }
}
