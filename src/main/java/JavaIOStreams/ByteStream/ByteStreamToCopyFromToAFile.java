package JavaIOStreams.ByteStream;
/*
Copy a binary PDF file from a source path to a destination path using FileInputStream, FileOutputStream, and a 4KB byte buffer.

Hint =>
1. Specify the source PDF file path and destination copy path.
2. Open both FileInputStream and FileOutputStream in a try-with-resources statement.
3. Allocate a 4096-byte buffer and repeatedly read chunks from the source stream.
4. Write the exact number of bytes read to the destination stream until EOF (-1) is reached.

* Author: Asher Mustafa
* Date: 24-10-2026
*/


// Import byte stream classes and IOException
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

// Class demonstrating binary file copying using a byte buffer
public class ByteStreamToCopyFromToAFile {
    public static void main(String[] args) {

        // Define source and destination PDF file paths
        String source = "Inputfiles/ByteStreamToCopyFromToAFile.pdf";
        String destination = "Outputfiles/ByteStreamToCopyFromToAFile_copy.pdf";

        // Open input and output byte streams with automatic resource management
        try (FileInputStream input =new FileInputStream(source);FileOutputStream output =new FileOutputStream(destination)
        ) {
            // Create a 4KB buffer for chunked reading and writing
            byte[] buffer = new byte[4096];
            // Stores number of bytes read in each iteration
            int bytesRead;

            // Read chunks into buffer and write exact bytes read to destination
            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
            }

            // Confirm successful copy
            System.out.println("File copied successfully.");

        } catch (IOException e) {
            // Handle and display any file copy failure
            System.out.println("File copy failed: "
                    + e.getMessage());
        }
    }
}
