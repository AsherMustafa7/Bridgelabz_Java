package JavaIOStreams.ByteStream;

/*
Program to read up to 100 bytes from a file and display them in formatted rows, then copy the entire file to an output file using byte streams.

Hint =>
1. Define the input and output file paths.
2. Open a FileInputStream to read and print the first 100 bytes with a newline after every 9 bytes.
3. Open FileInputStream and FileOutputStream in a second try-with-resources block to copy all bytes to the output file.
4. Catch and print any IOException that occurs during reading or writing.

* Author: Asher Mustafa
* Date: 24-10-2026
*/

// Import FileInputStream for reading bytes from a file
import java.io.FileInputStream;
// Import IOException for handling file I/O errors
import java.io.IOException;
// Import FileOutputStream for writing bytes to a file
import java.io.FileOutputStream;
// Define the class for testing byte-stream reading and copying
public class Testingmyown1 
{
    // Main entry point of the program
    public static void main(String[] args)
    {
        // Path of the source file to read from
        String filePath= "InputFiles/Inputfile1.txt";
        // Path of the destination file to write copied bytes to
        String OutputFilePath="Outputfiles/Testingmyown1Output.txt";
        // Open FileInputStream to inspect the first 100 bytes of the file
        try(FileInputStream input = new FileInputStream(filePath))
        {
            // Store each byte read from the stream
            int data;
            // Track how many bytes have been read so far
            int count=1;
            // Print header message before reading bytes
            System.out.println("Using FileInputStream to read the data from the file");
            // Read bytes sequentially until end-of-file (-1)
            while((data=input.read())!=-1)
            {
                // Display the integer byte value and its corresponding character
                System.out.print(data+" : "+(char)data+" ");
                // Stop reading once 100 bytes have been printed
                if(count==100)
                {
                    // Exit the loop early
                    break;
                }
                // Print a line break after every 9 bytes for readable formatting
                if(count%9==0)
                {
                    // Move output to the next line
                    System.out.println();
                }
                // Increment the byte counter
                count++;
            }
        }
        // Handle any I/O error during the initial read operation
        catch(IOException e)
        {
            // Print the error details
            System.out.println("Hi there this is the Error: "+ e.getMessage());
        }
    
    // Open both input and output byte streams to copy the complete file
    try(FileInputStream input = new FileInputStream(filePath);FileOutputStream op= new FileOutputStream(OutputFilePath))
    {
        // coping the file from one file to another file using byte stream
        // Variable to hold each byte being transferred
        int data;
        // Print status message before copying
        System.out.println("Using FileInputStream to read the data from the file and copying it to another file");
        // Loop through every byte in the input file until -1
        while((data=input.read())!=-1)
        {
            // Write the byte directly to the output file
            op.write(data);
        }
    }
    // Handle any I/O error during the copy operation
    catch(IOException e)
    {
        // Print the error details
        System.out.println("Hi there this is the Error: "+ e.getMessage());
    }
}
}
