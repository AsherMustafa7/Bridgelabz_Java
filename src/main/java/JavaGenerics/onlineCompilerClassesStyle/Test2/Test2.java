package JavaGenerics.onlineCompilerClassesStyle.Test2;

/*
1. Write a single-file Java program (online-compiler style) implementing a generic Pair<K, V> class
and storing multiple Pair<String, Integer> objects in an ArrayList.

Hint =>
1. Define a non-public generic class Pair<K, V> with key and value fields, constructors, getters, and a put() method.
2. In the public Test2 class, create a Pair<String, Integer> object and print its key and value.
3. Create a List of Pair<String, Integer>, populate it with pairs, and iterate to display each pair.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

// Import java.util package for List and ArrayList
import java.util.*;  

// Define the public main class for the single-file Pair demo
public class Test2 
{
    // Main method serving as the program entry point
    public static void main(String[] args)
    {
        // Create a Pair holding String "One" and Integer 1
        Pair<String, Integer> p = new Pair<>("One", 1);
        // Print the key and value of pair p
        System.out.println("Key: "+ p.getKey() +" | "+ "Value : "+ p.getValue());
        // Create an ArrayList to store Pair<String, Integer> objects
        List<Pair<String, Integer>> ls = new ArrayList<Pair<String, Integer>>();
        // Add Pair ("Two", 2) to the list
        ls.add(new Pair<>("Two", 2));
        // Add Pair ("Three", 3) to the list
        ls.add(new Pair<>("Three", 3));
        // Iterate through each Pair in the list
        for (Pair<String, Integer> pair : ls) {
            // Print the key and value of the current pair
            System.out.println("Key: "+ pair.getKey() +" | "+ "Value : "+ pair.getValue());
        }
    }
}
// Non-public generic Pair class storing a key of type K and value of type V
class Pair<K,V>
{
    // Private field storing the key
    private K key;
    // Private field storing the value
    private V value;
    // Default no-argument constructor
    public Pair()
    {
       
    }
    // Parameterized constructor initializing key and value
    public Pair(K key, V value)
    {
        // Set the key field
        this.key = key;
        // Set the value field
        this.value = value;
    }
    // Getter method returning the key
    public K getKey()
    {
        // Return the stored key
        return key;
    }
    // Getter method returning the value
    public V getValue()
    {
        // Return the stored value
        return value;
    }
    // Setter method to update both key and value
    public void put(K key, V value)
    {
        // Assign the new key
        this.key = key;
        // Assign the new value
        this.value = value;
    }
}

