package JavaExceptions.JavaExceptionQuestions;

/*
 * Problem Statement: Handle an ArithmeticException caused by division by zero and display both the message and exception class name.
 * Hint => Catch ArithmeticException, print e.getMessage() and e.getClass().getSimpleName(), and continue normal execution afterward.
 * Author: Asher Mustafa
 * Date: 21-10-2026
 */

// Import Java I/O classes
import java.io.*;

// Class demonstrating handling of ArithmeticException
public class ArthematicException 
{
    // Main entry point of the program
    public static void main (String [] args)
    {
        // Try block enclosing risky division operation
        try
            {
                // Divide 5 by 0 to trigger an ArithmeticException
                int a = 5/0;
                // Print result (not reached due to exception)
                System.out.println(a);
            }
        // Catch the ArithmeticException thrown by division by zero
        catch(ArithmeticException e)
            {
                // Inform the user that division by zero is not allowed
                System.out.println("cant divide by 0");
                // Print the detailed message from the exception
                System.out.println(e.getMessage());
                // Print the simple class name of the caught exception
                System.out.println(e.getClass().getSimpleName());
            }
        // Confirm execution continues normally after handling the exception
        System.out.println("Program completed.");
    }
}
