    package objectOrientedProgrammingFundamentals.level1;

/*
Demonstrate encapsulation by creating an Employee object, displaying its details, and updating its private salary field using a setter method.

Hint =>
1. Create an Employee object with initial name, ID, and salary.
2. Call displayDetails() to print the initial employee details.
3. Update the salary using setSalary() instead of direct field access and display the updated details.

* Author: Asher Mustafa
* Date: 29-09-2026
*/

// Driver class to test Employee encapsulation and salary updates
public class test 
{
    // Main method to create an Employee and update salary via setter
    public static void main(String[] args) {
        // Instantiate an Employee with initial name, ID, and salary
        Employee employee = new Employee("Asure", 110, 50000);
        // Display the initial employee details
        employee.displayDetails();
        // employee.salary = 100000; // Update salary -> we wont be able to access salary directly as it is private, we will use setter method to update the salary
        // Update employee salary using the public setter method
        employee.setSalary(60000);
        // Display employee details after the first salary update
        employee.displayDetails();
        // Update employee salary again using the setter method
        employee.setSalary(300000);
        employee.displayDetails(); // Display updated details
    }
}