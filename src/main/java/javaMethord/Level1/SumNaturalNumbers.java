package javaMethord.Level1;/*
7. Write a program to find the sum of n natural numbers using loop

Hint => Get integer input from the user. Write a Method to find the sum of n natural numbers using loop
* Author: Asher Mustafa
* Date: 24-09-2026
*/

// Import Scanner class to read user input
import java.util.Scanner;

// Define the SumNaturalNumbers class
public class SumNaturalNumbers {
    // Method to calculate the sum of the first n natural numbers using a loop
    public int calculateNaturalNumberSum(int number) {
        // Initialize accumulator variable to store the running sum
        int sum = 0;

        // Loop from 1 through the given number
        for (int i = 1; i <= number; i++) {
            // Add the current natural number to the sum
            sum += i;
        }

        // Return the computed total sum
        return sum;
    }

    // Main method to execute the program
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner sc = new Scanner(System.in);
        // Create an instance of SumNaturalNumbers
        SumNaturalNumbers naturalNumbers = new SumNaturalNumbers();

        // Prompt the user to enter a value for n
        System.out.print("Enter n: ");
        // Read n as an integer
        int number = sc.nextInt();

        // Call the method to compute the sum of the first n natural numbers
        int sum = naturalNumbers.calculateNaturalNumberSum(number);
        // Display the resulting sum
        System.out.println("Sum of first " + number + " natural numbers: " + sum);

        // Close the Scanner to release input resources
        sc.close();
    }
}
