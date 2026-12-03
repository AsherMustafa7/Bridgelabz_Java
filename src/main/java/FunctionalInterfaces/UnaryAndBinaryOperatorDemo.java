package FunctionalInterfaces;

/*
6. Write a Java program to demonstrate UnaryOperator<T> and BinaryOperator<T> functional interfaces,
including in-place list replacement, BinaryOperator.minBy(), BinaryOperator.maxBy(), and stream reductions.

Hint =>
1. Import UnaryOperator, BinaryOperator, Comparator, and collection classes.
2. Create UnaryOperator instances to transform integers and update a list via replaceAll().
3. Create BinaryOperator instances for sum, product, minBy(), and maxBy().
4. Use BinaryOperator inside Stream.reduce() to aggregate values cleanly.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

public class UnaryAndBinaryOperatorDemo {

    public static void main(String[] args) {
        // Define a UnaryOperator that squares an integer
        UnaryOperator<Integer> square = n -> n * n;
        // Define a UnaryOperator that increments an integer by 1
        UnaryOperator<Integer> increment = n -> n + 1;

        // Apply UnaryOperator directly and with Function chaining
        System.out.println("--- UnaryOperator Demo ---");
        System.out.println("Square of 5: " + square.apply(5));
        System.out.println("Square then increment (5): " + square.andThen(increment).apply(5));

        // Create a mutable list of words to update in place using UnaryOperator
        List<String> words = new ArrayList<>(Arrays.asList("java", "stream", "operator"));
        // Define a UnaryOperator that capitalizes the first letter of a word
        UnaryOperator<String> capitalize = w -> w.substring(0, 1).toUpperCase() + w.substring(1);
        // Replace every element in the list using replaceAll(UnaryOperator)
        words.replaceAll(capitalize);
        System.out.println("Capitalized Words: " + words);

        // Define BinaryOperators for addition and multiplication
        BinaryOperator<Integer> sumOperator = Integer::sum;
        BinaryOperator<Integer> productOperator = (a, b) -> a * b;

        // Define BinaryOperators using minBy() and maxBy() with natural integer ordering
        BinaryOperator<Integer> minOperator = BinaryOperator.minBy(Comparator.naturalOrder());
        BinaryOperator<Integer> maxOperator = BinaryOperator.maxBy(Comparator.naturalOrder());

        // Test BinaryOperators directly on pairs of integers
        System.out.println("\n--- BinaryOperator Demo ---");
        System.out.println("Sum(12, 8): " + sumOperator.apply(12, 8));
        System.out.println("Min(12, 8): " + minOperator.apply(12, 8));
        System.out.println("Max(12, 8): " + maxOperator.apply(12, 8));

        // Use BinaryOperators inside Stream.reduce() for list aggregations
        List<Integer> scores = Arrays.asList(10, 25, 15, 40, 5);
        // Reduce scores to their total sum starting from identity 0
        int totalSum = scores.stream().reduce(0, sumOperator);
        // Reduce scores to their product starting from identity 1
        int totalProduct = scores.stream().reduce(1, productOperator);
        // Find minimum and maximum scores using minBy and maxBy operators
        int minScore = scores.stream().reduce(minOperator).orElse(0);
        int maxScore = scores.stream().reduce(maxOperator).orElse(0);

        // Print the stream reduction results
        System.out.println("\n--- Stream Reductions on " + scores + " ---");
        System.out.println("Total Sum: " + totalSum);
        System.out.println("Total Product: " + totalProduct);
        System.out.println("Minimum Score (minBy): " + minScore);
        System.out.println("Maximum Score (maxBy): " + maxScore);
    }
}
