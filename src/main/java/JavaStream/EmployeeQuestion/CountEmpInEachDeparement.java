package JavaStream.EmployeeQuestion;

/*
Write a Java program using the Stream API to count the number of employees in each department.

Hint =>
1. Create a List<Employee> populated with sample employee records across multiple departments.
2. Convert the list to a Stream and use Collectors.groupingBy() with Collectors.counting() as the downstream collector.
3. Store the result in a Map<String, Long> mapping each department name to its employee count.
4. Iterate over the map using forEach() and print each department alongside its count.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.*;
import java.util.stream.Collectors;
public class CountEmpInEachDeparement 
{
    public static void main(String[] args) 
    {
        // Initialize a sample list of Employee objects across different departments
        List<Employee> employees= Arrays.asList(new Employee(1,"Asher","IT",4000000.0),new Employee(2,"Chai","IT",1000000.0),new Employee(3,"Peona","Cyber Security",500000.0),new Employee(4,"Aman", "IT", 60000),
            new Employee(5,"Riya", "HR", 45000),
            new Employee(6,"Rahul", "IT", 80000),
            new Employee(7,"Priya", "Finance", 70000),
            new Employee(8,"Karan", "IT", 90000),
            new Employee(9,"Neha", "IT", 70000));
        // Group employees by department and count the number of employees in each group
        Map<String, Long> countperdepartement= employees.stream().collect(Collectors.groupingBy(e->e.getDepartment(),Collectors.counting()));
        // Iterate over the resulting map and print each department with its employee count
        countperdepartement.forEach(
            (deparement, count)->{
                // Print department name followed by its total employee count
                System.out.println(deparement+" "+ count);
            }
        );
    }
}
