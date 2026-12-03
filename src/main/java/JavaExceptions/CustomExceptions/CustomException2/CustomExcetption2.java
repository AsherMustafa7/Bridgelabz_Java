package JavaExceptions.CustomExceptions.CustomException2;

/*
 * Problem Statement: Demonstrate declaring and propagating a checked IOException using the throws keyword and handling it in main.
 * Hint => Throw an IOException in a helper method declared with throws IOException and catch it inside main.
 * Author: Asher Mustafa
 * Date: 21-10-2026
 */

// Import Java I/O classes including IOException
import java.io.*;
// Class demonstrating checked IOException propagation with throws
public class CustomExcetption2 
{
    
    // Method that explicitly throws a checked IOException
    static void MA() throws IOException
    {
        // Throw a new IOException with a custom message
        throw new IOException("Hiii this is an IOException");
    }
    // Method that calls MA and propagates its checked IOException
    static void MB() throws IOException
    {
        // Invoke MA, letting IOException propagate to the caller
        MA();
    }
    // Main entry point of the program
    public static void main(String[] args) 
    {
        // Try invoking the method that throws IOException
        try
        {
            // Call MA which throws an IOException
            MA();
        }
        // Catch the thrown IOException
        catch(IOException e)
        {
            // Print the exception message to standard output
            System.out.println(e.getMessage());
        }
    }
}
