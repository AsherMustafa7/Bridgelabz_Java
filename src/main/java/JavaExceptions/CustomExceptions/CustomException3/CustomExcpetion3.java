package JavaExceptions.CustomExceptions.CustomException3;

/*
 * Problem Statement: Demonstrate catching a runtime division-by-zero exception using a general Exception catch block.
 * Hint => Perform integer division by zero inside a try block and print the exception message inside catch(Exception e).
 * Author: Asher Mustafa
 * Date: 21-10-2026
 */

// Import Java I/O classes
import java.io.*;
// Class demonstrating basic try-catch exception handling
public class CustomExcpetion3 
{
    
    // Main entry point of the program
    public static void main(String[] args) 
    {
        // Try executing an arithmetic operation that throws an exception
        try
        {
            // Divide by zero to trigger an ArithmeticException
            int a =5/0;
        }
        // Catch any Exception thrown in the try block
        catch(Exception e)
        {
            // Print the error message of the caught exception
            System.out.println(e.getMessage());
        }
    }
}
