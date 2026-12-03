package JavaExceptions.JavaExceptionQuestions;

/*
 * Problem Statement: Demonstrate the use of both throw and throws keywords with a checked IOException.
 * Hint => Explicitly throw an IOException in a helper method declared with throws IOException and handle it in main.
 * Author: Asher Mustafa
 * Date: 21-10-2026
 */

// Import Java I/O classes including IOException
import java.io.*;

// Class demonstrating throw and throws keywords in Java exception handling
public class ThrowsandThrow 
{
    // Main entry point of the program
    public static void main (String [] args)
    {
        // Try invoking the method that throws a checked IOException
        try
            {
                // Call exc() which throws an IOException
                exc();
            }
        // Catch the IOException thrown by exc()
        catch(IOException e)
            {
                // Print the exception message
                System.out.println(e.getMessage());
            }
    }
    // Helper method declaring throws IOException to signal a checked exception
    static void exc() throws IOException
    {
        // Explicitly throw a new IOException with a custom message
        throw new IOException("Hello world! this is an Ioexception");
    }
    
}
