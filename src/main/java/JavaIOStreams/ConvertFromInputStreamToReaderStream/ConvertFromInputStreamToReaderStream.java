package JavaIOStreams.ConvertFromInputStreamToReaderStream;

/*
Program to bridge byte streams and character streams using OutputStreamWriter and InputStreamReader with UTF-8 encoding for multilingual Unicode text.

Hint =>
1. Define the path of the Unicode output file.
2. Chain FileOutputStream -> OutputStreamWriter (UTF-8) -> BufferedWriter to encode and write multilingual text.
3. Chain FileInputStream -> InputStreamReader (UTF-8) -> BufferedReader to decode bytes back into characters.
4. Read and print each line to verify UTF-8 preservation, handling any IOException.

* Author: Asher Mustafa
* Date: 24-10-2026
*/



// Import BufferedReader for reading decoded text lines efficiently
import java.io.BufferedReader;
// Import BufferedWriter for buffering character writes
import java.io.BufferedWriter;
// Import FileInputStream for reading raw bytes from the file
import java.io.FileInputStream;
// Import FileOutputStream for writing raw bytes to the file
import java.io.FileOutputStream;
// Import InputStreamReader to convert a byte InputStream into a character Reader
import java.io.InputStreamReader;
// Import OutputStreamWriter to convert a character Writer into a byte OutputStream
import java.io.OutputStreamWriter;
// Import IOException for handling I/O failures
import java.io.IOException;
// Import StandardCharsets to specify UTF-8 encoding
import java.nio.charset.StandardCharsets;

// Define class demonstrating conversion between byte streams and character streams
public class ConvertFromInputStreamToReaderStream {
    // Main entry point of the program
    public static void main(String[] args) {

        // Specify the file path to store UTF-8 encoded Unicode text
        String fileName = "Outputfiles/unicode.txt";

        // Characters -> bytes -> file
        // Wrap FileOutputStream with OutputStreamWriter (UTF-8) and BufferedWriter
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(
                        new FileOutputStream(fileName),
                        StandardCharsets.UTF_8
                ))) {

            // Write multilingual greeting containing Latin, Devanagari, and Japanese characters
            writer.write("Hello, नमस्ते, こんにちは");
            // Write a line break
            writer.newLine();
            // Write an explanatory second line
            writer.write("UTF-8 preserves text through encoding.");

        // Handle any I/O errors during writing
        } catch (IOException e) {
            // Print the write failure message
            System.out.println("Write error: " + e.getMessage());
            // Stop execution if the write failed
            return;
        }

        // File -> bytes -> characters
        // Wrap FileInputStream with InputStreamReader (UTF-8) and BufferedReader
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream(fileName),
                        StandardCharsets.UTF_8
                ))) {

            // Variable to store each decoded line of text
            String line;

            // Read all lines until end-of-file (null)
            while ((line = reader.readLine()) != null) {
                // Print the decoded line to the console
                System.out.println(line);
            }

        // Handle any I/O errors during reading
        } catch (IOException e) {
            // Print the read failure message
            System.out.println("Read error: " + e.getMessage());
        }
    }
}
