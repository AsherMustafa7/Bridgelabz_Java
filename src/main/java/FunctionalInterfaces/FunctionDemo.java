package FunctionalInterfaces;

/*
2. Write a Java program to demonstrate the Function<T, R> functional interface using apply(), andThen(), and compose()
to transform values step by step.

Hint =>
1. Import java.util.function.Function and collection classes.
2. Define Function instances for string cleanup, case conversion, length calculation, and arithmetic operations.
3. Chain functions in forward order using andThen() and reverse order using compose().
4. Apply the composed functions to individual inputs and lists via Streams.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FunctionDemo {

    public static void main(String[] args) {
        // Define a Function that trims leading and trailing whitespace
        Function<String, String> trimSpaces = String::trim;
        // Define a Function that converts a string to uppercase
        Function<String, String> toUpper = String::toUpperCase;
        // Define a Function that returns the length of a string
        Function<String, Integer> stringLength = String::length;

        // Chain trimSpaces -> toUpper -> stringLength using andThen()
        Function<String, Integer> cleanAndMeasure = trimSpaces.andThen(toUpper).andThen(stringLength);

        // Apply individual and chained string functions using apply()
        String rawText = "   functional programming   ";
        System.out.println("Trimmed & Upper: '" + trimSpaces.andThen(toUpper).apply(rawText) + "'");
        System.out.println("Cleaned Length: " + cleanAndMeasure.apply(rawText));

        // Define two numeric Functions to contrast andThen() vs compose()
        Function<Integer, Integer> multiplyByTwo = n -> n * 2;
        Function<Integer, Integer> addFive = n -> n + 5;

        // andThen(): executes multiplyByTwo first, then addFive -> (x * 2) + 5
        Function<Integer, Integer> multiplyThenAdd = multiplyByTwo.andThen(addFive);
        // compose(): executes addFive first, then multiplyByTwo -> (x + 5) * 2
        Function<Integer, Integer> addThenMultiply = multiplyByTwo.compose(addFive);

        // Evaluate both numeric pipelines with input 4
        int input = 4;
        System.out.println("\nInput: " + input);
        System.out.println("andThen ((4 * 2) + 5): " + multiplyThenAdd.apply(input));
        System.out.println("compose ((4 + 5) * 2): " + addThenMultiply.apply(input));

        // Transform a list of raw product titles step by step using a composed Function
        List<String> rawTitles = Arrays.asList("  java ", " streams  ", "  lambdas");
        Function<String, String> formatTitle = trimSpaces
                .andThen(toUpper)
                .andThen(title -> "[" + title + "]");

        // Map each element in the list through the formatTitle function
        List<String> formattedTitles = rawTitles.stream()
                .map(formatTitle)
                .collect(Collectors.toList());

        // Display the transformed list
        System.out.println("\nFormatted Titles: " + formattedTitles);
    }
}
