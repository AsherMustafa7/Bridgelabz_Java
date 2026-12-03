package JavaGenerics.SometestingClasses.GenericMethord.GenericWildcards.GenericWildcardtest2;

/*
1. Write a Java program to copy elements from one generic ArrayList to another using a generic method
and illustrate why a type parameter <T> is preferred over unbounded wildcards when reading and writing between two lists.

Hint =>
1. Create a source ArrayList initialized with integer values and an empty target ArrayList.
2. Write a generic static method copy(ArrayList<T> source, ArrayList<T> target) so both lists share the exact same type T.
3. Iterate over the source list and add each element to the target list.
4. Print the target list in main to verify the copied elements.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

// Import ArrayList for list creation
import java.util.ArrayList;
// Import Arrays utility class for initializing the source list
import java.util.Arrays;
// Define the class demonstrating generic list copying
public class GenericWildCardtest2 
{
    // Main method serving as the program entry point
    public static void main(String[] args) 
    {
        // Create and initialize the source ArrayList with integers 1 through 5
        ArrayList<Integer> ls= new ArrayList<>(Arrays.asList(1,2,3,4,5));
        // Create an empty target ArrayList of Integers
        ArrayList<Integer> ls2= new ArrayList<>();
        // Copy all elements from the source list to the target list
        copy(ls,ls2);
        // Print the contents of the target list
        System.out.println(ls2);
    }
    // Generic static method to copy elements between two lists of the same type T
    public static <T> void copy(ArrayList<T> source, ArrayList<T> target) 
    
    {
        // Iterate over each element of type T in the source list
        for(T element:source)
        {
            // Append the element to the target list
            target.add(element);
        }
    }
    // we were only able to cppy form the souse to the target cause of them were of type T and we knew exactally that
    // but if i would have written this wildcard like this
    // public static void copy(ArrayList<?> source, ArrayList<?> target)
    // {
    //     for(Object element:source)
    //     {
    //         target.add(element); 
                // this is an error cause both the source and target can we of diffferent types
    //     }
    // }
}

