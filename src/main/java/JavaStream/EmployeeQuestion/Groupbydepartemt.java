package JavaStream.EmployeeQuestion;

/*
Write a Java program using the Stream API to group employees by their department
and display the names of all employees belonging to each department.

Hint =>
1. Create a List<Employee> containing employees across several departments.
2. Use employees.stream().collect(Collectors.groupingBy(e -> e.getDepartment())) to group them into a Map<String, List<Employee>>.
3. Iterate over the map with forEach() and print each department name followed by its employees' names.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.*;
import java.util.stream.Collectors;
public class Groupbydepartemt 
{
    public static void main(String[] args) 
    {
        // Initialize a sample list of Employee objects across multiple departments
        List<Employee> employees= Arrays.asList(new Employee(1,"Asher","IT",4000000.0),new Employee(2,"Chai","IT",1000000.0),new Employee(3,"Peona","Cyber Security",500000.0),new Employee(4,"Aman", "IT", 60000),
            new Employee(5,"Riya", "HR", 45000),
            new Employee(6,"Rahul", "IT", 80000),
            new Employee(7,"Priya", "Finance", 70000),
            new Employee(8,"Karan", "IT", 90000),
            new Employee(9,"Neha", "IT", 70000));
        // Group the employees into a map keyed by department name
        Map<String,List<Employee>> Groupedemp= employees.stream().collect(Collectors.groupingBy(e->e.getDepartment()));
        // Iterate through each department entry and display its employees
        Groupedemp.forEach((department, list) -> {
    // Print the department heading
    System.out.print(department+" : ");
    // Print the name of each employee in the current department
    list.forEach(e -> System.out.print("  " + e.getName()));
    // Move to a new line after listing the department's employees
    System.out.println();
});
    }
}
