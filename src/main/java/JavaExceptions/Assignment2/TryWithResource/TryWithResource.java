package JavaExceptions.Assignment2.TryWithResource;

/*
Write a Java program to read multiple files sequentially using try-with-resources so that an error in one file does not stop processing the remaining files.

Hint =>
1. Create a FileProcessor class with a processFiles method taking a List of file paths.
2. Loop over each file path and use try-with-resources with BufferedReader to read and print every line.
3. Catch IOException inside the loop so missing or unreadable files are reported while remaining files continue to be processed.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Import BufferedReader for reading lines from each file
import java.io.BufferedReader;
// Import FileReader for reading character files
import java.io.FileReader;
// Import IOException for handling file access errors
import java.io.IOException;
// Import List interface for storing file paths
import java.util.List;
// Import Arrays utility to build a list of file paths
import java.util.Arrays;

// Helper class responsible for reading a list of files
class FileProcessor {
    // Iterates through file paths and prints the contents of each readable file
    public void processFiles(List<String> filePaths) {
        // Loop through each file path in the list
        for (String path : filePaths) {
            // Print the path of the file currently being read
            System.out.println("Reading: " + path);

            // Open the file with try-with-resources so the reader closes automatically
            try (BufferedReader reader =
                     new BufferedReader(new FileReader(path))) {

                // Variable to store each line read from the file
                String line;
                // Read and print each line until the end of the file
                while ((line = reader.readLine()) != null) {
                    // Display the current line
                    System.out.println(line);
                }

            // Catch IOException for the current file without aborting the loop
            } catch (IOException e) {
                // Report that this specific file could not be read
                System.out.println("Could not read file: " + path);
            }
        }
    }
}

// Main class to test processing multiple files with try-with-resources
public class TryWithResource {
    // Entry point of the program
    public static void main(String[] args) {
        // Instantiate FileProcessor
        FileProcessor processor = new FileProcessor();

        // Create a list of file names to process
        List<String> files = Arrays.asList(
            "data1.txt",
            "data2.txt",
            "data3.txt"
        );

        // Process all files in the list
        processor.processFiles(files);
    }
}
