package JavaExceptions.Assignment1;

/*
Write a Java program to demonstrate handling multiple exceptions using multiple catch blocks when accessing an array element.

Hint =>
1. Initialize an integer array and an index variable.
2. Access the array element at the given index inside a try block.
3. Provide separate catch blocks for ArrayIndexOutOfBoundsException and NullPointerException.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Main class demonstrating multiple catch blocks
public class MultipleCatchBlock {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize an array of integers
        int[] arr = {10, 20, 30, 40};
        // Specify the index to access
        int index = 2;

        // Attempt to access and display the element at the specified index
        try {
            // Print the array value at the given index
            System.out.println("Value at index " + index + ": " + arr[index]);

        // Catch exception if the index is outside valid array bounds
        } catch (ArrayIndexOutOfBoundsException e) {
            // Display an invalid index error message
            System.out.println("Invalid index!");

        // Catch exception if the array reference is null
        } catch (NullPointerException e) {
            // Display an uninitialized array error message
            System.out.println("Array is not initialized!");
        }
    }
}
