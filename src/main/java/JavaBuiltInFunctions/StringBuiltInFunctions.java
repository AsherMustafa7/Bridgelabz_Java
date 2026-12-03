package JavaBuiltInFunctions;
/*
2. Write a Java program to demonstrate Java's built-in String functions including length, charAt, substring, indexOf, toUpperCase, toLowerCase, trim, replace, split, contains, and equalsIgnoreCase.

Hint =>
1. Create a sample string with leading and trailing spaces so trimming and inspection can be demonstrated.
2. Use trim, length, charAt, substring, and indexOf to inspect and extract parts of the string.
3. Use toUpperCase, toLowerCase, and replace to transform the string content.
4. Use contains and equalsIgnoreCase to perform searching and case-insensitive comparison.
5. Use split to break the string into individual words and print every result.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

public class StringBuiltInFunctions {
    public static void main(String[] args) {
        // Initialize a sample string with leading and trailing whitespace.
        String rawText = "   Java Built-In String Functions   ";

        // Remove leading and trailing spaces using trim().
        String trimmedText = rawText.trim();

        // Find the total number of characters in the trimmed string using length().
        int textLength = trimmedText.length();

        // Access the character at index 5 using charAt().
        char charAtIndex5 = trimmedText.charAt(5);

        // Extract a portion of the string from index 5 to 13 using substring().
        String extractedSub = trimmedText.substring(5, 13);

        // Find the starting index of the word "String" using indexOf().
        int wordIndex = trimmedText.indexOf("String");

        // Convert all characters in the string to uppercase using toUpperCase().
        String upperText = trimmedText.toUpperCase();

        // Convert all characters in the string to lowercase using toLowerCase().
        String lowerText = trimmedText.toLowerCase();

        // Replace occurrences of "Functions" with "Methods" using replace().
        String replacedText = trimmedText.replace("Functions", "Methods");

        // Check whether the string contains the word "Built-In" using contains().
        boolean hasBuiltIn = trimmedText.contains("Built-In");

        // Compare two strings while ignoring letter case using equalsIgnoreCase().
        boolean isEqualIgnoreCase = trimmedText.equalsIgnoreCase("java built-in string functions");

        // Split the trimmed string into an array of words separated by spaces using split().
        String[] words = trimmedText.split(" ");

        // Display all String operation results.
        System.out.println("=== Java String Built-In Functions ===");
        System.out.println("Original String: \"" + rawText + "\"");
        System.out.println("trim(): \"" + trimmedText + "\"");
        System.out.println("length(): " + textLength);
        System.out.println("charAt(5): '" + charAtIndex5 + "'");
        System.out.println("substring(5, 13): \"" + extractedSub + "\"");
        System.out.println("indexOf(\"String\"): " + wordIndex);
        System.out.println("toUpperCase(): \"" + upperText + "\"");
        System.out.println("toLowerCase(): \"" + lowerText + "\"");
        System.out.println("replace(\"Functions\", \"Methods\"): \"" + replacedText + "\"");
        System.out.println("contains(\"Built-In\"): " + hasBuiltIn);
        System.out.println("equalsIgnoreCase(\"java built-in string functions\"): " + isEqualIgnoreCase);

        // Iterate over the split words array and print each token.
        System.out.println("split(\" \"):");
        for (int i = 0; i < words.length; i++) {
            System.out.println("  Word[" + i + "]: " + words[i]);
        }
    }
}
