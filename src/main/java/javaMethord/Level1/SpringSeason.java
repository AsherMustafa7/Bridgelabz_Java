package javaMethord.Level1;/*
6. Write a program SpringSeason that takes two int values month and day from the command line and prints Its a Spring Season otherwise prints Not a Spring Season.

Hint => Spring Season is from March 20 to June 20. Write a Method to check for Spring season and return a boolean true or false
* Author: Asher Mustafa
* Date: 24-09-2026
*/

// Import Scanner class to read user input
import java.util.Scanner;

// Define the SpringSeason class
public class SpringSeason {
    // Method to check whether the given month and day fall within Spring Season
    public boolean isSpringSeason(int month, int day) {
        // Return true if the date is between March 20 and June 20 (inclusive)
        return (month == 3 && day >= 20)
                || (month == 4)
                || (month == 5)
                || (month == 6 && day <= 20);
    }

    // Main method to execute the program
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner sc = new Scanner(System.in);
        // Create an instance of SpringSeason
        SpringSeason springSeason = new SpringSeason();

        // Prompt the user to enter the month
        System.out.print("Enter month: ");
        // Read the month as an integer
        int month = sc.nextInt();
        // Prompt the user to enter the day
        System.out.print("Enter day: ");
        // Read the day as an integer
        int day = sc.nextInt();

        // Check if the entered date falls in Spring Season
        boolean spring = springSeason.isSpringSeason(month, day);

        // Print the appropriate message based on the result
        if (spring) {
            // Output message when the date is in Spring Season
            System.out.println("Its a Spring Season");
        } else {
            // Output message when the date is not in Spring Season
            System.out.println("Not a Spring Season");
        }

        // Close the Scanner to release input resources
        sc.close();
    }
}
