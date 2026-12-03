package JavaRegex.Intermediateregexandgroups;

/*
Write a Java program to demonstrate the types and uses of regular expression anchors (^, $, \A, \Z, and \z)
for matching specific positions at the beginning and end of input strings.

Hint =>
1. Import java.util.regex.Pattern to compile and evaluate anchor-based regex patterns.
2. Compare Pattern.matches() with start (^) and end ($) anchors on strings starting or ending with digits.
3. Demonstrate absolute boundary anchors (\A, \Z, and \z) and compare $ with \z on a string ending in a newline (\n).
4. Anchors assert positions without consuming characters:
   - ^  : Beginning of input, or line in multiline mode
   - $  : End of input, or line in multiline mode
   - \A : Absolute beginning of input
   - \Z : End of input, allowing a final line terminator
   - \z : Absolute end of input

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.Pattern;

public class Anchors_types_uses 
{
    public static void main(String[] args) 
    {
        // Define sample input strings starting or ending with digits
        String input = "123abc";
        String input2 = "abc345"; // Pattern to match strings that start with digits and end with 'abc'

        // Check if the entire string consists only of digits
        System.out.println(Pattern.matches("\\d+", input));
        // Check if input starts with one or more digits using the ^ anchor
        System.out.println(Pattern.compile("^\\d+").matcher(input).find());
        // Check if input ends with one or more digits using the $ anchor
        System.out.println(Pattern.compile("\\d+$").matcher(input).find());
        // Check if input2 starts with digits using ^ (returns false)
        System.out.println(Pattern.compile("^\\d+").matcher(input2).find()); // false because input2 does not start with digits
        // Check if input2 ends with digits using $ (returns true)
        System.out.println(Pattern.compile("\\d+$").matcher(input2).find()); // true because input2 ends with digits

        // now lets see \A and \Z and \z
        /*  Suppose the input ends with a newline:
            String input = "hello\n";
            In Java's default regex mode, `$` can match before a final line terminator, whereas `\z` 
            matches only at the absolute end of the input */

        // Check if input starts with digits at the absolute beginning using \A
        System.out.println(Pattern.compile("\\A\\d+").matcher(input).find()); // true because input starts with digits
        // Check matching digits after \Z anchor (returns false)
        System.out.println(Pattern.compile("\\Z\\d+").matcher(input).find()); // false because input does not end with digits
        // Check matching digits after \z absolute end anchor (returns false)
        System.out.println(Pattern.compile("\\z\\d+").matcher(input).find());

        // Define an input string ending with a trailing newline character
        String input3 = "hello\n"; // false because input does not end with digits
        // Match "hello" before the final line terminator using $
        System.out.println(Pattern.compile("hello$").matcher(input3).find()); // true because input3 ends with 'hello' before the newline
        // Attempt to match "hello" at the absolute end using \z (fails due to trailing newline)
        System.out.println(Pattern.compile("hello\\z").matcher(input3).find()); // false because input3 does not end with 'hello' at the absolute end of the string


        
    }
}
