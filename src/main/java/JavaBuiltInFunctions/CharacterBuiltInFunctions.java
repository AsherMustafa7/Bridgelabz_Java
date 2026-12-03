package JavaBuiltInFunctions;
/*
5. Write a Java program to demonstrate Java's built-in Character functions including isLetter, isDigit, isWhitespace, isUpperCase, isLowerCase, toUpperCase, and toLowerCase by analyzing an input string.

Hint =>
1. Provide a sample string (or accept a command-line argument if passed) containing uppercase letters, lowercase letters, digits, whitespace, and punctuation.
2. Loop through every character of the string and classify it using Character.isLetter, Character.isDigit, Character.isWhitespace, Character.isUpperCase, and Character.isLowerCase.
3. Build a case-toggled version of the string using Character.toUpperCase and Character.toLowerCase.
4. Display the counts for each character category along with the case-toggled output string.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

public class CharacterBuiltInFunctions {
    public static void main(String[] args) {
        // Use the first command-line argument if provided; otherwise use a default sample string.
        String inputText = (args.length > 0) ? args[0] : "Java 2026: Built-In Functions!";

        // Initialize counters for each character category.
        int letterCount = 0;
        int digitCount = 0;
        int whitespaceCount = 0;
        int uppercaseCount = 0;
        int lowercaseCount = 0;
        int specialCharCount = 0;

        // Create a StringBuilder to store the case-toggled version of the input string.
        StringBuilder toggledText = new StringBuilder();

        // Traverse every character in the input string.
        for (int i = 0; i < inputText.length(); i++) {
            // Retrieve the current character at index i.
            char ch = inputText.charAt(i);

            // Check whether the character is a letter using Character.isLetter().
            if (Character.isLetter(ch)) {
                letterCount++;

                // Check whether the letter is uppercase using Character.isUpperCase().
                if (Character.isUpperCase(ch)) {
                    uppercaseCount++;
                    // Convert uppercase letter to lowercase using Character.toLowerCase().
                    toggledText.append(Character.toLowerCase(ch));
                } else if (Character.isLowerCase(ch)) {
                    // Track lowercase letter using Character.isLowerCase().
                    lowercaseCount++;
                    // Convert lowercase letter to uppercase using Character.toUpperCase().
                    toggledText.append(Character.toUpperCase(ch));
                } else {
                    // Keep any other Unicode letter unchanged.
                    toggledText.append(ch);
                }
            } else if (Character.isDigit(ch)) {
                // Check whether the character is a numeric digit using Character.isDigit().
                digitCount++;
                toggledText.append(ch);
            } else if (Character.isWhitespace(ch)) {
                // Check whether the character is whitespace using Character.isWhitespace().
                whitespaceCount++;
                toggledText.append(ch);
            } else {
                // Count punctuation and symbols that are not letters, digits, or whitespace.
                specialCharCount++;
                toggledText.append(ch);
            }
        }

        // Display the complete character analysis and case-toggled string.
        System.out.println("=== Java Character Built-In Functions ===");
        System.out.println("Input String: \"" + inputText + "\"");
        System.out.println("Total Characters: " + inputText.length());
        System.out.println("Letters (isLetter): " + letterCount);
        System.out.println("  Uppercase (isUpperCase): " + uppercaseCount);
        System.out.println("  Lowercase (isLowerCase): " + lowercaseCount);
        System.out.println("Digits (isDigit): " + digitCount);
        System.out.println("Whitespace (isWhitespace): " + whitespaceCount);
        System.out.println("Special Characters: " + specialCharCount);
        System.out.println("Case-Toggled String (toUpperCase / toLowerCase): \"" + toggledText + "\"");
    }
}
