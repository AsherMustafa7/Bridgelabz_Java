package JavaBuiltInFunctions;
/*
1. Write a Java program to demonstrate Java's built-in Math functions including abs, max, min, pow, sqrt, cbrt, round, ceil, floor, and random.

Hint =>
1. Initialize sample numeric values (negative, positive, and decimal numbers) for testing.
2. Apply Math.abs, Math.max, and Math.min to demonstrate magnitude and comparison operations.
3. Apply Math.pow, Math.sqrt, and Math.cbrt to compute powers, square roots, and cube roots.
4. Apply Math.round, Math.ceil, and Math.floor to demonstrate rounding operations.
5. Use Math.random to generate a random decimal value and scale it to a random integer range, then display all results.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

public class MathBuiltInFunctions {
    public static void main(String[] args) {
        // Initialize sample integer and floating-point values for Math operations.
        int negativeNum = -42;
        int firstNum = 25;
        int secondNum = 64;
        double base = 2.0;
        double exponent = 5.0;
        double decimalNum = 7.45;
        double cubeValue = 27.0;

        // Calculate the absolute value of a negative number using Math.abs().
        int absoluteValue = Math.abs(negativeNum);

        // Find the larger of two numbers using Math.max().
        int maximumValue = Math.max(firstNum, secondNum);

        // Find the smaller of two numbers using Math.min().
        int minimumValue = Math.min(firstNum, secondNum);

        // Raise base to the given exponent using Math.pow().
        double powerResult = Math.pow(base, exponent);

        // Compute the square root of secondNum using Math.sqrt().
        double squareRoot = Math.sqrt(secondNum);

        // Compute the cube root of cubeValue using Math.cbrt().
        double cubeRoot = Math.cbrt(cubeValue);

        // Round decimalNum to the nearest whole number using Math.round().
        long roundedValue = Math.round(decimalNum);

        // Round decimalNum upward to the smallest integer greater than or equal to it using Math.ceil().
        double ceilingValue = Math.ceil(decimalNum);

        // Round decimalNum downward to the largest integer less than or equal to it using Math.floor().
        double floorValue = Math.floor(decimalNum);

        // Generate a pseudo-random double between 0.0 (inclusive) and 1.0 (exclusive) using Math.random().
        double randomDecimal = Math.random();

        // Scale the random decimal to obtain a random integer between 1 and 100 (inclusive).
        int randomInt = (int) (randomDecimal * 100) + 1;

        // Display all computed Math results clearly.
        System.out.println("=== Java Math Built-In Functions ===");
        System.out.println("Math.abs(" + negativeNum + ") = " + absoluteValue);
        System.out.println("Math.max(" + firstNum + ", " + secondNum + ") = " + maximumValue);
        System.out.println("Math.min(" + firstNum + ", " + secondNum + ") = " + minimumValue);
        System.out.println("Math.pow(" + base + ", " + exponent + ") = " + powerResult);
        System.out.println("Math.sqrt(" + secondNum + ") = " + squareRoot);
        System.out.println("Math.cbrt(" + cubeValue + ") = " + cubeRoot);
        System.out.println("Math.round(" + decimalNum + ") = " + roundedValue);
        System.out.println("Math.ceil(" + decimalNum + ") = " + ceilingValue);
        System.out.println("Math.floor(" + decimalNum + ") = " + floorValue);
        System.out.println("Math.random() = " + randomDecimal);
        System.out.println("Random integer (1 to 100) = " + randomInt);
    }
}
