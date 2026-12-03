package JavaGenerics.SometestingClasses.GenericContainerImplementation;

/*
 * Problem Statement: Implement the generic Container<T> interface using a generic class that stores and retrieves an item of type T.
 * Hint => Maintain a private field of type T, initialize it via constructor, and override added(T item) and get().
 * Author: Asher Mustafa
 * Date: 19-10-2026
 */

// Generic class implementing the Container<T> interface
public class GenericContainer<T> implements Container<T>
{
    // Field holding the generic item
    private T item;
    // Constructor to initialize the container with an initial item
    GenericContainer(T item)
    {
        // Assign the initial item to the field
        this.item=item;
    }
    // Instance initializer block
    {

    }
    // Override added to set or update the stored item
    @Override
    public void added(T item) {
        // Assign the new item to the container field
        this.item=item;
    }

    // Override get to return the stored item
    @Override
    public T get() {
        // Return the current item stored in the container
        return item;
    }
}
