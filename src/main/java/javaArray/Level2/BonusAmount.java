package javaArray.Level2;/*
Create a program to find the bonus of 10 employees based on their years of service and the total bonus amount the company Zara has to pay, along with the old and new salary.
Hint =>
Zara decides to give a bonus of 5% to employees whose year of service is more than 5 years or 2% if less than 5 years
Define a double array to save salary and years of service for each of the 10 employees
Also define a double array to save the new salary and the bonus amount as well as variables to save the total bonus, total old salary, and new salary
Define a loop to take input from the user. If salary or year of service is an invalid number then ask the use to enter again. Note in this case you will have to decrement the index counter
Define another loop to calculate the bonus of 10 employees based on their years of service. Save the bonus in the array, compute the new salary, and save in the array. Also, the total bonus and total old and new salary can be calculated in the loop
Print the total bonus payout as well as the total old and new salary of all the employees
* Author: Asher Mustafa
* Date: 22-09-2026
*/
import java.util.*;
public class BonusAmount
{
    public static void main(String[] args)
    {
        // Create Scanner object to read employee data from user input
        Scanner sc= new Scanner(System.in);
        // Initialize ArrayList to store each employee's salary
        ArrayList<Double>salary=new ArrayList<>();//store salaries
        // Initialize ArrayList to store each employee's years of service
        ArrayList<Double>yearofservice  =new ArrayList<>();
        // Initialize ArrayList to store each employee's calculated bonus
        ArrayList<Double>Bonus=new ArrayList<>();
        // Initialize ArrayList to store each employee's new salary after bonus
        ArrayList<Double>newSalary=new ArrayList<>();
        // Track total bonus payout across all employees
        double totalbouns=0.0;
        // Track total old salary across all employees
        double totaloldSalary=0.0;
        // Track total new salary across all employees
        double totalnewsalary=0.0;

        // Loop to collect salary and years of service for 10 employees
        for(int i =0; i <10;i++)
        {
            // Prompt user for employee's salary
            System.out.print("Enter the salary for the employee "+(i+1)+": ");
            // Read salary input
            double employeesalary=sc.nextInt();
            // Print blank line for formatting
            System.out.println();
            // Prompt user for employee's years of experience
            System.out.println("Enter year of experience for the employee "+(i+1)+ ": ");
            // Read years of experience input
            double year=sc.nextInt();
            // Validate that salary is positive and years of service is non-negative
            if(employeesalary<=0 || year<0)
            {
                // Inform user of invalid input and retry this employee
                System.out.println("Invalid Input: Enter the value again.");
                // Decrement index to re-enter data for the same employee
                i--;
                // Skip adding invalid values and continue to next iteration
                continue;
            }
            // Store valid salary in the salary list
            salary.add(employeesalary);
            // Store valid years of service in the yearofservice list
            yearofservice.add(year);
        }
        // Loop through all 10 employees to calculate bonuses and updated salaries
        for(int i =0; i <10;i++)
        {
            // Declare variable to hold the current employee's bonus
            double employeebonus;
            // Apply 5% bonus if employee has more than 5 years of service
            if(yearofservice.get(i)>5)
            {
                // Calculate 5% bonus
                employeebonus=salary.get(i)*0.05;
            }
            // Otherwise apply 2% bonus
            else
            {
                // Calculate 2% bonus
                employeebonus=salary.get(i)*0.02;
            }
            // Calculate new salary by adding bonus to old salary
            double newsalaryemployee=salary.get(i)+employeebonus;
            // Store calculated bonus in Bonus list
            Bonus.add(employeebonus);
            // Store calculated new salary in newSalary list
            newSalary.add(newsalaryemployee);
            // Accumulate total bonus payout
            totalbouns+=employeebonus;
            // Update total old salary
            totaloldSalary=+salary.get(i);
            // Accumulate total new salary
            totalnewsalary+=newSalary.get(i);
            // Print employee's old salary, bonus, and new salary
            System.out.print("Employee "+(i+1)+" | Old salary "+salary.get(i)+ " | Bonus "+Bonus.get(i)+" | newSalary "+ newSalary.get(i)+ " \n");

        }
        // Display total bonus payout
        System.out.println("\nTotal Bonus Payout: INR " + totalbouns);
        // Display total old salary
        System.out.println("Total Old Salary: INR " + totaloldSalary);
        // Display total new salary
        System.out.println("Total New Salary: INR " + totalnewsalary);
        // Close the Scanner resource
        sc.close();
    }
}