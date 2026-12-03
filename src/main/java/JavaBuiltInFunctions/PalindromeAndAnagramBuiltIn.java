package JavaBuiltInFunctions;

/*
3. Write a Java program to check whether strings are palindromes and whether pairs
   of strings are anagrams using built-in String, StringBuilder.reverse(),
   Arrays.sort(), and Arrays.equals() methods.

Hint =>
1. Normalize input strings using String.replaceAll() and String.toLowerCase() to ignore spaces, punctuation, and letter case.
2. Reverse the normalized string with StringBuilder.reverse().toString() and compare using String.equals().
3. Convert normalized candidate strings to char arrays using String.toCharArray().
4. Sort both char arrays using Arrays.sort() and compare them using Arrays.equals() to determine anagrams.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.Arrays;

public class PalindromeAndAnagramBuiltIn {

    // Normalize a string by keeping only alphanumeric characters in lowercase
    public static String normalize(String input) {
        // Remove all non-alphanumeric characters and convert to lowercase
        return input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
    }

    // Check if the given text is a palindrome using StringBuilder.reverse()
    public static boolean isPalindrome(String text) {
        // Clean the input string so punctuation, spaces, and case are ignored
        String cleaned = normalize(text);
        // Reverse the cleaned string using built-in StringBuilder.reverse()
        String reversed = new StringBuilder(cleaned).reverse().toString();
        // Return true if the cleaned string matches its reverse
        return cleaned.equals(reversed);
    }

    // Check if two strings are anagrams using Arrays.sort() and Arrays.equals()
    public static boolean areAnagrams(String first, String second) {
        // Normalize both strings before comparison
        String cleanedFirst = normalize(first);
        String cleanedSecond = normalize(second);

        // Quick length check: anagrams must have the exact same normalized length
        if (cleanedFirst.length() != cleanedSecond.length()) {
            return false;
        }

        // Convert both strings into character arrays
        char[] firstChars = cleanedFirst.toCharArray();
        char[] secondChars = cleanedSecond.toCharArray();

        // Sort both character arrays lexicographically using Arrays.sort()
        Arrays.sort(firstChars);
        Arrays.sort(secondChars);

        // Compare sorted arrays for exact element-by-element equality using Arrays.equals()
        return Arrays.equals(firstChars, secondChars);
    }

    public static void main(String[] args) {
        // Print section header for Palindrome checks
        System.out.println("=== Palindrome Check (String & StringBuilder.reverse) ===");

        // Prepare sample strings to test palindrome detection
        String[] palindromeSamples = {
                "Madam",
                "A man, a plan, a canal: Panama",
                "RaceCar",
                "BridgeLabz Java"
        };

        // Evaluate and print palindrome result for each sample string
        for (String sample : palindromeSamples) {
            boolean result = isPalindrome(sample);
            System.out.println("\"" + sample + "\" -> Palindrome? " + result);
        }

        // Print section header for Anagram checks
        System.out.println("\n=== Anagram Check (Arrays.sort & Arrays.equals) ===");

        // Prepare pairs of strings to test anagram detection
        String[][] anagramPairs = {
                {"Listen", "Silent"},
                {"Dormitory", "Dirty room"},
                {"Astronomer", "Moon starer"},
                {"Java", "Lava"}
        };

        // Evaluate and print anagram result for each pair
        for (String[] pair : anagramPairs) {
            String first = pair[0];
            String second = pair[1];
            boolean result = areAnagrams(first, second);
            System.out.println("\"" + first + "\" & \"" + second + "\" -> Anagrams? " + result);
        }
    }
}
