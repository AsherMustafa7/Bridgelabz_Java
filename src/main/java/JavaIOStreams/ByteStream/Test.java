package JavaIOStreams.ByteStream;

/*
Program to demonstrate method overriding and runtime polymorphism using Parent and Child classes.

Hint =>
1. Create a Parent class with a msg() method.
2. Create a Child class that extends Parent and overrides the msg() method.
3. Instantiate Parent, Child, and a Parent reference pointing to a Child object in main().
4. Invoke msg() on each object to observe dynamic method dispatch.

* Author: Asher Mustafa
* Date: 24-10-2026
*/


// Main driver class to test inheritance and polymorphism
public class Test
{
    // Main entry point of the program
    public static void main(String args[])
    {
        // Create an instance of the Parent class
        Parent obj1 = new Parent();
        // Call msg() on the Parent object
        obj1.msg();
        // Create an instance of the Child class
        Child obj2 = new Child();
        // Call the overridden msg() on the Child object
        obj2.msg();
        // Create a Child object referenced by a Parent type variable (upcasting)
        Parent obj3 = new Child();
        // Call msg() to demonstrate runtime polymorphism (invokes Child's msg())
        obj3.msg();
    }
}
// Define the base Parent class
class Parent
{
     // Method to print a message identifying the Parent class
     void msg()
    {
        // Output the Parent class message
        System.out.println("This is Parent class");
    }
} 
// Define the Child subclass extending Parent
class Child extends Parent
{
     // Override the Parent's msg() method
     void msg()
    {
        // Output the Child class message
        System.out.println("This is Child class");
    }
}
