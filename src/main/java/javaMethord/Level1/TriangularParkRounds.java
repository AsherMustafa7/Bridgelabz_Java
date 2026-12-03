package javaMethord.Level1;/*
4. An athlete runs in a triangular park with sides provided as input by the user in meters. If the athlete wants to complete a 5 km run, then how many rounds must the athlete complete

Hint =>
1. Take user input for 3 sides of a triangle
2. The perimeter of a triangle is the addition of all sides and rounds is distance/perimeter
3. Write a Method to compute the number of rounds user needs to do to complete 5km run
* Author: Asher Mustafa
* Date: 24-09-2026
*/

// Import Scanner class to read user input
import java.util.Scanner;

// Define the TriangularParkRounds class
public class TriangularParkRounds {
    // Method to compute the number of rounds needed to cover a given distance in kilometers
    public double calculateRounds(double side1, double side2, double side3, double distanceInKm) {
        // Calculate the perimeter of the triangular park in meters
        double perimeter = side1 + side2 + side3;
        // Convert the target distance from kilometers to meters
        double distanceInMeters = distanceInKm * 1000;
        // Divide total distance by perimeter to get the number of rounds
        return distanceInMeters / perimeter;
    }

    // Main method to execute the program
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner sc = new Scanner(System.in);
        // Create an instance of TriangularParkRounds
        TriangularParkRounds parkRounds = new TriangularParkRounds();

        // Prompt the user to enter the length of the first side in meters
        System.out.print("Enter side 1 in meters: ");
        // Read the first side length as a double
        double side1 = sc.nextDouble();
        // Prompt the user to enter the length of the second side in meters
        System.out.print("Enter side 2 in meters: ");
        // Read the second side length as a double
        double side2 = sc.nextDouble();
        // Prompt the user to enter the length of the third side in meters
        System.out.print("Enter side 3 in meters: ");
        // Read the third side length as a double
        double side3 = sc.nextDouble();

        // Calculate the number of rounds needed for a 5 km run
        double rounds = parkRounds.calculateRounds(side1, side2, side3, 5);
        // Display the required number of rounds
        System.out.println("Number of rounds required: " + rounds);

        // Close the Scanner to release input resources
        sc.close();
    }
}
