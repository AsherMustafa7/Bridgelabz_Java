package JavaGenerics.onlineCompilerClassesStyle.Test3;

/*
1. Write a single-file Java program (online-compiler style) demonstrating method chaining on a generic
GenericContainer<T> whose add(T item) method returns this, allowing fluent insertion into a List.

Hint =>
1. Define a generic interface Container<T> whose add(T item) returns GenericContainer<T> and get() returns T.
2. Implement Container<T> in GenericContainer<T> by storing item and returning this from add().
3. In main, use add() directly on new GenericContainer<String>() instances when adding them to a List, then print all stored values.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

// Import java.util package for List and ArrayList
import java.util.*;

// Define the public main class demonstrating fluent generic container usage
public class Test3 {
    // Main method serving as the program entry point
    public static void main(String[] args) {

        // Create a new GenericContainer<String> referenced through Container<String>
        Container<String> c1 = new GenericContainer<>();
        // Store "Asher Mustafa" in the container
        c1.add("Asher Mustafa");
        // Retrieve and print the value stored in c1
        System.out.println(c1.get());

        // Create a List to hold multiple Container<String> instances
        List<Container<String>> ls = new ArrayList<>();

        // Instantiate a container, populate it via fluent add(), and add it to the list
        ls.add(new GenericContainer<String>().add("Hello world"));
        // Instantiate a second container with "Hello world 2" and add it to the list
        ls.add(new GenericContainer<String>().add("Hello world 2"));
        // Instantiate a third container with "Hello world 3" and add it to the list
        ls.add(new GenericContainer<String>().add("Hello world 3"));

        // Iterate over all containers in the list
        for (Container<String> vals : ls) {
            // Print the value retrieved from each container
            System.out.println(vals.get());
        }
    }
}

// Non-public generic container implementation supporting method chaining
class GenericContainer<T> implements Container<T> {

    // Private field to store the generic item
    private T item;

    // Store the item and return the current GenericContainer instance for chaining
    @Override
    public GenericContainer<T> add(T item) {
        // Assign the passed item to the instance field
        this.item = item;
        // Return the current object reference
        return this;
    }

    // Retrieve and return the stored item
    @Override
    public T get() {
        // Return the stored item
        return item;
    }
}

// Non-public generic interface defining fluent add() and get() operations
interface Container<T> {
    // Method to store an item and return the GenericContainer instance
    GenericContainer<T> add(T item);
    // Method to retrieve the stored item of type T
    T get();
}
