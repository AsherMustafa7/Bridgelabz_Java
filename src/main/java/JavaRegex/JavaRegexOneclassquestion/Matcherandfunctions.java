package JavaRegex.JavaRegexOneclassquestion;

/*
Write a Java program to demonstrate core Matcher methods (find(), group(), start(), and end())
on two different strings containing digit sequences.

Hint =>
1. Import Matcher and Pattern from java.util.regex.
2. Compile the regex "\\d+" and create two Matcher objects for different input strings.
3. Call find(), group(), start(), and end() on each matcher to inspect the matched substring and its bounds.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Matcherandfunctions 
{
    public static void main(String[] args) 
    {
        // Compile a regex pattern to match one or more consecutive digits
        Pattern p = Pattern.compile("\\d+");

        // Create matchers for two strings with digits at different positions
        Matcher first = p.matcher("123 abc");
        Matcher second = p.matcher("xyz 456");

        // Find and display the match, text, start index, and end index for the first string
        System.out.println(first.find());  // true
        System.out.println(first.group()); // 123
        System.out.println(first.start());  // 0
        System.out.println(first.end());    // 3

        // Find and display the match, text, start index, and end index for the second string
        System.out.println(second.find());  // true
        System.out.println(second.group()); // 456
        System.out.println(second.start());  // 4
        System.out.println(second.end());    // 7
    }  
}
