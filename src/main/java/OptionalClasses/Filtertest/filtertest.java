package OptionalClasses.Filtertest;

/*
Write a Java program to demonstrate Optional.filter() and Optional.ifPresentOrElse() on Employee objects based on salary thresholds.

Hint =>
1. Define an Employee class with name and salary fields along with getter methods.
2. Wrap Employee objects in Optional using Optional.of().
3. Apply Optional.filter() with salary predicates and handle both matching and empty results using ifPresentOrElse().

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.*;

public class filtertest 
{
    
    public static void main(String[] args) 
    {
        // Create an Optional containing an Employee with salary 1,000,000.0
        Optional<Employee> emp1= Optional.of(new Employee("Asher", 1000000.0));
        // Filter the Optional to retain the employee only if salary exceeds 10
        Optional<Employee> empresult =emp1.filter(e->e.getSalary()>10);
        // Print employee details if present, otherwise print a not-found message
        empresult.ifPresentOrElse(e->System.out.println("Name: "+e.getName()+" Salary: "+e.getSalary()),()->System.out.println("you know what , cant really find your employee"));
        // Create another Optional containing a second Employee
        Optional<Employee> emp2= Optional.of(new Employee("Bublu", 100000.0));
        // Filter emp1 with a higher salary threshold (> 10,000,000) resulting in an empty Optional
        Optional<Employee> empresult2 =emp1.filter(e->e.getSalary()>10000000);
        // Print employee details if present, otherwise print the fallback message
        empresult2.ifPresentOrElse(e->System.out.println("Name: "+e.getName()+" Salary: "+e.getSalary()),()->System.out.println("you know what , cant really find your employee"));
    }
   
}
 
// Helper class representing an employee with name and salary
class Employee
    {
        // Employee name
        private String name;
        // Employee salary
        private double Salary;
        // Constructor to initialize employee name and salary
        Employee (String name, Double Salary)
        {
            this.name=name;
            this.Salary=Salary;
        }
        // Return the employee's name
        public String getName()
        {
            return name;
        }
        // Return the employee's salary
        public double getSalary()
        {
            return Salary;
        }
    }