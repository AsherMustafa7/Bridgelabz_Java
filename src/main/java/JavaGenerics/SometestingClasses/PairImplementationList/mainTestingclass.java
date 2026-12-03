package JavaGenerics.SometestingClasses.PairImplementationList;

/*
1. Write a Java program to test the generic Pair<K, V> class by creating individual Pair objects
and storing multiple Pair<String, Integer> objects in a List.

Hint =>
1. Create a Pair<String, Integer> instance and display its key and value.
2. Create an ArrayList of Pair<String, Integer> and add multiple Pair entries to it.
3. Iterate through the list using an enhanced for-loop and print each pair's key and value.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

// Import ArrayList for concrete list storage
import java.util.ArrayList;
// Import List interface for typing the collection
import java.util.List;

// Define the main driver class to test the Pair class
public class mainTestingclass 
{
    // Main method serving as the program entry point
    public static void main(String []args)
    {
        // Create a single Pair storing String "One" and Integer 1
        Pair<String, Integer> p = new Pair<>("One", 1);
        // Print the key and value of the single Pair
        System.out.println("Key: "+ p.getKey() +" | "+ "Value : "+ p.getValue());
        // Create a List to hold multiple Pair<String, Integer> objects
        List<Pair<String, Integer>> ls = new ArrayList<Pair<String, Integer>>();
        // Add a new Pair ("Two", 2) to the list
        ls.add(new Pair<>("Two", 2));
        // Add a new Pair ("Three", 3) to the list
        ls.add(new Pair<>("Three", 3));
        // Iterate over each Pair in the list
        for (Pair<String, Integer> pair : ls) {
            // Print the key and value of the current Pair
            System.out.println("Key: "+ pair.getKey() +" | "+ "Value : "+ pair.getValue());
        }
    }
}
