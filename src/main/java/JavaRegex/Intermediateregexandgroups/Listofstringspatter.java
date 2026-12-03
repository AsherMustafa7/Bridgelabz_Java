package JavaRegex.Intermediateregexandgroups;

/*
Write a Java program to compare Matcher.matches() and Matcher.find() across an array of strings
using a digit-matching regular expression pattern.

Hint =>
1. Import java.util.regex.* for Pattern and Matcher.
2. Store sample strings containing mixed text and digits in a String array.
3. Compile the regex "\\d+" and iterate over the array using matches() to check full-string matches.
4. Iterate over the array again using find() to locate every digit substring along with its start and end indices.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.*;
public class Listofstringspatter 
{
    public static void main(String[] args) 
    {
        // Initialize an array of sample strings containing words and numbers
        String[] arr = {"apple123 456", "banana 123", "cherry 789", "date23", "elder45berry","123456789"};
        // Define the regex pattern to match one or more consecutive digits
        String pattern = "\\d+"; // Pattern to match strings containing 'a'
        // Compile the regex pattern into a Pattern object
        Pattern p = Pattern.compile(pattern);

        // Demonstrate matches(), which only succeeds when the entire string matches the pattern
        System.out.println("Strings containing we are using matches function notice: "); //only the strings that fully match the pattern will be printed
        for (String str : arr) 
        {
            // Create a matcher for the current string
            Matcher m = p.matcher(str);
            // Check if the entire string matches the digit pattern
            while (m.matches()) 
            {
                // Print the matched text along with its start and end indices
                System.out.print(m.group()+"\t");
                System.out.print("Start index: " + m.start()+"\t");
                System.out.println("End index: " + m.end()+"\t");
                 break; // Exit the loop after finding the first match
            }
        }

        // Demonstrate find(), which locates every matching subsequence within each string
        System.out.println("Strings containing we are using find() function notice: "); // find() method will find the first occurrence of the pattern in the string and return true if found, otherwise false
        for (String str : arr) 
        {
            // Create a matcher for the current string
            Matcher m = p.matcher(str);
            // Loop through all digit subsequences found in the string
            while (m.find()) 
            {
                // Print each matched digit sequence along with its start and end indices
                System.out.print(m.group()+"\t");
                System.out.print("Start index: " + m.start()+"\t");
                System.out.println("End index: " + m.end()+"\t");
                 // Exit the loop after finding the first match
            }
        }
    }
}
