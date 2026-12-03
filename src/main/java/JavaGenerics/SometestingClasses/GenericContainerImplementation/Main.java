package JavaGenerics.SometestingClasses.GenericContainerImplementation;

/*
 * Problem Statement: Demonstrate using the generic Container interface and GenericContainer class individually and within a generic List.
 * Hint => Instantiate GenericContainer<String>, update and print its value, then store multiple Container<String> instances in an ArrayList and iterate over them.
 * Author: Asher Mustafa
 * Date: 19-10-2026
 */

// Import ArrayList for creating a resizable list of containers
import java.util.ArrayList;
// Import List interface for referencing the container collection
import java.util.List;

// Driver class demonstrating GenericContainer usage
public class Main {
    // Main entry point of the program
    public static void main(String[] args) {
        // Create a String container using the Container interface reference
        Container<String> c1= new GenericContainer<>("Asher Mustafa 1");
        // Update the value stored inside container c1
        c1.added("Asher Mustafa");
        // Retrieve and print the updated value from c1
        System.out.println(c1.get());
        // Create a list capable of holding Container<String> objects
        List<Container<String>> ls= new ArrayList<Container<String>>();
        // the objects that I will add to this
        
        // Add the first GenericContainer instance to the list
        ls.add(new GenericContainer<>("hello World 1"));
        // Add the second GenericContainer instance to the list
        ls.add(new GenericContainer<>("hello World 2"));
        // Add the third GenericContainer instance to the list
        ls.add(new GenericContainer<>("hello World 3"));
        // Iterate through each Container<String> in the list
        for(Container<String> vals: ls)
            {
                // Retrieve and print the string stored in the current container
                System.out.println(vals.get());
            }
        }
}
