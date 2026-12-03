/*
 * Question: Given a singly linked list (use LinkedList), find the Nth
 * element from the end without calculating its size.
 *
 * Hint => Use two pointers. Move the first pointer N positions ahead.
 * Then move both pointers together until the first reaches the end.
 * The second pointer will point to the required element.
 *
 * Example:
 * Input: [A, B, C, D, E], N = 2
 * Output: D
 *
 * Author: Asher Mustafa
 * Date: 13-10-2026
 */

package JavaCollections.ListInterface;

import java.util.LinkedList;
import java.util.Iterator;

// Class to find the Nth element from the end of a LinkedList
public class NthElementFromEnd {
    // Main method to execute the two-pointer algorithm
    public static void main(String[] args) {
        // Initialize LinkedList to store string elements
        LinkedList<String> list = new LinkedList<>();

        // Add sample elements to the linked list
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");

        // Define position from the end to locate
        int n = 2;

        // Create two iterators pointing to the start of the list
        Iterator<String> first = list.iterator();
        Iterator<String> second = list.iterator();

        // Advance the first iterator by n positions
        for (int i = 0; i < n; i++) {
            // Handle case where n exceeds list length
            if (!first.hasNext()) {
                System.out.println("Invalid N");
                return;
            }
            first.next();
        }

        // Move both iterators together until the first reaches the end
        while (first.hasNext()) {
            first.next();
            second.next();
        }

        // Print the Nth element from the end pointed to by second iterator
        if (second.hasNext()) {
            System.out.println(second.next());
        }
    }
}