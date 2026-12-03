package JavaGenerics.SometestingClasses.GenericContainerImplementation;

/*
 * Problem Statement: Define a generic Container interface supporting adding and retrieving an item of type T.
 * Hint => Parameterize the interface with <T> and declare abstract methods added(T item) and get().
 * Author: Asher Mustafa
 * Date: 19-10-2026
 */

// Generic interface representing a single-item container
public interface Container<T>
{
    // Store or update an item of type T in the container
    void added(T item);
    // Retrieve the stored item of type T from the container
    T get();
}
