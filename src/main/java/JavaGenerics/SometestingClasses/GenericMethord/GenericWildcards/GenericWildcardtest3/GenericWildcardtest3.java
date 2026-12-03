package JavaGenerics.SometestingClasses.GenericMethord.GenericWildcards.GenericWildcardtest3;

/*
1. Write a Java program to compute the sum of elements in an ArrayList of numeric values
using a generic method with an upper-bounded type parameter (<T extends Number>).

Hint =>
1. Create an ArrayList of Integer values and add numbers 1 through 5.
2. Define a generic static method sum(ArrayList<T> ls) where T extends Number.
3. Loop through the list and accumulate each element's numeric value into a total.
4. Return and print the computed sum in main.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

// Import ArrayList for storing integer elements
import java.util.ArrayList;
// Define the class demonstrating a bounded generic type parameter method
public class GenericWildcardtest3 
{
    // Main method serving as the program entry point
    public static void main(String[] args) 
    {
        // Create an ArrayList to store Integer values
        ArrayList<Integer> ls= new ArrayList<>();
        // Add integer 1 to the list
        ls.add(1);
        // Add integer 2 to the list
        ls.add(2);
        // Add integer 3 to the list
        ls.add(3);
        // Add integer 4 to the list
        ls.add(4);
        // Add integer 5 to the list
        ls.add(5);
        // Call sum() on the list and print the returned total
        System.out.println(sum(ls));
    }
    // Generic method accepting an ArrayList of any subclass of Number to compute the sum
    public static <T extends Number>  double sum(ArrayList<T> ls)
    {
        // Initialize accumulator variable for the sum
        double total = 0;
        // Iterate through each element as a Number
        for(Number element : ls)
        {
            // Add the integer value of the current element to total
            total += element.intValue();
        }
        // Return the calculated total
        return total;
        // Now look at genericWildcardtest4
    }
}
