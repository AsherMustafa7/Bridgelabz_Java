package javaArray.Level1;/*
6. Create a program to save odd and even numbers into odd and even arrays between 1 to the number entered by the user.
Finally, print the odd and even numbers array.

Hint =>
1. Get an integer input from the user, assign it to a variable number, and check for Natural Number.
If not a natural number then print an error and exit the program.
2. Create an integer array for even and odd numbers with size = number / 2 + 1.
3. Create index variables for odd and even numbers and initialize them to zero.
4. Using a for loop, iterate from 1 to the number, and in each iteration of the loop, save the odd or even number
into the corresponding array.
5. Finally, print the odd and even numbers array using the odd and even index.

* Author: Asher Mustafa
* Date: 23-09-2026
*/
import java.util.Scanner;

public class OddEvenArrays {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner sc = new Scanner(System.in);

        // Prompt user to enter a natural number
        System.out.print("Enter a natural number: ");
        // Read the integer input
        int number = sc.nextInt();

        // Check if the entered number is a valid natural number (greater than 0)
        if (number <= 0) {
            // Print error message for invalid input
            System.out.println("Error: Please enter a natural number.");
            // Close the Scanner before exiting
            sc.close();
            // Exit the program early
            return;
        }

        // Create array to store odd numbers up to the entered number
        int[] odd = new int[number / 2 + 1];
        // Create array to store even numbers up to the entered number
        int[] even = new int[number / 2 + 1];

        // Initialize index counters for odd and even arrays
        int oddIndex = 0;
        int evenIndex = 0;

        // Loop from 1 to the entered number to separate odd and even numbers
        for (int i = 1; i <= number; i++) {
            // Check if the current number is even
            if (i % 2 == 0) {
                // Store even number and increment even index
                even[evenIndex] = i;
                evenIndex++;
            // Otherwise the current number is odd
            } else {
                // Store odd number and increment odd index
                odd[oddIndex] = i;
                oddIndex++;
            }
        }

        // Print label for odd numbers
        System.out.print("Odd numbers: ");
        // Loop through stored odd numbers and display them
        for (int i = 0; i < oddIndex; i++) {
            System.out.print(odd[i] + " ");
        }

        // Print label for even numbers on a new line
        System.out.print("\nEven numbers: ");
        // Loop through stored even numbers and display them
        for (int i = 0; i < evenIndex; i++) {
            System.out.print(even[i] + " ");
        }

        // Close the Scanner resource
        sc.close();
    }
}
