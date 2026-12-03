package javaMethord.Level1;/*
3. Create a program to find the maximum number of handshakes among N number of students.

Hint =>
1. Get integer input for numberOfStudents variable.
2. Use the combination = (n * (n - 1)) / 2 formula to calculate the maximum number of possible handshakes.
3. Display the number of possible handshakes.
* Author: Asher Mustafa
* Date: 24-09-2026
*/

// Import Scanner class to read user input
import java.util.Scanner;

// Define the MaximumHandshakesDisplay class
public class MaximumHandshakesDisplay {
    // Method to calculate the number of possible handshakes among students
    public int calculateHandshakes(int numberOfStudents) {
        // Use the combination formula n * (n - 1) / 2 and return the result
        return (numberOfStudents * (numberOfStudents - 1)) / 2;
    }

    // Main method to execute the program
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner sc = new Scanner(System.in);
        // Create an instance of MaximumHandshakesDisplay
        MaximumHandshakesDisplay handshakes = new MaximumHandshakesDisplay();

        // Prompt the user to enter the number of students
        System.out.print("Enter number of students: ");
        // Read the number of students as an integer
        int numberOfStudents = sc.nextInt();

        // Calculate the total number of possible handshakes
        int handshakesCount = handshakes.calculateHandshakes(numberOfStudents);
        // Print the number of possible handshakes
        System.out.println("Number of possible handshakes: " + handshakesCount);

        // Close the Scanner to release input resources
        sc.close();
    }
}
