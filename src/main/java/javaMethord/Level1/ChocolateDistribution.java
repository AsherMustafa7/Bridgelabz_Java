package javaMethord.Level1;/*
10. Create a program to divide N number of chocolates among M children. Print the number of chocolates each child will get and also the remaining chocolates

Hint =>
1. Get an integer value from user for the numberOfchocolates and numberOfChildren.
2. Write the method to find the number of chocolates each child gets and number of remaining chocolates

public static int[] findRemainderAndQuotient(int number, int divisor)
* Author: Asher Mustafa
* Date: 24-09-2026
*/

import java.util.Scanner;

public class ChocolateDistribution {
    // Method to compute chocolates per child (quotient) and remaining chocolates (remainder)
    public static int[] findRemainderAndQuotient(int numberOfChocolates, int numberOfChildren) {
        // Calculate how many chocolates each child gets equally
        int chocolatesPerChild = numberOfChocolates / numberOfChildren;
        // Calculate the remaining chocolates after equal distribution
        int remainingChocolates = numberOfChocolates % numberOfChildren;

        // Return both values in an integer array
        return new int[]{chocolatesPerChild, remainingChocolates};
    }

    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner sc = new Scanner(System.in);

        // Prompt user for total number of chocolates
        System.out.print("Enter number of chocolates: ");
        // Read number of chocolates
        int numberOfChocolates = sc.nextInt();
        // Prompt user for total number of children
        System.out.print("Enter number of children: ");
        // Read number of children
        int numberOfChildren = sc.nextInt();

        // Call method to calculate chocolates per child and remaining chocolates
        int[] result = findRemainderAndQuotient(numberOfChocolates, numberOfChildren);

        // Display chocolates received by each child
        System.out.println("Each child gets: " + result[0] + " chocolates");
        // Display remaining chocolates
        System.out.println("Remaining chocolates: " + result[1]);

        // Close the Scanner resource
        sc.close();
    }
}
