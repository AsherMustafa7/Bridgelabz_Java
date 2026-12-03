package javaMethord.Level1;
/*
5. Write a program to check whether a number is positive, negative, or zero.

Hint => Get integer input from the user. Write a Method to return -1 for negative number, 1 for positive number and 0 if number is zero
* Author: Asher Mustafa
* Date: 24-09-2026
*/

import java.util.Scanner;

public class CheckNumberSign {
    // Method to return 1 for positive, -1 for negative, and 0 for zero
    public int checkNumberSign(int number) {
        // Check if the number is positive
        if (number > 0) {
            return 1;
        // Check if the number is negative
        } else if (number < 0) {
            return -1;
        }
        // Return 0 when the number is zero
        return 0;
    }

    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner sc = new Scanner(System.in);
        // Create an instance of CheckNumberSign to invoke the instance method
        CheckNumberSign numberSign = new CheckNumberSign();

        // Prompt user to enter an integer
        System.out.print("Enter a number: ");
        // Read the integer input
        int number = sc.nextInt();

        // Call checkNumberSign method to determine the sign of the number
        int result = numberSign.checkNumberSign(number);

        // Display the result based on the returned sign value
        if (result == 1) {
            System.out.println("The number is positive.");
        } else if (result == -1) {
            System.out.println("The number is negative.");
        } else {
            System.out.println("The number is zero.");
        }

        // Close the Scanner resource
        sc.close();
    }
}
