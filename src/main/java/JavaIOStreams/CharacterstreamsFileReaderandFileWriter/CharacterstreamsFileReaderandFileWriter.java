package JavaIOStreams.CharacterstreamsFileReaderandFileWriter;

/*
Program to write and read UTF-8 text files using character streams (FileWriter, BufferedWriter, FileReader, and BufferedReader).

Hint =>
1. Define the target output file path.
2. Wrap FileWriter with BufferedWriter using UTF-8 encoding to write multiple lines of text.
3. Wrap FileReader with BufferedReader using UTF-8 encoding to read the file line by line.
4. Print each line to the console and handle any IOException during writing or reading.

* Author: Asher Mustafa
* Date: 24-10-2026
*/



// Import FileReader for reading character files
import java.io.FileReader;
// Import FileWriter for writing character files
import java.io.FileWriter;
// Import BufferedReader for efficient line-by-line text reading
import java.io.BufferedReader;
// Import BufferedWriter for efficient buffered text writing
import java.io.BufferedWriter;
// Import IOException for handling file I/O exceptions
import java.io.IOException;
// Import StandardCharsets to specify UTF-8 character encoding explicitly
import java.nio.charset.StandardCharsets;

// Define the class demonstrating character streams with FileReader and FileWriter
public class CharacterstreamsFileReaderandFileWriter {
    // Main entry point of the program
    public static void main(String[] args) {

        // Specify the file path for writing and reading text
        String fileName = "Outputfiles/CharacterstreamsFileReaderandFileWriter.txt";

        // Write text using a character writer
        // Open a UTF-8 BufferedWriter around FileWriter using try-with-resources
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(fileName, StandardCharsets.UTF_8))) {

            // Write the first line of text to the file
            writer.write("Java I/O Streams");
            // Insert a platform-appropriate line separator
            writer.newLine();
            // Write the second line of text to the file
            writer.write("Readers and Writers handle text.");

            // Notify the user that writing has finished
            System.out.println("Text written.");

        // Catch any error occurring during file writing
        } catch (IOException e) {
            // Print the write error message
            System.out.println("Write error: " + e.getMessage());
            // Exit main early if writing fails
            return;
        }

        // Read text using a character reader
        // Open a UTF-8 BufferedReader around FileReader using try-with-resources
        try (BufferedReader reader = new BufferedReader(
                new FileReader(fileName, StandardCharsets.UTF_8))) {

            // Variable to hold each line read from the file
            String line;

            // Read lines sequentially until readLine() returns null
            while ((line = reader.readLine()) != null) {
                // Display the current line on the console
                System.out.println(line);
            }

        // Catch any error occurring during file reading
        } catch (IOException e) {
            // Print the read error message
            System.out.println("Read error: " + e.getMessage());
        }
    }
}
