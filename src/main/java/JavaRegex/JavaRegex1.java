package JavaRegex;

/*
Write a Java program to extract and display all whole words from a sentence
using word boundary (\b) and word character (\w+) regular expressions.

Hint =>
1. Import java.util.regex.* for regex support.
2. Define an input sentence and the regex pattern "\\b\\w+\\b" to match whole words.
3. Compile the pattern and create a Matcher for the input sentence.
4. Loop with matcher.find() and print each matched word using matcher.group().

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.*;
public class JavaRegex1 
{
    public static void main(String[] args) 
    {
        // Define the input sentence to extract words from
        String input = "Hello, my name is Asher. I am 25 years old.";
        // Define a regex pattern to match whole words bounded by word boundaries
        String regex = "\\b\\w+\\b"; // Matches whole words
        // what is the difference between \\w and \\b in regex?
        // \\w matches any word character (alphanumeric or underscore)
        // \\b matches a word boundary, which is the position between a word character and a non-word character
        // Compile the regular expression into a Pattern instance
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(regex);
        // Create a Matcher to search the input string
        java.util.regex.Matcher matcher = pattern.matcher(input);

        // Print all whole words found in the input string
        System.out.println("Words found in the input string:");
        while (matcher.find()) {
            // Output the currently matched word
            System.out.println(matcher.group());
        }
    }
}
