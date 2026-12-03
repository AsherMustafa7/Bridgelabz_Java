package JavaStream.EmployeeQuestion;

/*
Write a Java program using Streams to find and display all employees whose salary is greater than 70,000.

Hint =>
1. Create a list of Employee objects with various salaries.
2. Filter the stream using e -> e.getSalary() > 70000 and collect the matches into a List.
3. Loop through the filtered list and print each matching employee's name and salary.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class salarygreaterthan70k 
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
        // Filter employees earning strictly more than 70,000 into a new list
        List<Employee> emp= employees.stream().filter(e->e.getSalary()>70000).toList();
        // Iterate through the filtered employees and print their names and salaries
        for(Employee e: emp)
            {
                System.out.println(e.getName()+" "+e.getSalary());
            }
        
            
    }
}
