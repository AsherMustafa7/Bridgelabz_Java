package JavaStream.EmployeeQuestion;

/*
Write a Java Employee model class encapsulating employee details (id, name, department, and salary)
to support Java Stream API practice problems on employee collections.

Hint =>
1. Define private instance variables for id, name, department, and salary.
2. Provide a parameterized constructor to initialize all employee fields.
3. Add getter and setter methods for each field so Stream operations can access and compare employee properties.
4. Practice Stream problems solved using this model include:
   - Filtering by department (IT) or salary (> 70,000)
   - Sorting ascending/descending and finding highest, lowest, second-highest, and top-three salaries
   - Grouping, counting, averaging, summing, and finding highest-paid employees per department
   - Converting employees into a name-to-salary map

* Author: Asher Mustafa
* Date: 19-10-2026
*/

public class Employee 
{
    // Private fields representing an employee's attributes
    private int id;
    private String name;
    private String department;
    private double salary;

    // Parameterized constructor to initialize all employee fields
    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Getter for employee ID
    public int getId() {
        return id;
    }

    // Setter for employee ID
    public void setId(int id) {
        this.id = id;
    }

    // Getter for employee name
    public String getName() {
        return name;
    }

    // Setter for employee name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for employee department
    public String getDepartment() {
        return department;
    }

    // Setter for employee department
    public void setDepartment(String department) {
        this.department = department;
    }

    // Getter for employee salary
    public double getSalary() {
        return salary;
    }

    // Setter for employee salary
    public void setSalary(double salary) {
        this.salary = salary;
    }
}
