package javaArray.Level1;/*
1. Write a program to take user input for 5 numbers and check whether a number is positive,
negative, or zero. Further for positive numbers check if the number is even or odd. Finally
compare the first and last elements of the array and display if they equal, greater or less

Hint =>
1. Define an integer array of 5 elements and get user input to store in the array.
2. Loop through the array using the length. If the number is positive, check for even or odd
numbers and print accordingly.
3. If the number is negative, print negative. Else if the number is zero, print zero.
4. Finally compare the first and last element of the array and display if they equal, greater or less

* Author: Asher Mustafa
* Date: 23-09-2026
*/
import java.util.Scanner;

public class PositiveNegativeZero {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner sc = new Scanner(System.in);
        // Create an integer array to store 5 numbers
        int[] numbers = new int[5];

        // Loop to read 5 numbers from the user into the array
        for (int i = 0; i < numbers.length; i++) {
            // Prompt user for each number
            System.out.print("Enter number " + (i + 1) + ": ");
            // Store the input integer in the array
            numbers[i] = sc.nextInt();
        }

        // Loop through each number to check sign and parity
        for (int i = 0; i < numbers.length; i++) {
            // Check if the number is positive
            if (numbers[i] > 0) {
                // Check if the positive number is even
                if (numbers[i] % 2 == 0) {
                    System.out.println(numbers[i] + " is positive and even.");
                // Otherwise the positive number is odd
                } else {
                    System.out.println(numbers[i] + " is positive and odd.");
                }
            // Check if the number is negative
            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is negative.");
            // Otherwise the number is zero
            } else {
                System.out.println(numbers[i] + " is zero.");
            }
        }

        // Compare the first and last elements of the array
        if (numbers[0] == numbers[numbers.length - 1]) {
            // First and last elements are equal
            System.out.println("First and last elements are equal.");
        } else if (numbers[0] > numbers[numbers.length - 1]) {
            // First element is greater than last element
            System.out.println("First element is greater than the last element.");
        } else {
            // First element is less than last element
            System.out.println("First element is less than the last element.");
        }

        // Close the Scanner resource
        sc.close();
    }
}
