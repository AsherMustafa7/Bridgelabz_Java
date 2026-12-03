/*
 * Question: Given two sets, compute their union and intersection.
 * Hint => Use addAll() to find the union and retainAll() to find
 * the intersection of two sets.
 * Example:
 * Set1: {1, 2, 3}
 * Set2: {3, 4, 5}
 * Union: {1, 2, 3, 4, 5}
 * Intersection: {3}
 *
 * Author: Asher Mustafa
 * Date: 13-10-2026
 */
package JavaCollections.SetInterface;
import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;
// Class to compute the union and intersection of two Sets
public class UnionIntersection {
    // Main method to demonstrate union and intersection operations
    public static void main(String[] args)
    {
        // Initialize two HashSet instances with sample integers
        Set<Integer> set1=new HashSet<>(Arrays.asList(1,2,3,4,5));
        Set<Integer> set2= new HashSet<>(Arrays.asList(4,5,6,7,8));
        // Compute the union of both sets using addAll()
        Set<Integer> union=new HashSet<>(set1);
        union.addAll(set2);
        // Display the union result
        System.out.println("Union: "+union);
        // Compute the intersection of both sets using retainAll()
        Set<Integer> intersection=new HashSet<>(set1);
        intersection.retainAll(set2);
        // Display the intersection result
        System.out.println("Intersection: "+intersection);
    }
}
// comparable vs comparator 
// itterable vs iterator
// collection vs collections
// hierarchy of collection framework
// hashset vs treeset vs linkedhashset
// hashmap internal working (Bucket -> LinkedList -> Node -> Entry)
// Legacy Methords 
// why dont we use vector anymore
// why is map different from collection
// what is load factor, capacity, threshold for all the datastructures