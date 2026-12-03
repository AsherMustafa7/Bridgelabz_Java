package JavaRegex.JavaRegexOneclassquestion;

/*
Write a Java program to find all numeric order values and their starting indices in a string
using Matcher.find() and Matcher.start(), and validate a full numeric string with Pattern.matches().

Hint =>
1. Import java.util.regex.* to use Pattern and Matcher.
2. Compile the regex "\\d+" and create a Matcher for the order list string.
3. Use a while loop with m.find() to print each matched number and its start index via m.start().
4. Use Pattern.matches("\\d+", "12345") to verify whether an entire string consists only of digits.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.*;

public class MatcherAndStart{
    public static void main(String[] args) {
        // Define an input string containing multiple order numbers
        String input = "Order 125, Order 450, Order 890";

        // Compile a regex pattern that matches one or more digits
        Pattern p = Pattern.compile("\\d+");
        // Create a matcher for the input string
        Matcher m = p.matcher(input);

        // Find each numeric substring and display its starting index
        while (m.find()) {
            System.out.println(
                m.group() + " starts at " + m.start()
            );
        }
        // Validate whether the entire string "12345" contains only digits
        boolean valid = Pattern.matches("\\d+", "12345");
        // Print the validation result
        System.out.println("Is '12345' a valid number? " + valid);
    }
}