package javaArray.Level1;/*
4. Create a program to find the multiplication table of a number entered by the user from 6 to 9 and display the result.

Hint =>
1. Take integer input and store it in the variable number as well as define an integer array
to store the multiplication result in the variable multiplicationResult.
2. Using a for loop, find the multiplication table of numbers from 6 to 9 and save the result in the array.
3. Finally, display the result from the array in the format number * i = ___

* Author: Asher Mustafa
* Date: 23-09-2026
*/
import java.util.Scanner;

public class MultiplicationTable6To9 {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner sc = new Scanner(System.in);

        // Prompt user to enter a number
        System.out.print("Enter a number: ");
        // Read the integer input
        int number = sc.nextInt();
        // Create an array to store multiplication results for multipliers 6 to 9
        int[] multiplicationResult = new int[4];

        // Loop from 6 to 9 and store each multiplication result in the array
        for (int i = 6; i <= 9; i++) {
            multiplicationResult[i - 6] = number * i;
        }

        // Loop from 6 to 9 and display each stored multiplication result
        for (int i = 6; i <= 9; i++) {
            System.out.println(number + " * " + i + " = " + multiplicationResult[i - 6]);
        }

        // Close the Scanner resource
        sc.close();
    }
}
