package JavaStream.EmployeeQuestion;

/*
Write a Java program using Streams and Optional to find the employee with the second-highest salary from a list of employees.

Hint =>
1. Create a list of Employee objects with varying salaries.
2. Sort the employee stream in descending order by salary.
3. Skip the highest-paid employee using skip(1) and retrieve the next one with findFirst().
4. Display the employee's name and salary using Optional.ifPresent().

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SecondHeightestSalary 
{
    public static void main(String[] args) 
    {
        // Initialize the list of employees with id, name, department, and salary
        List<Employee> employees= Arrays.asList(new Employee(1,"Asher","IT",4000000.0),new Employee(2,"Chai","IT",1000000.0),new Employee(3,"Peona","Cyber Security",500000.0),new Employee(4,"Aman", "IT", 60000),
            new Employee(5,"Riya", "HR", 45000),
            new Employee(6,"Rahul", "IT", 80000),
            new Employee(7,"Priya", "Finance", 70000),
            new Employee(8,"Karan", "IT", 90000),
            new Employee(9,"Neha", "IT", 70000));
       
        // Print heading for the second-highest salary output
        System.out.println("Second heighest");
        // Sort employees in descending salary order, skip the first, and pick the second employee
        Optional<Employee> emp3= employees.stream().sorted((a,b)->(int)(b.getSalary()-a.getSalary())).skip(1).findFirst();
        // Print the second-highest-paid employee's name and salary if present
        emp3.ifPresent(e->System.out.println(e.getName()+" "+e.getSalary()));
        
    }
}
