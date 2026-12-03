package JavaGenerics.SometestingClasses.GenericMethord.GenericMethord1;

/*
 * Problem Statement: Demonstrate an instance generic method capable of printing arrays of different reference types.
 * Hint => Define a generic method <T> void printarray(T[] arr) and call it on an instance with both String[] and Integer[] arrays.
 * Author: Asher Mustafa
 * Date: 19-10-2026
 */

// Class demonstrating an instance-level generic method
public class GenericMethordtest1
{
	// Main entry point of the program
	public static void main(String [] args)
	{
		// Create an instance of GenericMethordtest1 to invoke the non-static generic method
		GenericMethordtest1 t= new GenericMethordtest1();
		// Initialize a String array
		String[] str={"Asher", "Is", "Amazing"};
		// Initialize an Integer array
		Integer[] ar= {1,2,3,4};
		// Call the generic method with the String array
		t.printarray(str);
		// Call the generic method with the Integer array
		t.printarray(ar);
	}
	// Instance generic method to print all elements of any reference-type array
	public <T> void printarray(T[] arr)
	{
		// Loop through each element in the generic array
		for(T element:arr)
		{
			// Print the current element followed by a space
			System.out.print(element+" ");
		}
		// Move to a new line after printing all elements
		System.out.println();
	}
}
