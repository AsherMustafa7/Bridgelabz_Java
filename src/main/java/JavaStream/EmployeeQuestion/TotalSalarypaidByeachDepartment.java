package JavaStream.EmployeeQuestion;

/*
Write a Java program using Streams and Collectors to calculate the total salary paid by each department.

Hint =>
1. Create a list of Employee objects belonging to various departments.
2. Use Collectors.groupingBy() grouped by department with Collectors.summingDouble() on employee salary.
3. Iterate over the resulting Map<String, Double> using forEach() to print each department and its total salary.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TotalSalarypaidByeachDepartment 
{
    public static void main(String[] args) 
    {
        // Initialize the list of employees across multiple departments
        List<Employee> employees= Arrays.asList(new Employee(1,"Asher","IT",4000000.0),
                                                new Employee(2,"Chai","IT",1000000.0),
                                                new Employee(3,"Peona","Cyber Security",500000.0),
                                                new Employee(4,"Aman", "IT", 60000),
            new Employee(5,"Riya", "HR", 45000),
            new Employee(6,"Rahul", "IT", 80000),
            new Employee(7,"Priya", "Finance", 70000),
            new Employee(8,"Karan", "IT", 90000),
            new Employee(9,"Neha", "IT", 70000)
                                               );
            // Group employees by department and sum their salaries
            Map<String,Double> mpp= employees.stream().collect(Collectors.groupingBy(e->e.getDepartment(),Collectors.summingDouble(e->e.getSalary())));
        // Print each department along with its total salary paid
        mpp.forEach((dep,total)->System.out.println(dep+" "+total));
    }
}
