package JavaStream.EmployeeQuestion;

/*
Write a Java program using Streams to compute the average salary of all employees using mapToDouble() and reduce().

Hint =>
1. Create a list of Employee objects with salaries.
2. Convert the stream of employees to a DoubleStream of salaries using mapToDouble().
3. Sum all salaries with reduce(0.0, (a, b) -> a + b) and divide by the list size to display the average salary.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class avarageemployeesalary {
    public static void main(String[] args) 
    {
        // Initialize the list of employees with sample salary data
        List<Employee> employees= Arrays.asList(new Employee(1,"Asher","IT",4000000.0),new Employee(2,"Chai","IT",1000000.0),new Employee(3,"Peona","Cyber Security",500000.0),new Employee(4,"Aman", "IT", 60000),
            new Employee(5,"Riya", "HR", 45000),
            new Employee(6,"Rahul", "IT", 80000),
            new Employee(7,"Priya", "Finance", 70000),
            new Employee(8,"Karan", "IT", 90000),
            new Employee(9,"Neha", "IT", 70000));
        // Extract employee salaries as doubles and sum them using reduce()
        double total=employees.stream().mapToDouble(e->e.getSalary()).reduce(0.0,(a,b)->a+b);
            // Calculate and print the average salary by dividing total by employee count
            System.out.println("avg salary: "+ total/employees.size());
    }
}
