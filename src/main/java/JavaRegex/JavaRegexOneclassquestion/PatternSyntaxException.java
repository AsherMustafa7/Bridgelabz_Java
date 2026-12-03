package JavaRegex.JavaRegexOneclassquestion;

/*
Write a Java program to demonstrate handling java.util.regex.PatternSyntaxException
when compiling an invalid regular expression pattern.

Hint =>
1. Import java.util.regex.* to use Pattern.
2. Wrap Pattern.compile() of an invalid regex (such as "[a-z" with an unclosed bracket) in a try block.
3. Catch java.util.regex.PatternSyntaxException and print getDescription(), getIndex(), and getMessage().

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.*;
public class PatternSyntaxException 
{
    public static void main(String[] args) 
    {
        // Attempt to compile an invalid regular expression inside a try-catch block
        try
        {
            // Define a malformed regex missing its closing square bracket
            String regex = "[a-z"; // Invalid regex pattern
            // Compiling the malformed regex throws PatternSyntaxException
            Pattern p = Pattern.compile(regex);
        }
        catch (java.util.regex.PatternSyntaxException e)
        {
            // Print the description of the syntax error
            System.out.println("PatternSyntaxException: " + e.getDescription());
            // Print the approximate index in the pattern where the error occurred
            System.out.println("Index: " + e.getIndex());
            // Print the full formatted exception message
            System.out.println("Message: " + e.getMessage());
        }
    }    
}
