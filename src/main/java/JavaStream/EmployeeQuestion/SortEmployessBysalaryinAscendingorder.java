package JavaStream.EmployeeQuestion;

/*
Write a Java program using Streams to sort a list of employees by salary in ascending order and then in descending order.

Hint =>
1. Create a list of Employee objects with different salaries.
2. Use stream().sorted() with a comparator comparing a.getSalary() - b.getSalary() for ascending order and print the results.
3. Use stream().sorted() with a comparator comparing b.getSalary() - a.getSalary() for descending order and print the results.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.Arrays;
import java.util.List;

public class SortEmployessBysalaryinAscendingorder 
{
     public static void main(String[] args) 
    {
        // Initialize the list of employees with sample records
        List<Employee> employees= Arrays.asList(new Employee(1,"Asher","IT",4000000.0),new Employee(2,"Chai","IT",1000000.0),new Employee(3,"Peona","Cyber Security",500000.0),new Employee(4,"Aman", "IT", 60000),
            new Employee(5,"Riya", "HR", 45000),
            new Employee(6,"Rahul", "IT", 80000),
            new Employee(7,"Priya", "Finance", 70000),
            new Employee(8,"Karan", "IT", 90000),
            new Employee(9,"Neha", "IT", 70000));
        // Sort employees by salary in ascending order using Stream.sorted()
        List<Employee> emp= employees.stream().sorted((a,b)->(int)(a.getSalary()-b.getSalary())).toList();
        // Print each employee's name and salary in ascending order
        for(Employee e: emp)
        {
            System.out.println(e.getName()+" "+e.getSalary()+" ");
        }
        // Print a separator line between ascending and descending outputs
        System.out.println("---------------------------------------------------");
        // Sort employees by salary in descending order using Stream.sorted()
        List<Employee> emp2= employees.stream().sorted((a,b)->(int)(b.getSalary()-a.getSalary())).toList();
        // Print each employee's name and salary in descending order
        for(Employee e: emp2)
        {
            System.out.println(e.getName()+" "+e.getSalary()+" ");
        }
    }
}
