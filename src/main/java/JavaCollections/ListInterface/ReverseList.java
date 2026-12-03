/*
 * Reverse a List
 * Write a program to reverse the elements of a given List without using built-in reverse methods. Implement it for both ArrayList and LinkedList.
 * Hint => Use two pointers (left starting at 0 and right at size - 1) and swap elements while moving inward until the pointers meet.
 * Example:
 * Input: [1, 2, 3, 4, 5] → Output: [5, 4, 3, 2, 1].
 *
 * Author: Asher Mustafa
 * Date: 13-10-2026
 */
package JavaCollections.ListInterface;

import java.util.*;

// Class to reverse a List manually without built-in reverse methods
public class ReverseList {

    // Method to reverse any List<Integer> in-place using two pointers
    public static void reverseList(List<Integer> list) {
        // Initialize left and right pointers at opposite ends of the list
        int left = 0;
        int right = list.size() - 1;

        // Swap elements until the two pointers cross
        while (left < right) {
            // Store left element temporarily and swap with right element
            int temp = list.get(left);
            list.set(left, list.get(right));
            list.set(right, temp);

            // Move pointers toward the center
            left++;
            right--;
        }
    }

    // Main method to test reversal on both ArrayList and LinkedList
    public static void main(String[] args) {

        // Create and populate an ArrayList
        ArrayList<Integer> arr = new ArrayList<>(
            Arrays.asList(1, 2, 3, 4, 5)
        );

        // Create and populate a LinkedList
        LinkedList<Integer> linked = new LinkedList<>(
            Arrays.asList(1, 2, 3, 4, 5)
        );

        // Reverse both lists in-place
        reverseList(arr);
        reverseList(linked);

        // Print the reversed lists
        System.out.println(arr);
        System.out.println(linked);
    }
}