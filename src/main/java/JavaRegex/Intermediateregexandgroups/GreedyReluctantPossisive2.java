package JavaRegex.Intermediateregexandgroups;

/*
Write a Java program to compare greedy (<.*>), reluctant (<.*?>), and negated character class (<[^>]*>)
regex patterns when matching XML/HTML-style tags in a string.

Hint =>
1. Import Pattern and Matcher from java.util.regex.
2. Create an input string containing multiple XML-like tags.
3. Define a helper method test(String input, String regex) that compiles the pattern and prints all matches using find().
4. Test greedy, reluctant, and negated-class patterns to observe how each matches the tags.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GreedyReluctantPossisive2 
{
     public static void main(String[] args) {
        // Define an XML-like input string containing multiple tag pairs
        String input =
            "<name>Asher</name><name>Java</name>";

        // Test greedy matching across the entire string from first '<' to last '>'
        test(input, "<.*>");
        // Test reluctant matching to capture each individual tag separately
        test(input, "<.*?>");
        // Test negated character class matching to capture each tag without backtracking
        test(input, "<[^>]*>");
    }
    
    // Helper method to compile a regex and print all matches found in the input string
    static void test(String input, String regex) {
        // Compile the regex pattern and create a matcher for the input
        Matcher m = Pattern.compile(regex).matcher(input);

        // Display the regex pattern being tested
        System.out.println("Pattern: " + regex);

        // Iterate through all matches and print each matched substring
        while (m.find()) {
            System.out.println(m.group());
        }

        // Print a blank line to separate output for each pattern
        System.out.println();
    }
}
