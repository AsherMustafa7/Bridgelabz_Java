package JavaRegex.Intermediateregexandgroups;

/*
Write a Java program to extract structured fields (year and order number) from an order ID string
using regular expression capturing groups.

Hint =>
1. Import java.util.regex.* to access Pattern and Matcher.
2. Compile the regex "ORD-(\\d{4})-(\\d+)" with capturing groups for the year and order number.
3. Use matcher.find() to locate the order ID within the input text.
4. Print group(0) for the full match, group(1) for the year, group(2) for the order number, and start()/end() indices.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

import java.util.regex.*;

public class Groupregex {
    public static void main(String[] args) {
        // Define an input string containing an order ID
        String input = "Order ID: ORD-2026-145";

        // Compile a regex pattern with capturing groups for the 4-digit year and order number
        Pattern p = Pattern.compile("ORD-(\\d{4})-(\\d+)");
        // Create a matcher to search the input string
        Matcher m = p.matcher(input);

        // Search for the pattern and extract each captured group if found
        if (m.find()) {
            // Display the full matched order ID
            System.out.println("Full match: " + m.group(0));
            // Display the first captured group (year)
            System.out.println("Year: " + m.group(1));
            // Display the second captured group (order number)
            System.out.println("Order number: " + m.group(2));
            // Display the start and end indices of the match
            System.out.println("Start: " + m.start());
            System.out.println("End: " + m.end());
        }
    }
}