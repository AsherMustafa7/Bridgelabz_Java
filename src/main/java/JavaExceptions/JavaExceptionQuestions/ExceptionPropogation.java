package JavaExceptions.JavaExceptionQuestions;

/*
 * Problem Statement: Demonstrate unchecked exception propagation up the call stack from a nested method to main.
 * Hint => Trigger an ArithmeticException in methordB, call it from methordA without handling, and catch it in main.
 * Author: Asher Mustafa
 * Date: 21-10-2026
 */

// Import Java I/O classes
import java.io.*;
// Class demonstrating unchecked exception propagation across method calls
public class ExceptionPropogation 
{
    // Method where an unchecked ArithmeticException originates
    static void methordB()
    {
        // Divide by zero to trigger ArithmeticException
        int a = 5/0;
        // Print the result (not reached due to exception)
        System.out.println(a);
    }
    // Intermediate method that invokes methordB without catching the exception
    static void methordA()
    {
        // Call methordB so its exception propagates up to the caller
        methordB();
    }
    // Main entry point of the program
    public static void main (String [] args)
    {
        // Try calling methordA and catch any propagated ArithmeticException
        try
        {
            // Invoke methordA which delegates to methordB
            methordA();
        // Catch the ArithmeticException propagated from methordB
        } catch (ArithmeticException e) {
            // Print the exception message
            System.out.println(e.getMessage());
        }
    }
}
