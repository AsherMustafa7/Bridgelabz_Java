package JavaGenerics.SometestingClasses.PairImplementationList;

/*
1. Write a generic Java class Pair<K, V> to store and manage a key-value pair of arbitrary types.

Hint =>
1. Declare generic type parameters K for key and V for value.
2. Provide private fields key and value along with default and parameterized constructors.
3. Provide getter methods getKey() and getValue(), and a put(K key, V value) method to update both fields.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

// Import java.util package utilities
import java.util.*;
// Define a generic Pair class with key type K and value type V
public class Pair<K,V>
{
    // Private field to hold the key of type K
    private K key;
    // Private field to hold the value of type V
    private V value;
    // Default no-argument constructor
    public Pair()
    {
       
    }
    // Parameterized constructor to initialize key and value
    public Pair(K key, V value)
    {
        // Set the instance key field
        this.key = key;
        // Set the instance value field
        this.value = value;
    }
    // Return the stored key
    public K getKey()
    {
        // Return key value
        return key;
    }
    // Return the stored value
    public V getValue()
    {
        // Return value field
        return value;
    }
    // Update both the key and value fields
    public void put(K key, V value)
    {
        // Assign the new key
        this.key = key;
        // Assign the new value
        this.value = value;
    }
}