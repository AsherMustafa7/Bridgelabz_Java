package JavaGenerics.SometestingClasses.OnlyStringContinerImplementation;

/*
1. Write a generic Java interface Container<T> that defines basic operations to store and retrieve a single item of type T.

Hint =>
1. Declare the generic interface Container<T> with a type parameter T.
2. Define an abstract add(T item) method to store an element.
3. Define an abstract get() method returning type T to retrieve the stored element.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

// Define a generic Container interface parameterized by type T
public interface Container<T>
{
    // Abstract method to store an item of type T in the container
    void add(T item);
    // Abstract method to retrieve the stored item of type T
    T get();
}
