package JavaStream.EmployeeQuestion;

/*
Write a Java program using the Stream API to find the highest-paid employee in each department.

Hint =>
1. Create a List<Employee> containing employees across different departments and salary levels.
2. Group employees by department using Collectors.groupingBy() and apply Collectors.maxBy() comparing salaries.
3. Store the results in a Map<String, Optional<Employee>>.
4. Iterate over the map using forEach() and print each department's top earner with Optional.ifPresent().

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class HeightestpaidEmployeeIneachdepartement 
{
    public static void main(String[] args) 
    {
        // Initialize a sample list of Employee objects across multiple departments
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
            // Group employees by department and find the employee with the maximum salary in each group
            Map<String,Optional<Employee>> mpp= employees.stream().collect(Collectors.groupingBy(e->e.getDepartment(),Collectors.maxBy((a,b)->(int)(a.getSalary()-b.getSalary()))));
            
            // Iterate through each department and print its highest-paid employee's details
            mpp.forEach((Deparement,emp)->{emp.ifPresent(p->System.out.println(p.getName()+" "+p.getDepartment()+" "+p.getSalary()));});
    }
}
