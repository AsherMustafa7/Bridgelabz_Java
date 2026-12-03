package JavaRegex.Intermediateregexandgroups;

/*
Write a Java program to demonstrate the alternation pipe symbol (|) and compare
non-capturing groups (?:...) with capturing groups (...) in regular expressions.

Hint =>
1. Import java.util.regex.* to use Pattern and Matcher.
2. Define an input string containing words like "cat", "bat", "rat", and compound words.
3. Test both "(?:cat|bat)" (non-capturing group) and "(cat|bat)" (capturing group) using a helper method.
4. For each match, print group(0), groupCount(), group(1) if present, and start()/end() indices.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.*;
public class ThePipeSymboleandtheQuestioncolon 
{
    public static void main(String[] args) {
        // Define a sample string containing multiple words and compound combinations
        String input =
            "cat, bat, rat, mat, catbat, batcat, dog, catdog, batdog";

        // Test alternation inside a non-capturing group (?:cat|bat)
        test(input, "(?:cat|bat)");
        // Test alternation inside a capturing group (cat|bat)
        test(input, "(cat|bat)");
    }

    // Helper method to compile the regex and print match and group details
    static void test(String input, String regex) {
        // Compile the given regex pattern and create a matcher on the input
        Pattern p = Pattern.compile(regex);
        Matcher m = p.matcher(input);

        // Print the regex pattern currently being evaluated
        System.out.println("\nPattern: " + regex);

        // Find every match in the input string
        while (m.find()) {
            // Print the full matched substring (Group 0)
            System.out.println(
                "Full match: " + m.group(0) +" Group 0" 
            );

            // Print the number of capturing groups defined in the pattern
            System.out.println(
                "Number of groups: " + m.groupCount()
            );

            // Print Group 1 only when at least one capturing group exists
            if (m.groupCount() >= 1) {
                System.out.println(
                    "Group 1: " + m.group(1)
                );
            }

            // Print the start and end positions of the match
            System.out.println(
                "Start: " + m.start() + ", End: " + m.end()
            );
        }
    }
}
