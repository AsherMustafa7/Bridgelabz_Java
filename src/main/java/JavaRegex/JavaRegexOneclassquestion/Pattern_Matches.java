
package JavaRegex.JavaRegexOneclassquestion;

/*
Write a Java program to validate whether an entire string consists only of digits
using the static Pattern.matches() method.

Hint =>
1. Import java.util.regex.* for the Pattern class.
2. Call Pattern.matches("\\d+", "12345") to check if the full string matches one or more digits.
3. Print the boolean validation result to the console.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.*;

public class Pattern_Matches{
    public static void main(String[] args) {
        
        // Check if the entire string "12345" matches one or more digits
        boolean valid = Pattern.matches("\\d+", "12345");
        // Display the boolean validation result
        System.out.println("Is '12345' a valid number? " + valid);
    }
}