package JavaStream.EmployeeQuestion;

/*
Write a Java program using the Stream API to find the lowest-paid, highest-paid,
and second-highest-paid employee by sorting the employee stream by salary.

Hint =>
1. Create a List<Employee> with sample employee salary data.
2. Sort the stream in ascending salary order and call findFirst() to obtain the lowest-paid employee.
3. Sort the stream in descending salary order and call findFirst() to obtain the highest-paid employee.
4. Sort in descending salary order, call skip(1), and use findFirst() to retrieve the second-highest-paid employee.

* Author: Asher Mustafa
* Date: 20-10-2026
*/


import java.util.*;

public class HeighestandLowestsalary 
{
    public static void main(String[] args) 
    {
        // Initialize a sample list of Employee objects with varying salaries
        List<Employee> employees= Arrays.asList(new Employee(1,"Asher","IT",4000000.0),new Employee(2,"Chai","IT",1000000.0),new Employee(3,"Peona","Cyber Security",500000.0),new Employee(4,"Aman", "IT", 60000),
            new Employee(5,"Riya", "HR", 45000),
            new Employee(6,"Rahul", "IT", 80000),
            new Employee(7,"Priya", "Finance", 70000),
            new Employee(8,"Karan", "IT", 90000),
            new Employee(9,"Neha", "IT", 70000));
        // Sort employees by salary ascending and pick the first element (lowest salary)
        Optional<Employee> emp= employees.stream().sorted((a,b)->(int)(a.getSalary()-b.getSalary())).findFirst();
        // Print the lowest-paid employee if present
        emp.ifPresent(e->System.out.println(e.getName()+" "+e.getSalary()));
        // Print a separator line
        System.out.println("---------------------------------------------------");
        // Sort employees by salary descending and pick the first element (highest salary)
        Optional<Employee> emp2= employees.stream().sorted((a,b)->(int)(b.getSalary()-a.getSalary())).findFirst();
        // Print the highest-paid employee if present
        emp2.ifPresent(e->System.out.println(e.getName()+" "+e.getSalary()));
        // Print heading for the second-highest salary result
        System.out.println("Second heighest");
        // Sort descending, skip the highest-paid employee, and take the next employee
        Optional<Employee> emp3= employees.stream().sorted((a,b)->(int)(b.getSalary()-a.getSalary())).skip(1).findFirst();
        // Print the second-highest-paid employee if present
        emp3.ifPresent(e->System.out.println(e.getName()+" "+e.getSalary()));
        
    }
}
