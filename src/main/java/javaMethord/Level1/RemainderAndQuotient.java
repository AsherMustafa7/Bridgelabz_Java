package javaMethord.Level1;/*
9. Write a program to take 2 numbers and print their quotient and reminder

Hint =>
1. Take user input as integer
2. Use division operator (/) for quotient and moduli operator (%) for reminder
3. Write Method to find the reminder and the quotient of a number

public static int[] findRemainderAndQuotient(int number, int divisor)
* Author: Asher Mustafa
* Date: 24-09-2026
*/

// Import Scanner class to read user input
import java.util.Scanner;

// Define the RemainderAndQuotient class
public class RemainderAndQuotient {
    // Static method to calculate quotient and remainder of a division
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        // Compute the integer quotient using the division operator
        int quotient = number / divisor;
        // Compute the remainder using the modulus operator
        int remainder = number % divisor;

        // Return both quotient and remainder in an integer array
        return new int[]{quotient, remainder};
    }

    // Main method to execute the program
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter the dividend
        System.out.print("Enter number: ");
        // Read the dividend as an integer
        int number = sc.nextInt();
        // Prompt the user to enter the divisor
        System.out.print("Enter divisor: ");
        // Read the divisor as an integer
        int divisor = sc.nextInt();

        // Call the method to get quotient and remainder
        int[] result = findRemainderAndQuotient(number, divisor);

        // Display the quotient stored at index 0
        System.out.println("Quotient: " + result[0]);
        // Display the remainder stored at index 1
        System.out.println("Remainder: " + result[1]);

        // Close the Scanner to release input resources
        sc.close();
    }
}
