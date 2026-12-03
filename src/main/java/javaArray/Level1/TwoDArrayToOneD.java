package javaArray.Level1;/*
8. Working with Multi-Dimensional Arrays. Write a Java program to create a 2D Array and Copy the 2D Array into a single dimension array.

Hint =>
1. Take user input for rows and columns, create a 2D array (Matrix), and take the user input.
2. Copy the elements of the matrix to a 1D array. For this create a 1D array of size rows * columns as in int[] array = new int[rows * columns].
3. Define the index variable and Loop through the 2D array. Copy every element of the 2D array into the 1D array and increment the index.
4. Note: For looping through the 2D array, you will need Nested for loop, Outer for loop for rows, and the inner for loops to access each element.

* Author: Asher Mustafa
* Date: 23-09-2026
*/
import java.util.Scanner;

public class TwoDArrayToOneD {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner sc = new Scanner(System.in);

        // Prompt user for the number of rows
        System.out.print("Enter number of rows: ");
        // Read number of rows
        int rows = sc.nextInt();

        // Prompt user for the number of columns
        System.out.print("Enter number of columns: ");
        // Read number of columns
        int columns = sc.nextInt();

        // Create a 2D array (matrix) with the given dimensions
        int[][] matrix = new int[rows][columns];

        // Use nested loops to read each element of the 2D matrix
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                // Prompt user for element at row i and column j
                System.out.print("Enter element [" + i + "][" + j + "]: ");
                // Store input value in the matrix
                matrix[i][j] = sc.nextInt();
            }
        }

        // Create a 1D array large enough to hold all matrix elements
        int[] array = new int[rows * columns];
        // Initialize index tracker for the 1D array
        int index = 0;

        // Copy every element from the 2D matrix into the 1D array
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                // Assign current matrix element to the 1D array
                array[index] = matrix[i][j];
                // Increment 1D array index
                index++;
            }
        }

        // Display label for the 1D array output
        System.out.print("1D array: ");
        // Loop through the 1D array and print each element
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        // Close the Scanner resource
        sc.close();
    }
}
