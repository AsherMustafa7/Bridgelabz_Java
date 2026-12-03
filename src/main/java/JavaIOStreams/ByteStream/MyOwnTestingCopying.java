package JavaIOStreams.ByteStream;

/*
Program to copy data from a source file to a destination file byte by byte using FileInputStream and FileOutputStream.

Hint =>
1. Define the source and destination file paths.
2. Open FileInputStream and FileOutputStream inside a try-with-resources block.
3. Read each byte in a loop until end-of-stream (-1), print its integer and character value, and write it to the output stream.
4. Catch and display any IOException encountered during file operations.

* Author: Asher Mustafa
* Date: 24-10-2026
*/

// Import FileInputStream for reading raw bytes from a file
import java.io.FileInputStream;
// Import FileOutputStream for writing raw bytes to a file
import java.io.FileOutputStream;
// Import IOException for handling input/output errors
import java.io.IOException;

// Define the main class for testing byte-stream file copying
public class MyOwnTestingCopying 
{
    // Main entry point of the program
    public static void main(String[] args) 
    {
        // Specify the path of the input file to read from
        String sourceFilePath = "InputFiles/Inputfile1.txt";
        // Specify the path of the output file to copy data into
        String destinationFilePath = "Outputfiles/MyOwnTestingCopying.txt";

        // Open input and output byte streams with automatic resource closing
        try(FileInputStream input = new FileInputStream(sourceFilePath);FileOutputStream op= new FileOutputStream(destinationFilePath))
        {
            // coping the file from one file to another file using byte stream
            // Variable to store each byte read from the source file
            int data;
            // Print a status message indicating the start of the byte-stream copy
            System.out.println("Using FileInputStream to read the data from the file and copying it to another file");
            // Read bytes one by one until -1 indicates end of file
            while((data=input.read())!=-1)
            {
                // Print the raw byte value alongside its character representation
                System.out.print(data+" : "+(char)data+" ");
                // each character will get written. Character by character.
                // Write the current byte to the destination file
                op.write(data);
            }
            // Confirm that the file copy completed successfully
            System.out.println("File copied successfully from " + sourceFilePath + " to " + destinationFilePath);
        }
        // Catch any I/O error that occurs while opening, reading, or writing files
        catch(IOException e)
        {
            // Display the error message from the caught exception
            System.out.println("Hi there this is the Error: "+ e.getMessage());
        }
        // Now say we wanted to use Buffer what then
        // We can use a buffer to read and write data in chunks, which is more efficient for large files.
      
}
}