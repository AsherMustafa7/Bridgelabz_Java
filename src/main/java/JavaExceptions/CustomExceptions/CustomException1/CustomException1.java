package JavaExceptions.CustomExceptions.CustomException1;

/*
 * Problem Statement: Create and throw a custom checked exception when validating an age below 18.
 * Hint => Extend Exception to define InvalidAgeException, throw it in Validage when age < 18, and catch it in main.
 * Author: Asher Mustafa
 * Date: 21-10-2026
 */

// Import Java I/O classes
import java.io.*;

// Main class demonstrating a custom checked exception for age validation
public class CustomException1 
{
    // Main entry point of the program
    public static void main (String [] args)
    {
        // Try calling the age validation method
        try
            {
                // Validate an age under 18 to trigger InvalidAgeException
                Validage(16);
            }
        // Catch the custom InvalidAgeException
        catch(InvalidAgeException e)
            {
                // Print the exception message
                System.out.println(e.getMessage());
            }
    }
    // Method that validates whether the given age is at least 18
    static void Validage(int age) throws InvalidAgeException
    {
        // Check if age is below the minimum threshold of 18
        if(age<18)
        {
            // Throw the custom exception with a descriptive message
            throw new InvalidAgeException("Hiii this is invalid age less than 18");
        }
        // Confirm age is valid when no exception is thrown
        System.out.println("Age is valid");
    }
    
}
// Custom checked exception class for invalid age values
class InvalidAgeException extends Exception
    {
        // Constructor accepting the error message
        public InvalidAgeException(String message)
        {
            // Pass the message to the parent Exception class
            super(message);
        }
    }