package JavaIOStreams.ByteStream;
/*
Demonstrate writing UTF-8 encoded text to a file using FileOutputStream and reading it back byte-by-byte using FileInputStream.

Hint =>
1. Define the output file path.
2. Convert a message string into a UTF-8 byte array and write it to the file using FileOutputStream.
3. Open the same file with FileInputStream and read bytes in a loop until -1 is returned.
4. Cast each byte to char and print it to the console while handling IOExceptions.

* Author: Asher Mustafa
* Date: 22-10-2026
*/



// Import byte stream classes and IOException
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

// Class demonstrating byte stream file writing and reading
public class ByteStreamExmaple2 {
    public static void main(String[] args) {

        // Target file path for writing and reading
        String fileName = "Outputfiles/ByteStreamExmaple2output.txt";

        // Step 1: Write data into the file
        try (FileOutputStream output =
                     new FileOutputStream(fileName)) {

            // Message string to write
            String message = "Hi there this is Asher.";

            // Encode the message string into UTF-8 bytes
            byte[] data = message.getBytes(
                    java.nio.charset.StandardCharsets.UTF_8
            );

            // Write the byte array to the output file
            output.write(data);

            // Confirm write succeeded
            System.out.println("Data written successfully.");

        } catch (IOException e) {
            // Report write error and exit early
            System.out.println("Writing error: " + e.getMessage());
            return;
        }

        // Step 2: Read data from the file
        try (FileInputStream input =
                     new FileInputStream(fileName)) {

            // Variable to hold each byte read
            int data;

            // Read one byte at a time until end of stream (-1)
            while ((data = input.read()) != -1) {
                // Cast byte value to char and print without newline
                System.out.print((char) data);
            }

            // Print trailing newline after file content
            System.out.println();

        } catch (IOException e) {
            // Report any read error
            System.out.println("Reading error: " + e.getMessage());
        }
    }
}
