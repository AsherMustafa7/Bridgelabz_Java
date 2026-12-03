package JavaLambda.MathOperations;

/*
1. Write a Java program using a custom functional interface MathOperation and lambda expressions
to perform basic arithmetic operations (addition, subtraction, multiplication, and division) on two integers.

Hint =>
1. Define a @FunctionalInterface MathOperation with a single abstract method int operate(int a, int b).
2. Implement addition, subtraction, multiplication, and division using lambda expressions in main.
3. Invoke operate(10, 5) on each lambda implementation and print the results.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

// Mark MathOperation as a functional interface with one abstract method
@FunctionalInterface
interface MathOperation {
    // Perform a mathematical operation on two integer operands
    int operate(int a, int b);
}

// Define the main class demonstrating lambda expressions for math operations
public class MathOperations {
    // Main method serving as the program entry point
    public static void main(String[] args) {

        // Define a lambda expression for adding two integers
        MathOperation addition = (a, b) -> a + b;
        // Define a lambda expression for subtracting b from a
        MathOperation subtraction = (a, b) -> a - b;
        // Define a lambda expression for multiplying two integers
        MathOperation multiplication = (a, b) -> a * b;
        // Define a lambda expression for dividing a by b
        MathOperation division = (a, b) -> a / b;

        // Compute and print the result of 10 + 5
        System.out.println("Addition: " + addition.operate(10, 5));
        // Compute and print the result of 10 - 5
        System.out.println("Subtraction: " + subtraction.operate(10, 5));
        // Compute and print the result of 10 * 5
        System.out.println("Multiplication: " + multiplication.operate(10, 5));
        // Compute and print the result of 10 / 5
        System.out.println("Division: " + division.operate(10, 5));
    }
}