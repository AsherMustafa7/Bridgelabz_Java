package JavaGenerics.onlineCompilerClassesStyle.Test1;

/*
1. Write a single-file Java program (online-compiler style) with a generic interface Container<T>
and a generic class GenericContainer<T>, and demonstrate storing multiple Container<String> instances in a List.

Hint =>
1. Define a non-public generic interface Container<T> with added(T item) and get() methods.
2. Implement Container<T> in a non-public class GenericContainer<T> with a parameterized constructor.
3. In the public Test1 class, instantiate GenericContainer<String>, update and retrieve values, and iterate through a List of containers.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

// Import java.util package for List and ArrayList
import java.util.*;
// Define the public main class for the single-file example
public class Test1
{
    // Main method serving as the program entry point
    public static void main(String[] args)
    {
        // Create a GenericContainer initialized with "Asher Mustafa 1" referenced via Container<String>
        Container<String> c1= new GenericContainer<>("Asher Mustafa 1");
        // Overwrite the stored value using the added() method
        c1.added("Asher Mustafa");
        // Retrieve and print the stored String from c1
        System.out.println(c1.get());
        // Create a List to hold multiple Container<String> objects
        List<Container<String>> ls= new ArrayList<Container<String>>();
        // the objects that I will add to this
        
        // Add a new GenericContainer holding "hello World 1" to the list
        ls.add(new GenericContainer<>("hello World 1"));
        // Add a new GenericContainer holding "hello World 2" to the list
        ls.add(new GenericContainer<>("hello World 2"));
        // Add a new GenericContainer holding "hello World 3" to the list
        ls.add(new GenericContainer<>("hello World 3"));
        // Iterate through each Container<String> in the list
        for(Container<String> vals: ls)
            {
                // Retrieve and print the item stored in the current container
                System.out.println(vals.get());
            }
            // I will explain few things here, so The first thing is that if always create a folder and then inside that create the one class, and as you can see , we have a Test1, and only that class will be
            // public and contain the main method, and the other classes will be non-public and will be inside the same file
            // we put the Test1 class in the Test1 folder cause its essential when they get compiled , then Test1 and Test2 , for both of the class if you have similar names class then they will be put directly njto the onlinecompilerClassStyel directory.
            // also always put the main class in our cause Test1 at the top cause it has the main function.

            // coming back to the code here, as you can see we are not using the added funcion that we have defined in in the GenericContainer class, and we are using the constructor to add the value.
            // But why did we do that , cause our add returing us anything, for example
            // if we wrote s.add(new GenericContainer<>("hello World 1")); first off all for this we cant have a pramaetrised constructor now , i mean you can but when you use the added funciton that value will be over wridden , so you may need to write something like this 
            // ls.add((new GenericContainer<>("hello World 1")).added("hello World 1")); but this will not work cause the added function is retrning void and the "add" function of the list needs us to put an object of type Container<String> and not void, so we can either change the return type of the added function to GenericContainer<T> and then return this; or we can use the constructor to add the value, and we are using the constructor to add the value here.
            // You will see this code sinppit in the Test3 file that i have created
            // please know we would do this  ls.add(new GenericContainer<String>().add("Hello world 2"));
            // cause the constructor is not prameteised there.
    }       
}
 // Non-public generic class implementing Container<T>
 class GenericContainer<T> implements Container<T>
{
    
    // Private field storing the item of type T
    private T item;
    // Parameterized constructor initializing the container with an item
    GenericContainer(T item)
    {
        // Assign the initial item to the field
        this.item=item;
    }
    // Override added() to update the stored item
    @Override
    public void added(T item) {
        // Store the new item in the field
        this.item=item;
    }

    // Override get() to return the stored item
    @Override
    public T get() {
        // Return the stored item
        return item;
    }
}
 // Non-public generic interface defining container operations
 interface Container<T>
{
    // Method to store an item of type T
    void added(T item);
    // Method to retrieve the stored item of type T
    T get();
}

