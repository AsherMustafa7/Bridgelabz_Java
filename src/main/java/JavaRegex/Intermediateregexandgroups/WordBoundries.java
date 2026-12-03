package JavaRegex.Intermediateregexandgroups;

/*
Write a Java program to demonstrate word boundary anchors (\b) in regular expressions
by matching the exact whole word "cat" across an array of strings.

Hint =>
1. Import java.util.regex.* for Pattern and Matcher.
2. Create an array containing whole-word and partial-word occurrences of "cat".
3. Compile the regex "\\bcat\\b" so partial matches like "category" and "bobcat" are excluded.
4. Iterate over each string and print the matched word along with its start and end indices.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.*;
public class WordBoundries 
{
    public static void main(String[] args) 
    {
        // Define an array containing exact and partial occurrences of "cat"
        String arr[] = {"cat", "category","bobcat", "cat"};
        // Define a regex pattern using word boundaries (\b) to match only the whole word "cat"
        String pattern = "\\bcat\\b"; // Pattern to match the word "cat" as a whole word
        // Compile the word-boundary regex pattern
        Pattern p = Pattern.compile(pattern);

        // Iterate through each word in the array
        for (String str : arr) 
        {
            // Create a matcher for the current string
            Matcher m = p.matcher(str);
            // Search for a whole-word match in the current string
            while (m.find()) 
            {
                
                // Print the matched word along with its start and end indices
                System.out.print(m.group()+"\t");
                System.out.print("Start index: " + m.start()+"\t");
                System.out.println("End index: " + m.end()+"\t");
                // Stop after reporting the first match in the string
                break; // Exit the loop after finding the first match
            }
        }
    }
}
