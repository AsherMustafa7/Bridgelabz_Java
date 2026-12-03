package javaArray.Level1;
/*
Write a program to take user input for the age of all 10 students in a class and check whether the student can vote depending on his/her age is greater or equal to 18.
Hint =>
Define an array of 10 integer elements and take user input for the student's age.
Loop through the array using the length property and for the element of the array check If the age is a negative number print an invalid age and if 18 or above, print The student with the age ___ can vote. Otherwise, print The student with the age ___ cannot vote.
* Author: Asher Mustafa
* Date: 22-09-2026
*/
import java.util.*;
public class CanStudentsVote
{
    public static void main(String[] args)
    {
        // Create Scanner object to read user input
        Scanner sc=new Scanner(System.in);
        // making the scanner object
        // Create an ArrayList to store ages of 10 students
        ArrayList<Integer> ar= new ArrayList<>();
        // Prompt user to enter 10 student ages
        System.out.println("Please Enter the 10 values");
        // printing the required statements
        // Loop 10 times to read each student's age
        for(int i =0; i <10;i++)
        {
            // Read the next integer age from user input
            int a =sc.nextInt();
            // Add the age to the ArrayList
            ar.add(a);
        }
        // storing the values
        // Loop through all 10 stored ages to check voting eligibility
        for(int i =0; i <10;i++)
        {
            // Check if the age is negative (invalid)
            if(ar.get(i)<0)
            {
                // Print invalid age message
                System.out.println(ar.get(i)+ " Age is Invalid for ");
            }
            // Check if the age is less than 18 (not eligible to vote)
            else if(ar.get(i)<18)
            {
                // Print message that the student cannot vote
                System.out.println(ar.get(i)+" Is a Invalid age for voting");
            }
            // Otherwise, age is 18 or above (eligible to vote)
            else {
                // Print message that the student can vote
                System.out.println(ar.get(i)+" Is a valid age for voting");
            }
        }
        // The actual logic
    }
}
