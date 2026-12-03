package JavaGenerics.SometestingClasses.GenericMethord.GenericMethord2;

/*
 * Problem Statement: Demonstrate a static generic method capable of printing arrays of different reference types without instantiating the class.
 * Hint => Define a static generic method public static <T> void printarray(T[] arr) and invoke it directly from main with String[] and Integer[] arrays.
 * Author: Asher Mustafa
 * Date: 19-10-2026
 */

// Class demonstrating a static generic method
public class GenericMethordtestStatic1
{
    // Main entry point of the program
    public static void main(String [] args)
    {

        // Initialize a String array
        String[] str={"Asher", "Is", "Amazing"};
        // Initialize an Integer array
        Integer[] ar= {1,2,3,4};
        // Call the static generic method directly with the String array
        printarray(str);
        // Call the static generic method directly with the Integer array
        printarray(ar);
    }
    // Static generic method to print all elements of any reference-type array
    public static <T> void printarray(T[] arr)
    {
        // Iterate over each element in the generic array
        for(T element:arr)
        {
            // Print the current element followed by a space
            System.out.print(element+" ");
        }
        // Print a newline after outputting all array elements
        System.out.println();
    }
}