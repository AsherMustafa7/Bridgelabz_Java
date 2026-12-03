package JavaConstructor.Extras;
/*
 * Question:
 * Employee Records: Develop Employee with employeeID public, department protected, and salary private. Modify salary using a public method. Create Manager to access employeeID and department.
 *
 * Hint:
 * Use public employeeID, protected department, and private salary. Provide a public setter for salary. Create Manager as a subclass.
 *
 * Author: Asher Mustafa
 * Date: 30 - 09 - 2026
 */

// Define the Employee class demonstrating access modifiers
public class Employee {
    // Declare a public field for the employee ID
    public int employeeID;
    // Declare a protected field for the department name
    protected String department;
    // Declare a private field for the employee salary
    private double salary;

    // Parameterized constructor to initialize employee details
    public Employee(int employeeID, String department, double salary) {
        // Assign the employee ID to the instance variable
        this.employeeID = employeeID;
        // Assign the department to the instance variable
        this.department = department;
        // Assign the salary to the instance variable
        this.salary = salary;
    }

    // Getter method to retrieve the private salary
    public double getSalary() { return salary; }
    // Setter method to update the private salary
    public void setSalary(double salary) { this.salary = salary; }

    // Method to display all employee details
    public void displayDetails() {
        // Print the employee ID
        System.out.println("Employee ID: " + employeeID);
        // Print the department
        System.out.println("Department: " + department);
        // Print the salary
        System.out.println("Salary: " + salary);
    }

    // Main method to test Employee and Manager access modifiers
    public static void main(String[] args) {
        // Create a Manager object with initial employee details
        Manager manager = new Manager(101, "Engineering", 50000.0);
        // Display the initial employee details
        manager.displayDetails();
        // Modify the private salary using the public setter method
        manager.setSalary(75000.0);
        // Display the updated employee details
        manager.displayDetails();
        // Display the public and protected members inherited by Manager
        manager.displayInheritedMembers();
    }
}

// Define Manager as a subclass of Employee
class Manager extends Employee {
    // Constructor passing parameters to the superclass Employee constructor
    public Manager(int employeeID, String department, double salary) {
        // Call the parent constructor to initialize inherited fields
        super(employeeID, department, salary);
    }

    // Method to demonstrate access to public and protected superclass fields
    public void displayInheritedMembers() {
        // Access and print the public employeeID field
        System.out.println("Public Employee ID: " + employeeID);
        // Access and print the protected department field
        System.out.println("Protected Department: " + department);
    }
}
