package JavaRegex.Intermediateregexandgroups;

/*
Write a Java program to demonstrate nested capturing groups in a regular expression
and display every captured group along with the total group count.

Hint =>
1. Import Matcher and Pattern from java.util.regex.
2. Compile a regex pattern containing nested parentheses such as "((ab)(cd))".
3. Verify the full string match using Matcher.matches().
4. Loop from index 0 through matcher.groupCount() and print each group using matcher.group(i).

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Groupcounter {
    public static void main(String[] args) 
    {
        // Define the input string to match against the nested group pattern
        String input = "abcd";
        // Compile a regex with nested capturing groups numbered by opening parentheses
        Pattern p = Pattern.compile("((ab)(cd))");
        // Create a matcher for the input string
        Matcher m = p.matcher(input);

        // Check if the entire input matches the pattern
        if (m.matches()) {
            // Iterate from group 0 (entire match) through all capturing groups
            for (int i = 0; i <= m.groupCount(); i++) {
                // Print the group index and its captured substring
                System.out.println(
                    "Group " + i + " = " + m.group(i)
                );
            }
        }
    }
}
 