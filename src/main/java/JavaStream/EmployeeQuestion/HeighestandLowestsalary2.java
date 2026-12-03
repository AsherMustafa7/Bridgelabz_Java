package JavaStream.EmployeeQuestion;

/*
Write a Java program using the Stream API's min() and max() terminal operations
to find the employees with the lowest and highest salaries.

Hint =>
1. Create a List<Employee> populated with sample employee records.
2. Use employees.stream().min(...) with a salary comparator to find the lowest-paid employee as an Optional<Employee>.
3. Use employees.stream().max(...) with the same comparator to find the highest-paid employee as an Optional<Employee>.
4. Display both results safely using Optional.ifPresent().

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class HeighestandLowestsalary2 {
    public static void main(String[] args) 
    {
        // Initialize a sample list of Employee objects with varying salaries
        List<Employee> employees= Arrays.asList(new Employee(1,"Asher","IT",4000000.0),new Employee(2,"Chai","IT",1000000.0),new Employee(3,"Peona","Cyber Security",500000.0),new Employee(4,"Aman", "IT", 60000),
            new Employee(5,"Riya", "HR", 45000),
            new Employee(6,"Rahul", "IT", 80000),
            new Employee(7,"Priya", "Finance", 70000),
            new Employee(8,"Karan", "IT", 90000),
            new Employee(9,"Neha", "IT", 70000));
        // Find the employee with the minimum salary using Stream.min()
        Optional<Employee> emp= employees.stream().min((a,b)->(int)(a.getSalary()-b.getSalary()));
        // Print the lowest-paid employee's name and salary if present
        emp.ifPresent(e->System.out.println(e.getName()+" "+e.getSalary()));
        // Print a separator line
        System.out.println("---------------------------------------------------");
        // Find the employee with the maximum salary using Stream.max()
        Optional<Employee> emp2= employees.stream().max((a,b)->(int)(a.getSalary()-b.getSalary()));
        // Print the highest-paid employee's name and salary if present
        emp2.ifPresent(e->System.out.println(e.getName()+" "+e.getSalary()));
        
    }
}
