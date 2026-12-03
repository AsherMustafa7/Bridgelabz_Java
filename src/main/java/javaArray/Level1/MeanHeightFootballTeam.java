package javaArray.Level1;/*
5. Create a program to find the mean height of players present in a football team.

Hint =>
1. The formula to calculate the mean is: mean = sum of all elements / number of elements.
2. Create a double array named heights of size 11 and get input values from the user.
3. Find the sum of all the elements present in the array.
4. Divide the sum by 11 to find the mean height and print the mean height of the football team.

* Author: Asher Mustafa
* Date: 23-09-2026
*/
import java.util.Scanner;

public class MeanHeightFootballTeam {
    public static void main(String[] args) {
        // Create Scanner object to read player heights from user input
        Scanner sc = new Scanner(System.in);

        // Create an array to store heights of 11 football players
        double[] heights = new double[11];
        // Initialize sum accumulator for player heights
        double sum = 0.0;

        // Loop through the array to read each player's height
        for (int i = 0; i < heights.length; i++) {
            // Prompt user for player's height in centimeters
            System.out.print("Enter height of player " + (i + 1) + " in cm: ");
            // Store the entered height in the array
            heights[i] = sc.nextDouble();
        }

        // Loop through the heights array to calculate the total sum
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        // Calculate the mean height by dividing total sum by number of players
        double mean = sum / heights.length;
        // Print the calculated mean height of the football team
        System.out.println("Mean height of the football team = " + mean + " cm");

        // Close the Scanner resource
        sc.close();
    }
}
