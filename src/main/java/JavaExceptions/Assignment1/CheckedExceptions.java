package JavaExceptions.Assignment1;

/*
Write a Java program to demonstrate handling a checked exception (IOException) while reading lines from a text file.

Hint =>
1. Use a try-with-resources block with BufferedReader and FileReader to open "data.txt".
2. Read the file line by line in a while loop and print each line.
3. Catch IOException and print a "File not found" message if reading fails.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Import BufferedReader for reading text efficiently line by line
import java.io.BufferedReader;
// Import FileReader for reading character files
import java.io.FileReader;
// Import IOException for handling file I/O errors
import java.io.IOException;

// Main class demonstrating checked exception handling
public class CheckedExceptions {
    // Entry point of the program
    public static void main(String[] args) {
        // Open data.txt using try-with-resources so the reader closes automatically
        try (BufferedReader reader =
                 new BufferedReader(new FileReader("data.txt"))) {

            // Declare a variable to hold each line read from the file
            String line;
            // Read each line until the end of the file is reached
            while ((line = reader.readLine()) != null) {
                // Print the current line to the console
                System.out.println(line);
            }

        // Handle checked IOException if the file cannot be opened or read
        } catch (IOException e) {
            // Display an error message when the file is not found
            System.out.println("File not found");
        }
    }
}
