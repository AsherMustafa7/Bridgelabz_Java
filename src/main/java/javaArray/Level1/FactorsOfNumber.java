package javaArray.Level1;/*
7. Create a program to find the factors of a number taken as user input, store the factors in an array, and display the factors.

Hint =>
1. Take the input for a number.
2. Find the factors of the number and save them in an array. For this create integer variable maxFactor and initialize
to 10, factors array of size maxFactor and index variable to reflect the index of the array.
3. To find factors loop through the numbers from 1 to the number, find the factors, and add them to the array element
by incrementing the index. If the index is equal to maxIndex, then need factors array to store more elements.
4. To store more elements, reset the maxIndex to twice its size, use the temp array to store the elements from the factors
array, and eventually assign the factors array to the temp array.
5. Finally, Display the factors of the number

* Author: Asher Mustafa
* Date: 23-09-2026
*/
import java.util.Scanner;

public class FactorsOfNumber {
    public static void main(String[] args) {
        // Create Scanner object to read input from user
        Scanner sc = new Scanner(System.in);

        // Prompt user to enter a number
        System.out.print("Enter a number: ");
        // Read the integer input
        int number = sc.nextInt();

        // Set initial capacity for the factors array
        int maxFactor = 10;
        // Create an array to store the factors of the number
        int[] factors = new int[maxFactor];
        // Track the current number of factors stored
        int index = 0;  

        // Iterate from 1 up to the given number to find all factors
        for (int i = 1; i <= number; i++) {
            // Check if i divides number evenly
            if (number % i == 0) {
                // Resize the array if it has reached current capacity
                if (index == maxFactor) {
                    // Double the maximum capacity
                    maxFactor = maxFactor * 2;

                    // Create a larger temporary array
                    int[] temp = new int[maxFactor];

                    // Copy existing factors into the temporary array
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }

                    // Reassign factors reference to the resized array
                    factors = temp;
                }

                // Store the found factor at the current index
                factors[index] = i;
                // Increment index for the next factor
                index++;
            }
        }

        // Display label for the factors output
        System.out.print("Factors of " + number + ": ");
        // Loop through stored factors and print each one
        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }

        // Close the Scanner resource
        sc.close();
    }
}
