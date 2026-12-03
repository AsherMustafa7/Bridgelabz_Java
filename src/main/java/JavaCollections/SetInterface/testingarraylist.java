/*
 * Problem Statement: Demonstrate a raw (non-generic) ArrayList storing heterogeneous
 * elements and retrieving them with explicit type casting.
 * Hint => Create a raw ArrayList, add Integer and String values, retrieve elements as
 * Object or cast to String, and print the list contents.
 *
 * Author: Asher Mustafa
 * Date: 19-10-2026
 */
package JavaCollections.SetInterface;
import java.util.*;
// Class demonstrating raw ArrayList behavior without generics
public class testingarraylist
{
    // Main method to test heterogeneous storage and casting in a raw ArrayList
    public static void main(String[] args)
    {
        // Create a raw ArrayList capable of storing any Object type
        ArrayList marks = new ArrayList();

        // Add integer marks and a string value to the raw list
        marks.add(90);
        marks.add(85);
        marks.add(95);
        marks.add("Asher");
        // Retrieve the first element as an Object reference
        Object o = marks.get(0);
        // Retrieve the fourth element and explicitly cast it to String
        String str= (String) marks.get(3);
        // Print all elements stored in the ArrayList
        System.out.println(marks);

    }

}
