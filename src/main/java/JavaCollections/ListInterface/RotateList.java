
/*
 * Question: Rotate the elements of a list by a given number of positions.
 *
 * Hint => Store the first k elements in a temporary list, shift the
 * remaining elements to the left, and place the saved elements at the end.
 *
 * Example:
 * Input: [10, 20, 30, 40, 50], rotate by 2
 * Output: [30, 40, 50, 10, 20]
 *
 * Author: Asher Mustafa
 * Date: 13-10-2026
 */

package JavaCollections.ListInterface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Class to left-rotate elements of a List by k positions
public class RotateList {

    // Main method to perform list rotation
    public static void main(String[] args) {

        // Initialize the input list of integers
        List<Integer> list = new ArrayList<>(
            Arrays.asList(10, 20, 30, 40, 50)
        );

        // Define number of positions to rotate
        int k = 2;

        // Create temporary list to hold the first k elements
        List<Integer> temp = new ArrayList<>();

        // Save the first k elements into the temporary list
        for (int i = 0; i < k; i++) {
            temp.add(list.get(i));
        }

        // Shift remaining elements left by k positions
        for (int i = k; i < list.size(); i++) {
            list.set(i - k, list.get(i));
        }

        // Place the saved k elements at the end of the list
        for (int i = 0; i < k; i++) {
            list.set(list.size() - k + i, temp.get(i));
        }

        // Print the rotated list
        System.out.println(list);
    }
}
