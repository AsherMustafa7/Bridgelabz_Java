package javaMethord.Level1;/*
2. Create a program to find the maximum number of handshakes among N number of students.

Hint =>
1. Get integer input for number of students
2. Use the combination = (n * (n - 1)) / 2 formula to calculate the maximum number of possible handshakes.
3. Write a method to use the combination formulae to calculate the number of handshakes
* Author: Asher Mustafa
* Date: 24-09-2026
*/

// Import Scanner class to read user input
import java.util.Scanner;

// Define the MaximumHandshakes class
public class MaximumHandshakes {
    // Method to calculate the maximum number of handshakes among students
    public int calculateMaximumHandshakes(int numberOfStudents) {
        // Apply the combination formula n * (n - 1) / 2 and return the result
        return (numberOfStudents * (numberOfStudents - 1)) / 2;
    }

    // Main method to execute the program
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner sc = new Scanner(System.in);
        // Create an instance of MaximumHandshakes to call its instance method
        MaximumHandshakes handshakes = new MaximumHandshakes();

        // Prompt the user to enter the number of students
        System.out.print("Enter number of students: ");
        // Read the number of students as an integer
        int numberOfStudents = sc.nextInt();

        // Compute the maximum number of handshakes
        int maximumHandshakes = handshakes.calculateMaximumHandshakes(numberOfStudents);
        // Display the calculated maximum number of handshakes
        System.out.println("Maximum number of handshakes: " + maximumHandshakes);

        // Close the Scanner to release input resources
        sc.close();
    }
}
