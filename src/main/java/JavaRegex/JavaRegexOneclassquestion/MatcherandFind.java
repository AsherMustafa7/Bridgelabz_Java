package JavaRegex.JavaRegexOneclassquestion;

/*
Write a Java program to illustrate the difference between Matcher.matches() and Matcher.find()
when searching for numeric sequences in strings.

Hint =>
1. Import java.util.regex.* for Pattern and Matcher.
2. Compile the pattern "\\d+" to match digit sequences.
3. Compare m1.matches() on a purely numeric string with m2.matches() on a mixed string.
4. Use m3.find() and m3.group() to locate and extract the digits embedded inside a longer string.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.*;

public class MatcherandFind {
    public static void main(String[] args) {
        // Compile a regex pattern matching one or more digits
        Pattern pattern = Pattern.compile("\\d+");

        // Create matchers for a digits-only string and a string containing text with digits
        Matcher m1 = pattern.matcher("12345");
        Matcher m2 = pattern.matcher("Roll number: 12345");

        // Check full-string match on both inputs using matches()
        System.out.println(m1.matches());
        System.out.println(m2.matches());

        // Create a fresh matcher and search for a digit subsequence using find()
        Matcher m3 = pattern.matcher("Roll number: 12345");
        // Print whether a matching subsequence was found
        System.out.println(m3.find());
        // Print the matched digit substring
        System.out.println(m3.group());
    }
}