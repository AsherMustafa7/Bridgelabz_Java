package JavaGenerics.SometestingClasses.GenericMethord.GenericWildcards.GenericWildcardtest4;

/*
1. Write a Java program to demonstrate upper-bounded (? extends Number) and lower-bounded (? super Integer)
wildcards for summing numeric lists and printing lists of Integer supertypes.

Hint =>
1. Create an ArrayList<Integer> and pass it to sum(ArrayList<? extends Number>) to compute the total.
2. Create an ArrayList<Number> and pass it to print(ArrayList<? super Integer>) to display its elements.
3. Observe how upper-bounded wildcards accept Number subtypes while lower-bounded wildcards accept Integer supertypes.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

// Import ArrayList for creating dynamic lists
import java.util.ArrayList;

// Define the class demonstrating upper and lower bounded wildcards
public class GenericWildcardtest4 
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
        // Compute and print the sum of elements using the upper-bounded wildcard method
        System.out.println(sum(ls));
        // now use the print methord that we have defined with the lower bounded wild card
        // Create an ArrayList of Number (a superclass of Integer)
        ArrayList<Number> ls2= new ArrayList<>();
        // Add 10 to ls2
        ls2.add(10);
        // Add 20 to ls2
        ls2.add(20);
        // Add 30 to ls2
        ls2.add(30);
        // Print elements of ls2 using the lower-bounded wildcard method
        print(ls2);
    }
    // Method accepting an ArrayList of Number or any subclass of Number to sum its values
    public static  double sum(ArrayList<? extends Number> ls)
    {
        // Initialize accumulator variable for the total sum
        double total = 0;
        // Iterate through each element as a Number
        for(Number element : ls)
        {
            // Add the integer value of the current element to total
            total += element.intValue();
        }
        // Return the computed sum
        return total;
        // we have defined a wild card and it will take all the integer, double, float, long, short, byte and all the other classes that extend the Number class
        // we so can provide the reference as Number and use the intValue fnction cause we may get the Number type valuse or below , so we use whatever methord we have

    }
    // Method accepting an ArrayList of Integer or any superclass of Integer to print its elements
    public static void print (ArrayList<? super Integer> ls)
    {
        // Iterate through each element as an Object
        for(Object element:ls)
        {
            // Print the current element followed by a space
            System.out.print(element+" ");
        }
        // this methord can take all the super classes of Integer class like Number, Object and so on
        // can we tqke a double here?
        // no we cannot take a double here cause double is not a super class of Integer class
    }
}
