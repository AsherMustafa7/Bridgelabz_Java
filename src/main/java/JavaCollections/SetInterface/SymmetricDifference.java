/*
 * Question: Find the symmetric difference of two sets.
 * The symmetric difference contains elements present in either set,
 * but not in both sets.
 * Hint => Find the union and intersection of both sets.
 * Then remove the intersection elements from the union.
 * Example:
 * Set1: {1, 2, 3}
 * Set2: {3, 4, 5}
 * Output: {1, 2, 4, 5}
 *
 * Author: Asher Mustafa
 * Date: 13-10-2026
 */
package JavaCollections.SetInterface;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

// Class to compute the symmetric difference between two Sets
public class SymmetricDifference {
    // Main method to calculate union, intersection, and symmetric difference
    public static void main(String[] args)
    {
        // Initialize two HashSet instances with sample integers
        Set<Integer> set1=new HashSet<>(Arrays.asList(1,2,3,4,5));
        Set<Integer> set2= new HashSet<>(Arrays.asList(4,5,6,7,8));
        // Compute the union of both sets using addAll()
        Set<Integer> union=new HashSet<>(set1);
        union.addAll(set2);
        // Display the union set
        System.out.println("Union: "+union);
        // Compute the intersection of both sets using retainAll()
        Set<Integer> intersection=new HashSet<>(set1);
        intersection.retainAll(set2);
        // Display the intersection set
        System.out.println("Intersection: "+intersection);
        // Subtract the intersection from the union to obtain symmetric difference
        Set<Integer> symmetricDifference=new HashSet<>(union);
        symmetricDifference.removeAll(intersection);
        // Display the symmetric difference set
        System.out.println("Symmetric Difference: "+symmetricDifference);
    }
}
