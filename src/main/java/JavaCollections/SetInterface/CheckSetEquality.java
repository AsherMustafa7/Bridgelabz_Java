/*
 * Question: Compare two sets and determine if they contain the same
 * elements, regardless of order.
 *
 * Hint => Use the equals() method to compare the two sets.
 *
 * Example:
 * Set1: {1, 2, 3}
 * Set2: {3, 2, 1}
 * Output: true
 *
 * Author: Asher Mustafa
 * Date: 13-10-2026
 */
package JavaCollections.SetInterface;
import java.util.HashSet;
import java.util.Set;
// Class to check whether two Sets contain the same elements
public class CheckSetEquality {
    // Main method to compare two HashSet instances
    public static void main(String[] args)
    {
        // Create and populate the first set
        Set<Integer> set1=new HashSet<>();
        set1.add(1);
        set1.add(2);
        set1.add(3);
        // Create and populate the second set with same elements in different order
        Set<Integer> set2=new HashSet<>();
        set2.add(3);
        set2.add(2);
        set2.add(1);
        // Compare both sets for equality and display the result
        System.out.println(set1.equals(set2));
    }
}
