package com.asher.servlet;

/*
Write a Student_9 JavaBean/POJO model class with name, email, and age properties for JSON serialization and deserialization with Jackson.

Hint =>
1. Define private fields for name, email, and age.
2. Provide a public no-argument constructor required by Jackson deserialization.
3. Implement getter and setter methods for name, email, and age.

* Author: Asher Mustafa
* Date: 03-11-2026
*/

// Model class representing a student with name, email, and age properties
public class Student_9 
{
    // Private fields storing student attributes
     private String name;
    private String email;
    private int age;

    // No-argument constructor required for JSON deserialization
    public Student_9() {
    }

    // Return the student's name
    public String getName() {
        return name;
    }

    // Set the student's name
    public void setName(String name) {
        this.name = name;
    }

    // Return the student's email address
    public String getEmail() {
        return email;
    }

    // Set the student's email address
    public void setEmail(String email) {
        this.email = email;
    }

    // Return the student's age
    public int getAge() {
        return age;
    }

    // Set the student's age
    public void setAge(int age) {
        this.age = age;
    }
}
