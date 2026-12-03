package JavaIOStreams.FileInputStream;

/*
Program to compare reading the same text file using a character stream (FileReader) and a byte stream (FileInputStream).

Hint =>
1. Open the input file with FileReader inside a try-with-resources block.
2. Read each character code until -1 and print both its integer value and character form.
3. Reopen the same file with FileInputStream to read raw bytes until -1 and print each byte and its cast character.
4. Catch and display any IOException for both reading blocks.

* Author: Asher Mustafa
* Date: 22-10-2026
*/

// Import FileInputStream for byte-based file reading
import java.io.FileInputStream;
// Import IOException for handling I/O errors
import java.io.IOException;
// Import all classes from java.io package
import java.io.*;

// Import FileReader for character-based file reading
import java.io.FileReader;
// Define class comparing FileReader and FileInputStream
public class FileInputStreamTestandFileReader 
{
    // Main entry point of the program
    public static void main(String[] args) 
    {
        // Open the input file using FileReader to read characters
        try(FileReader input=new FileReader("InputFiles/Inputfile1.txt"))
        {
            // Variable to store each character code read from the file
            int data;
            // Print header message for the FileReader test
            System.out.println("NEW VERSION - TEST OF FILE READER Well this is Asher Mustafa");
            // Read characters one by one until end of stream (-1)
            while((data=input.read())!=-1) // -1 tells that the end of the stream has been reached
            {
                // Print the character code and its corresponding character
                System.out.println(data+" : "+(char)data);
               
            }
        }
        // Catch any I/O error that occurs while reading with FileReader
        catch(IOException e)
        {
            // Print the exception error message
            System.out.println("Hi there this is the Error: "+ e.getMessage());
        }

        // Print a visual separator between the two test outputs
        System.out.println("---------------------------------------------------");
        // Inform the user that the FileInputStream test is starting
        System.out.println("Now we will use FileInputStream to read the same file");
        // Open the same input file using FileInputStream to read raw bytes
        try(FileInputStream input=new FileInputStream("InputFiles/Inputfile1.txt"))
        {
            // Variable to store each byte read from the file
            int data;
            // Read bytes one by one until end of stream (-1)
            while((data=input.read())!=-1)
            {
                // Print the raw byte value and its cast character representation
                System.out.println(data+" : "+(char)data);
               
            }
        }
        // Catch any I/O error that occurs while reading with FileInputStream
        catch(IOException e)
        {
            // Print the exception error message
            System.out.println("Hi there this is the Error: "+ e.getMessage());
        }
    }   
}
