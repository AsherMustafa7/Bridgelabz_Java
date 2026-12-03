package javaMethord.Level1;/*
8. Write a program to find the smallest and the largest of the 3 numbers.

Hint =>
1. Take user input for 3 numbers
2. Write a single method to find the smallest and largest of the three numbers

public static int[] findSmallestAndLargest(int number1, int number2, int number3)
* Author: Asher Mustafa
* Date: 24-09-2026
*/

// Import Scanner class to read user input
import java.util.Scanner;

// Define the SmallestAndLargest class
public class SmallestAndLargest {
    // Static method to find the smallest and largest of three integers
    public static int[] findSmallestAndLargest(int number1, int number2, int number3) {
        // Find the smallest value among the three numbers using Math.min
        int smallest = Math.min(number1, Math.min(number2, number3));
        // Find the largest value among the three numbers using Math.max
        int largest = Math.max(number1, Math.max(number2, number3));
        // Return the smallest and largest values in an integer array
        return new int[]{smallest, largest};
    }

    // Main method to execute the program
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter the first number
        System.out.print("Enter first number: ");
        // Read the first number as an integer
        int number1 = sc.nextInt();
        // Prompt the user to enter the second number
        System.out.print("Enter second number: ");
        // Read the second number as an integer
        int number2 = sc.nextInt();
        // Prompt the user to enter the third number
        System.out.print("Enter third number: ");
        // Read the third number as an integer
        int number3 = sc.nextInt();

        // Call the method to find the smallest and largest numbers
        int[] result = findSmallestAndLargest(number1, number2, number3);

        // Display the smallest number stored at index 0
        System.out.println("Smallest number: " + result[0]);
        // Display the largest number stored at index 1
        System.out.println("Largest number: " + result[1]);

        // Close the Scanner to release input resources
        sc.close();
    }
}
