package JavaBuiltInFunctions;

/*
5. Write a Java program to demonstrate Java's built-in safe exact arithmetic methods
   (Math.addExact, Math.multiplyExact, Math.floorDiv, Math.floorMod, Math.hypot)
   along with String.format() and Objects.requireNonNull() utility methods.

Hint =>
1. Perform overflow-checked addition and multiplication using Math.addExact() and Math.multiplyExact(), catching ArithmeticException on overflow.
2. Demonstrate floor division and floor modulus on negative dividends using Math.floorDiv() and Math.floorMod().
3. Compute the Euclidean hypotenuse without intermediate overflow using Math.hypot().
4. Validate non-null arguments with Objects.requireNonNull() and build aligned tabular output with String.format().

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.Objects;

public class SafeMathAndFormattingBuiltIn {

    // Format a receipt line after validating that the item name is non-null
    public static String formatLineItem(String itemName, int quantity, double unitPrice) {
        // Fail fast with a clear error message if itemName is null
        String safeName = Objects.requireNonNull(itemName, "Item name must not be null");
        // Calculate total cost for the item
        double subtotal = quantity * unitPrice;
        // Return a cleanly aligned string using built-in String.format()
        return String.format("%-18s | Qty: %3d | Unit: $%7.2f | Total: $%8.2f",
                safeName, quantity, unitPrice, subtotal);
    }

    public static void main(String[] args) {
        // Print section header for exact arithmetic
        System.out.println("=== Safe Exact Arithmetic (addExact & multiplyExact) ===");

        // Perform safe exact addition within int range
        int exactSum = Math.addExact(1500, 2500);
        // Perform safe exact multiplication within int range
        int exactProduct = Math.multiplyExact(120, 45);
        System.out.println("Math.addExact(1500, 2500)    : " + exactSum);
        System.out.println("Math.multiplyExact(120, 45)  : " + exactProduct);

        // Demonstrate overflow protection with Math.addExact()
        try {
            // Attempting to add 1 to Integer.MAX_VALUE triggers ArithmeticException instead of silent wrap-around
            int overflowSum = Math.addExact(Integer.MAX_VALUE, 1);
            System.out.println("Overflow sum: " + overflowSum);
        } catch (ArithmeticException ex) {
            System.out.println("Math.addExact overflow caught: " + ex.getMessage());
        }

        // Demonstrate overflow protection with Math.multiplyExact()
        try {
            // Multiplying large integers beyond int bounds throws ArithmeticException
            int overflowProduct = Math.multiplyExact(100_000, 100_000);
            System.out.println("Overflow product: " + overflowProduct);
        } catch (ArithmeticException ex) {
            System.out.println("Math.multiplyExact overflow  : " + ex.getMessage());
        }

        // Print section header for floorDiv, floorMod, and hypot
        System.out.println("\n=== Floor Division, Floor Modulus, and Hypotenuse ===");

        // Compare standard / and % with Math.floorDiv() and Math.floorMod() for negative dividend
        int dividend = -7;
        int divisor = 3;
        System.out.println("Standard -7 / 3              : " + (dividend / divisor));
        System.out.println("Math.floorDiv(-7, 3)         : " + Math.floorDiv(dividend, divisor));
        System.out.println("Standard -7 % 3              : " + (dividend % divisor));
        System.out.println("Math.floorMod(-7, 3)         : " + Math.floorMod(dividend, divisor));

        // Compute hypotenuse of a right triangle using Math.hypot() (avoids overflow/underflow)
        double sideA = 3.0;
        double sideB = 4.0;
        double hypotenuse = Math.hypot(sideA, sideB);
        System.out.println(String.format("Math.hypot(%.1f, %.1f)         : %.2f", sideA, sideB, hypotenuse));

        // Print section header for String.format() and Objects.requireNonNull()
        System.out.println("\n=== String.format() & Objects.requireNonNull() ===");

        // Format valid line items using helper backed by Objects.requireNonNull() and String.format()
        System.out.println(formatLineItem("Mechanical Keybd", 2, 79.50));
        System.out.println(formatLineItem("USB-C Hub", 3, 24.99));

        // Demonstrate Objects.requireNonNull() catching a null argument cleanly
        try {
            System.out.println(formatLineItem(null, 1, 10.00));
        } catch (NullPointerException ex) {
            System.out.println("Objects.requireNonNull caught: " + ex.getMessage());
        }
    }
}
