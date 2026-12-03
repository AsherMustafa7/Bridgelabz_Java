package JavaRegex.Intermediateregexandgroups;

/*
Write a Java program to demonstrate the behavior of greedy (\d+), reluctant (\d+?),
and possessive (\d++ and \d*+) regex quantifiers on an alphanumeric string.

Hint =>
1. Import java.util.regex.* to use Pattern and Matcher.
2. Define regex strings for greedy, reluctant, and possessive quantifiers.
3. Compile each pattern, run matcher.find() in a loop, and print every matched substring along with its start and end indices.
4. Observe how greedy consumes as much as possible, reluctant consumes as little as possible, and possessive never backtracks.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.*;
public class GreedyReluctantPossisive 
{
    public static void main(String[] args) 
    {
        // Define the input string containing letters and digit sequences
        String input = "abc123def456ghi789";
        // Define greedy, reluctant, and possessive quantifier regex patterns
        String greedyPattern = "\\d+"; // Greedy pattern
        String reluctantPattern = "\\d+?"; // Reluctant pattern
        String possessivePattern = "\\d++"; // Possessive pattern
        String PossivePattern2 = "\\d*+"; // Possessive pattern

        // Compile and run the greedy pattern to match maximal digit runs
        System.out.println("Greedy Pattern Matches:");
        Pattern greedy = Pattern.compile(greedyPattern);
        Matcher greedyMatcher = greedy.matcher(input);
        while (greedyMatcher.find()) 
        {
            // Print each matched substring and its start and end indices
            System.out.println("Found: " + greedyMatcher.group());
            System.out.println("Start index: " + greedyMatcher.start());
            System.out.println("End index: " + greedyMatcher.end());
        }
        // explination of \\d+ will basically match one or more digits in a greedy manner, meaning it will try to match as many digits as possible. In the input string "abc123def456ghi789", the greedy pattern will find three matches: "123", "456", and "789". Each match is printed along with its start and end indices in the input string.

        // Compile and run the reluctant pattern to match the shortest possible digit sequences
        System.out.println("\nReluctant Pattern Matches:");
        Pattern reluctant = Pattern.compile(reluctantPattern);
        Matcher reluctantMatcher = reluctant.matcher(input);
        while (reluctantMatcher.find()) 
        {
            // Print each single-digit match and its index boundaries
            System.out.println("Found: " + reluctantMatcher.group());
            System.out.println("Start index: " + reluctantMatcher.start());
            System.out.println("End index: " + reluctantMatcher.end());
        }
        // explination of \\d+? will match one or more digits in a reluctant manner, meaning it will try to match as few digits as possible. In the input string "abc123def456ghi789", the reluctant pattern will find three matches: "1", "2",  "3" , "4", "5", "6", "7", "8", and "9". Each match is printed along with its start and end indices in the input string.

        // Compile and run the possessive one-or-more pattern without backtracking
        System.out.println("\nPossessive Pattern Matches:");
        Pattern possessive = Pattern.compile(possessivePattern);
        Matcher possessiveMatcher = possessive.matcher(input);
        while (possessiveMatcher.find()) 
        {
            // Print each matched digit group and its start and end positions
            System.out.println("Found: " + possessiveMatcher.group());
            System.out.println("Start index: " + possessiveMatcher.start());
            System.out.println("End index: " + possessiveMatcher.end());
        }
        // explination of \\d++ will match one or more digits in a possessive manner, meaning it will try to match as many digits as possible and will not give up any characters once they have been matched. In the input string "abc123def456ghi789", the possessive pattern will find three matches: "123", "456", and "789". Each match is printed along with its start and end indices in the input string.

        // Compile and run the possessive zero-or-more pattern, which also matches empty positions
        System.out.println("\nPossessive Pattern Matches2:");
        Pattern possessive2 = Pattern.compile(PossivePattern2);
        Matcher possessiveMatcher2 = possessive2.matcher(input);
        while (possessiveMatcher2.find()) 
        {
            // Print each matched substring (including empty matches) and its indices
            System.out.println("Found: " + possessiveMatcher2.group());
            System.out.println("Start index: " + possessiveMatcher2.start());
            System.out.println("End index: " + possessiveMatcher2.end());
        }
        // explination of \\d*+ will match zero or more digits (Koi bhi digit nahi-> * , ya phir sabkuch ->+) in a possessive manner, meaning it will try to match as many digits as possible and will not give up any characters once they have been matched. In the input string "abc123def456ghi789", the possessive pattern will find three matches: empty, empty, empty , 123, empty, empty, empty, 456, empty, empty, empty, 789, empty . Each match is printed along with its start and end indices in the input string.
    }
}
