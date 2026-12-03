/*
 * Problem Statement: Check whether one set is a subset of another set.
 * Hint => Compare the sizes of both sets and use the Set.containsAll() method
 * to verify if all elements of the smaller set exist in the larger set.
 *
 * Author: Asher Mustafa
 * Date: 14-10-2026
 */
package JavaCollections.SetInterface;

import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;

// Class to check if one Set is a subset of another Set
public class FindSubset {
    // Main method to test the subset relationship between two sets
    public static void main(String[] args) {
        // Initialize two HashSet instances with sample integers
        Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(2, 3));
        // Check if the smaller set is completely contained within the larger set
        if(set1.size()<=set2.size())
        {
            // Print whether set2 contains all elements of set1
            System.out.println(set2.containsAll(set1));
        }
        else
        {
            // Print whether set1 contains all elements of set2
            System.out.println(set1.containsAll(set2));
        }
        // boolean result = set1.containsAll(set2) || set2.containsAll(set1);

        // System.out.println(result);
    }
}