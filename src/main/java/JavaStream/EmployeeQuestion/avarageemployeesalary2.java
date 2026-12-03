package JavaStream.EmployeeQuestion;

/*
Write a Java program using Streams to compute the average salary of all employees using DoubleStream.average().

Hint =>
1. Create a list of Employee objects with salaries.
2. Map the employee stream to a DoubleStream of salaries using mapToDouble().
3. Call average().orElse(0.0) to obtain the average salary safely and print the result.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.*;
import java.util.stream.Collectors;
public class avarageemployeesalary2 
{
    public static void main(String[] args) 
    {
        // Initialize the list of employees with sample salary values
        List<Employee> employees= Arrays.asList(new Employee(1,"Asher","IT",4000000.0),new Employee(2,"Chai","IT",1000000.0),new Employee(3,"Peona","Cyber Security",500000.0),new Employee(4,"Aman", "IT", 60000),
            new Employee(5,"Riya", "HR", 45000),
            new Employee(6,"Rahul", "IT", 80000),
            new Employee(7,"Priya", "Finance", 70000),
            new Employee(8,"Karan", "IT", 90000),
            new Employee(9,"Neha", "IT", 70000));
            // Compute the average salary using DoubleStream.average() with a default of 0.0
            double avg=employees.stream().mapToDouble(e->e.getSalary()).average().orElse(0.0);
            // Print the computed average salary
            System.out.println("avg salary: "+avg);
    }
}
