package JavaStream.EmployeeQuestion;

/*
Write a Java program using Streams and Optional to find all employees working in the IT department and display their names and departments.

Hint =>
1. Create a list of Employee objects across multiple departments.
2. Stream the list, filter employees whose department equals "IT", and wrap each match in an Optional.
3. Iterate over the resulting list of Optional<Employee> and print each employee's name and department using ifPresent().

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ITDepartmentEmploess {
    public static void main(String[] args) {
        // Initialize a sample list of employees across different departments
        List<Employee> employees = Arrays.asList(new Employee(1, "Asher", "IT", 4000000.0),
                new Employee(2, "Chai", "IT", 1000000.0), new Employee(3, "Peona", "Cyber Security", 500000.0),
                new Employee(4, "Aman", "IT", 60000),
                new Employee(5, "Riya", "HR", 45000),
                new Employee(6, "Rahul", "IT", 80000),
                new Employee(7, "Priya", "Finance", 70000),
                new Employee(8, "Karan", "IT", 90000),
                new Employee(9, "Neha", "IT", 70000));
        // Filter employees belonging to the IT department and wrap each in an Optional
        List<Optional<Employee>> emps = employees.stream().filter(e -> e.getDepartment().equals("IT"))
                .map(e -> Optional.of(e)).toList();
        // Iterate through the Optional list and print each present employee's name and department
        for (Optional<Employee> e : emps) {
            // Print employee details if the Optional contains a value
            e.ifPresent(p -> System.out.println(p.getName() + " " + p.getDepartment()));
        }

    }
}
