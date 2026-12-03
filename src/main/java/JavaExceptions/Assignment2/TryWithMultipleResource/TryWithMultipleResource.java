package JavaExceptions.Assignment2.TryWithMultipleResource;

/*
Write a Java program to combine the contents of two text files into a single output file using try-with-resources with multiple resources.

Hint =>
1. Open two BufferedReader instances for "file1.txt" and "file2.txt" and a BufferedWriter for "combined.txt" inside a single try-with-resources header.
2. Read all lines from the first file and write them to the output file, then do the same for the second file.
3. Catch IOException to handle any file reading or writing errors while relying on try-with-resources to close all streams automatically.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Import BufferedReader for reading lines from input files
import java.io.BufferedReader;
// Import BufferedWriter for writing lines to the output file
import java.io.BufferedWriter;
// Import FileReader for opening character input files
import java.io.FileReader;
// Import FileWriter for opening a character output file
import java.io.FileWriter;
// Import IOException for handling file I/O exceptions
import java.io.IOException;

// Main class demonstrating try-with-resources with multiple I/O resources
public class TryWithMultipleResource {
    // Entry point of the program
    public static void main(String[] args) {
        // Declare multiple file readers and a writer in try-with-resources for automatic closure
        try (
            // Open reader for the first input file
            BufferedReader reader1 =
                new BufferedReader(new FileReader("file1.txt"));

            // Open reader for the second input file
            BufferedReader reader2 =
                new BufferedReader(new FileReader("file2.txt"));

            // Open writer for the combined output file
            BufferedWriter writer =
                new BufferedWriter(new FileWriter("combined.txt"))
        ) {
            // Variable to store each line read from the input files
            String line;

            // Read and copy all lines from file1.txt into combined.txt
            while ((line = reader1.readLine()) != null) {
                // Write the current line to the output file
                writer.write(line);
                // Write a line separator after the line
                writer.newLine();
            }

            // Read and copy all lines from file2.txt into combined.txt
            while ((line = reader2.readLine()) != null) {
                // Write the current line to the output file
                writer.write(line);
                // Write a line separator after the line
                writer.newLine();
            }

            // Confirm that both files were combined successfully
            System.out.println("Files combined successfully.");

        // Handle any IOException encountered during file operations
        } catch (IOException e) {
            // Print the error details to the console
            System.out.println("Error processing files: " + e.getMessage());
        }
    }
}
