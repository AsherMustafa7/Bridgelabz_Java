package javaArray.Level1;/*
9. Write a program FizzBuzz, take a number as user input and if it is a positive integer loop from 0 to the number
and save the number, but for multiples of 3 save "Fizz" instead of the number, for multiples of 5 save "Buzz",
and for multiples of both save "FizzBuzz". Finally, print the array results for each index position in the format
Position 1 = 1, …, Position 3 = Fizz,...

Hint =>
1. Create a String Array to save the results and
2. Finally, loop again to show the results of the array based on the index position

* Author: Asher Mustafa
* Date: 23-09-2026
*/
import java.util.Scanner;

public class FizzBuzzArray {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner sc = new Scanner(System.in);

        // Prompt user to enter a positive integer
        System.out.print("Enter a positive integer: ");
        // Read the integer input
        int number = sc.nextInt();

        // Validate that the entered number is a positive integer
        if (number <= 0) {
            // Print error message for non-positive input
            System.out.println("Error: Please enter a positive integer.");
            // Close the Scanner before exiting
            sc.close();
            // Exit the program early
            return;
        }

        // Create a String array to store FizzBuzz results from 1 to number
        String[] results = new String[number];

        // Loop from 1 to number to populate the FizzBuzz results array
        for (int i = 1; i <= number; i++) {
            // Check if i is divisible by both 3 and 5
            if (i % 3 == 0 && i % 5 == 0) {
                results[i - 1] = "FizzBuzz";
            // Check if i is divisible by 3
            } else if (i % 3 == 0) {
                results[i - 1] = "Fizz";
            // Check if i is divisible by 5
            } else if (i % 5 == 0) {
                results[i - 1] = "Buzz";
            // Otherwise store the number itself as a String
            } else {
                results[i - 1] = String.valueOf(i);
            }
        }

        // Loop through the results array and print each position and value
        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + (i + 1) + " = " + results[i]);
        }

        // Close the Scanner resource
        sc.close();
    }
}
