package JavaBuiltInFunctions;
/*
3. Write a Java program to demonstrate Java's built-in StringBuilder functions including append, insert, replace, delete, reverse, capacity, length, and charAt.

Hint =>
1. Initialize a StringBuilder object with a starting string value.
2. Check its initial length and capacity using length() and capacity().
3. Modify the mutable character sequence step-by-step using append, insert, replace, and delete.
4. Retrieve a specific character using charAt().
5. Reverse the entire StringBuilder content using reverse() and print the state after each operation.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

public class StringBuilderBuiltInFunctions {
    public static void main(String[] args) {
        // Initialize a StringBuilder with an initial string value.
        StringBuilder sb = new StringBuilder("Java");

        // Display the initial content, length, and buffer capacity.
        System.out.println("=== Java StringBuilder Built-In Functions ===");
        System.out.println("Initial StringBuilder: \"" + sb + "\"");
        System.out.println("Initial length(): " + sb.length());
        System.out.println("Initial capacity(): " + sb.capacity());

        // Append additional text to the end of the StringBuilder using append().
        sb.append(" Programming");
        System.out.println("After append(\" Programming\"): \"" + sb + "\"");

        // Insert text at index 5 using insert().
        sb.insert(5, "Core ");
        System.out.println("After insert(5, \"Core \"): \"" + sb + "\"");

        // Replace characters from index 5 to 9 ("Core") with "Modern" using replace().
        sb.replace(5, 9, "Modern");
        System.out.println("After replace(5, 9, \"Modern\"): \"" + sb + "\"");

        // Delete characters from index 5 to 12 ("Modern ") using delete().
        sb.delete(5, 12);
        System.out.println("After delete(5, 12): \"" + sb + "\"");

        // Access the character at index 5 using charAt().
        char characterAt5 = sb.charAt(5);
        System.out.println("charAt(5): '" + characterAt5 + "'");

        // Check updated length and capacity after modifications.
        System.out.println("Current length(): " + sb.length());
        System.out.println("Current capacity(): " + sb.capacity());

        // Reverse all characters in the StringBuilder in place using reverse().
        sb.reverse();
        System.out.println("After reverse(): \"" + sb + "\"");
    }
}
