package javaString.Level1;
/*
Question:
7. Write a program to demonstrate IllegalArgumentException using an invalid substring range and handle the runtime exception.

Hints:
1. Take a String input.
2. Use substring with start index greater than end index.
3. Use try catch for IllegalArgumentException and generic RuntimeException.
4. In Java, an invalid substring range is actually reported as StringIndexOutOfBoundsException, which is a RuntimeException, so the generic catch is also included.

Author: Asher Mustafa
Date: 25 - 09 - 2026
*/
// Import Scanner class
import java.util.Scanner;
// Define the IllegalArgumentExceptionDemo class
public class IllegalArgumentExceptionDemo
{
    // Static method to demonstrate an invalid substring range and handle the resulting exception
    public static void calling()
    {
        // Initialize the sample string
        String str = "Asher Mustafa";
        // Set start index to the string's length (greater than end index)
        int start = str.length();
        // Set end index to 0 to create an invalid substring range
        int end = 0;
        // Attempt the invalid substring operation inside a try block
        try
        {
            // Call substring with start > end, which triggers a runtime exception
            System.out.println("The substring : " + str.substring(start, end));
        }
        // Catch IllegalArgumentException if thrown
        catch (IllegalArgumentException e)
        {
            // Print the exception message
            System.out.println("The Exception " + e.getMessage());
            // Print the fully qualified exception class name
            System.out.println("Error : " + e.getClass().getName());
            // Print the simple exception class name
            System.out.println("Error : " + e.getClass().getSimpleName());
        }
        // Catch generic RuntimeException (such as StringIndexOutOfBoundsException)
        catch (RuntimeException e)
        {
            // Print the exception message
            System.out.println("The Exception " + e.getMessage());
            // Print the fully qualified exception class name
            System.out.println("Error : " + e.getClass().getName());
            // Print the simple exception class name
            System.out.println("Error : " + e.getClass().getSimpleName());
        }
    }
    // Main method to execute the program
    public static void main(String[] args)
    {
        // Invoke the calling method to run the exception demonstration
        calling();
        // Exit the main method
        return;
    }
}