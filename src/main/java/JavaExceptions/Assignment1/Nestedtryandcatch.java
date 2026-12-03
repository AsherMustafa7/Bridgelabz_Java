package JavaExceptions.Assignment1;

/*
Write a Java program to demonstrate nested try-catch blocks for handling array indexing and division exceptions separately.

Hint =>
1. Define an integer array, an index, and a divisor.
2. Use an outer try block to retrieve the array element and catch ArrayIndexOutOfBoundsException.
3. Use an inner try block to divide the retrieved value by the divisor and catch ArithmeticException.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Main class demonstrating nested try-catch blocks
public class Nestedtryandcatch {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize an integer array with sample values
        int[] arr = {20, 40, 60};
        // Define the index of the element to access
        int index = 1;
        // Define the divisor for the division operation
        int divisor = 2;

        // Outer try block to guard array element access
        try {
            // Retrieve the value at the specified array index
            int value = arr[index];

            // Inner try block to guard the division operation
            try {
                // Divide the retrieved value by the divisor and print the result
                System.out.println("Result: " + (value / divisor));

            // Inner catch block to handle division by zero
            } catch (ArithmeticException e) {
                // Print division by zero error message
                System.out.println("Cannot divide by zero!");
            }

        // Outer catch block to handle out-of-bounds array index access
        } catch (ArrayIndexOutOfBoundsException e) {
            // Print invalid array index error message
            System.out.println("Invalid array index!");
        }
    }
}
