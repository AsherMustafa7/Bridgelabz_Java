package JavaExceptions.Assignment1;

/*
Write a Java program to demonstrate exception propagation of an unchecked ArithmeticException across multiple method calls.

Hint =>
1. Create method1 that performs a division by zero to trigger an ArithmeticException.
2. Create method2 that calls method1 without catching the exception.
3. Call method2 inside a try-catch block in main to catch and handle the propagated ArithmeticException.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Import java.io classes
import java.io.*;


// Main class demonstrating exception propagation down the call stack
public class ExceptionPropogation {
    // Method that triggers an ArithmeticException via division by zero
    static void method1() {
        // Perform integer division by zero which throws ArithmeticException
        int result = 10 / 0;
        // Print the result (unreachable due to the exception above)
        System.out.println(result);
    }

    // Intermediate method that invokes method1 without handling its exception
    static void method2() {
        // Call method1, allowing any exception to propagate to the caller
        method1();
    }

    // Entry point of the program
    public static void main(String[] args) {
        // Wrap the call to method2 in a try block
        try {
            // Invoke method2 which propagates the ArithmeticException from method1
            method2();

        // Catch the propagated ArithmeticException in main
        } catch (ArithmeticException e) {
            // Print a message confirming the exception was handled in main
            System.out.println("Handled exception in main");
        }
    }
}
