package OptionalClasses.ifPresentOrElsetest;

/*
Write a Java program to demonstrate Optional.ifPresentOrElse() with both a non-empty Employee Optional and an empty Optional.

Hint =>
1. Define an Employee class storing name and salary with corresponding getters.
2. Wrap an Employee instance in an Optional using Optional.of() and invoke ifPresentOrElse() to print its details.
3. Create an empty Optional using Optional.empty() and invoke ifPresentOrElse() to execute the fallback action.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.*;

public class IfPresentOrelseEmployee 
{
    
    public static void main(String[] args) 
    {
        // Create a non-empty Optional containing an Employee object
        Optional<Employee> emp1= Optional.of(new Employee("Asher", 1000000.0));
        // Print the employee's name and salary since present, otherwise run the fallback message
        emp1.ifPresentOrElse(e->{System.out.println(e.getName());System.out.println(e.getSalary());},()->System.out.println("Well Bro we dont have any employee here you knowww hahahaahahahah"));
        // Create an empty Optional representing the absence of an employee
        Optional<Employee> emp2= Optional.empty();
        // Trigger the fallback action since emp2 is empty
        emp2.ifPresentOrElse(e->{System.out.println(e.getName());System.out.println(e.getSalary());},()->System.out.println("Well Bro we dont have any employee here you knowww hahahaahahahah"));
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