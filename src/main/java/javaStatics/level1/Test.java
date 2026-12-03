package javaStatics.level1;

/*
Demonstrate initializing a blank final instance variable inside a constructor and verifying that it cannot be reassigned.

Hint =>
1. Declare a blank final instance variable `a` in the Test class.
2. Assign a value to `a` inside the default constructor.
3. Instantiate Test in the main method and print the value of `a`.

* Author: Asher Mustafa
* Date: 07-10-2026
*/

// Class demonstrating initialization of a blank final instance variable
public class Test {
    // Declare a blank final instance variable that must be initialized once
    final int a;
    // Default constructor to initialize the final variable
    Test() {
        a = 10; // Assigning value to final variable in constructor
    }
    // Main method to create a Test instance and display the final variable
    public static void main(String[] args) {
        // Instantiate Test, triggering the constructor to initialize 'a'
        Test test = new Test();
        // Print the initialized value of the final variable
        System.out.println("Value of a: " + test.a);
        // test.a = 20; // This line will cause a compilation error because 'a' is final and cannot be reassigned
    }
    
}
