package JavaRegex.Intermediateregexandgroups;

/*
Write a Java program to demonstrate Matcher.find(), Matcher.matches(), Matcher.group(),
and Matcher.start() on strings containing numeric sequences.

Hint =>
1. Import java.util.regex.* for Pattern and Matcher.
2. Compile the regex "\\d+" and create two Matcher instances for different input strings.
3. Loop through matches using find() and print results from matches(), group(), and start().

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.*;
public class Stringmatcherandfind 
{
    public static void main(String[] args) 
    {
        // Compile a pattern that matches one or more consecutive digits
        Pattern p = Pattern.compile("\\d+");

        // Create matchers for a purely numeric string and a mixed alphanumeric string
        Matcher m1 = p.matcher("123");
        Matcher m2 = p.matcher("abc123 456 789");

        // Iterate over matches found in m1 and display match details
        while (m1.find()) {
            // Check whether the entire input matches the pattern
            System.out.println(m1.matches());
            // Print the matched digit sequence
            System.out.println(m1.group());
            // Print the starting index of the match
            System.out.println(m1.start());
        }

        // Iterate over matches found in m2 and print group and start index
        while (m2.find()) {
            
            // Print the matched sequence from m1
            System.out.println(m1.group());
            // Print the starting index from m1
            System.out.println(m1.start());
        }
    }
}
