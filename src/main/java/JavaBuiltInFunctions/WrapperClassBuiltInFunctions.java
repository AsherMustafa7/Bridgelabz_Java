package JavaBuiltInFunctions;

/*
1. Write a Java program to demonstrate built-in utility functions of Java wrapper classes
   (Integer, Double, and Boolean) including parsing strings, base conversions,
   numeric comparisons, NaN checks, and boolean parsing.

Hint =>
1. Parse integer strings using Integer.parseInt() and convert numbers using Integer.toBinaryString() and Integer.toHexString().
2. Find the larger of two integers using Integer.max() and compare them using Integer.compare().
3. Parse floating-point strings using Double.parseDouble() and verify undefined results with Double.isNaN().
4. Parse boolean flags from strings using Boolean.parseBoolean() and display all formatted outputs.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

public class WrapperClassBuiltInFunctions {

    public static void main(String[] args) {
        // Print section header for Integer wrapper built-in functions
        System.out.println("=== Integer Wrapper Built-In Functions ===");

        // Define sample numeric string inputs for parsing
        String firstIntText = "42";
        String secondIntText = "255";

        // Parse string representations into primitive int values using Integer.parseInt()
        int firstNumber = Integer.parseInt(firstIntText);
        int secondNumber = Integer.parseInt(secondIntText);

        // Display parsed integer values
        System.out.println("Parsed first integer  : " + firstNumber);
        System.out.println("Parsed second integer : " + secondNumber);

        // Convert integers to binary strings using Integer.toBinaryString()
        String firstBinary = Integer.toBinaryString(firstNumber);
        String secondBinary = Integer.toBinaryString(secondNumber);

        // Display binary representations
        System.out.println(firstNumber + " in Binary      : " + firstBinary);
        System.out.println(secondNumber + " in Binary     : " + secondBinary);

        // Convert integers to hexadecimal strings using Integer.toHexString()
        String firstHex = Integer.toHexString(firstNumber).toUpperCase();
        String secondHex = Integer.toHexString(secondNumber).toUpperCase();

        // Display hexadecimal representations
        System.out.println(firstNumber + " in Hexadecimal : 0x" + firstHex);
        System.out.println(secondNumber + " in Hexadecimal: 0x" + secondHex);

        // Determine the maximum of two integers using Integer.max()
        int maxValue = Integer.max(firstNumber, secondNumber);
        System.out.println("Maximum value (Integer.max): " + maxValue);

        // Compare two integers using Integer.compare() (-1 if first < second, 0 if equal, 1 if first > second)
        int comparisonResult = Integer.compare(firstNumber, secondNumber);
        System.out.println("Integer.compare(" + firstNumber + ", " + secondNumber + "): " + comparisonResult);

        // Compare equal integers to demonstrate zero return value
        int equalComparison = Integer.compare(firstNumber, 42);
        System.out.println("Integer.compare(" + firstNumber + ", 42) : " + equalComparison);

        // Print section header for Double wrapper built-in functions
        System.out.println("\n=== Double Wrapper Built-In Functions ===");

        // Define sample floating-point strings
        String priceText = "199.95";
        String taxRateText = "0.18";

        // Parse strings into primitive double values using Double.parseDouble()
        double basePrice = Double.parseDouble(priceText);
        double taxRate = Double.parseDouble(taxRateText);

        // Compute total price with tax
        double totalPrice = basePrice + (basePrice * taxRate);
        System.out.printf("Base Price: %.2f, Tax Rate: %.2f, Total Price: %.2f%n", basePrice, taxRate, totalPrice);

        // Produce a NaN (Not-a-Number) value via 0.0 / 0.0
        double undefinedValue = 0.0 / 0.0;

        // Check whether values are NaN using Double.isNaN()
        boolean isTotalNaN = Double.isNaN(totalPrice);
        boolean isUndefinedNaN = Double.isNaN(undefinedValue);

        // Display NaN verification results
        System.out.println("Double.isNaN(totalPrice)     : " + isTotalNaN);
        System.out.println("Double.isNaN(0.0 / 0.0)      : " + isUndefinedNaN);

        // Print section header for Boolean wrapper built-in functions
        System.out.println("\n=== Boolean Wrapper Built-In Functions ===");

        // Define sample boolean strings in various cases and formats
        String flagTrue = "true";
        String flagUpperTrue = "TRUE";
        String flagFalse = "false";
        String flagInvalid = "yes";

        // Parse strings into boolean primitives using Boolean.parseBoolean()
        boolean parsedTrue = Boolean.parseBoolean(flagTrue);
        boolean parsedUpperTrue = Boolean.parseBoolean(flagUpperTrue);
        boolean parsedFalse = Boolean.parseBoolean(flagFalse);
        boolean parsedInvalid = Boolean.parseBoolean(flagInvalid);

        // Display parsed boolean outcomes (only case-insensitive "true" evaluates to true)
        System.out.println("Boolean.parseBoolean(\"true\")  : " + parsedTrue);
        System.out.println("Boolean.parseBoolean(\"TRUE\")  : " + parsedUpperTrue);
        System.out.println("Boolean.parseBoolean(\"false\") : " + parsedFalse);
        System.out.println("Boolean.parseBoolean(\"yes\")   : " + parsedInvalid);
    }
}
