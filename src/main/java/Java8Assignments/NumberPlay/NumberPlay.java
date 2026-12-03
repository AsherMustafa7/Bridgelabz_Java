/*
 * Problem Statement: Perform common numeric stream operations on a list of integers,
 * including filtering, sorting, counting, finding the maximum, removing duplicates,
 * squaring elements, and computing the sum.
 * Hint => Use Java 8 Stream API methods such as filter(), sorted(), count(), max(),
 * distinct(), map(), and mapToInt().sum().
 *
 * Author: Asher Mustafa
 * Date: 20-10-2026
 */
package Java8Assignments.NumberPlay;

import java.util.*;
import java.util.stream.*;

// Main class demonstrating Java 8 Stream operations on numbers
public class NumberPlay {
    // Entry point of the program
    public static void main(String[] args) {

        // Initialize a list of sample integers
        List<Integer> numbers = Arrays.asList(
                10, 5, 20, 15, 30, 5, 40, 25
        );

        // 1. Filter even numbers
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        // Print the filtered even numbers
        System.out.println("Even Numbers: " + evenNumbers);

        // 2. Filter numbers greater than 15
        List<Integer> greaterThan15 = numbers.stream()
                .filter(n -> n > 15)
                .collect(Collectors.toList());

        // Print numbers greater than 15
        System.out.println("Greater than 15: " + greaterThan15);

        // 3. Sort numbers in ascending order
        List<Integer> sorted = numbers.stream()
                .sorted()
                .collect(Collectors.toList());

        // Print the sorted list
        System.out.println("Sorted: " + sorted);

        // 4. Sort numbers in descending order
        List<Integer> descending = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        // Print the list in descending order
        System.out.println("Descending: " + descending);

        // 5. Count even numbers
        long evenCount = numbers.stream()
                .filter(n -> n % 2 == 0)
                .count();

        // Print the total count of even numbers
        System.out.println("Even Count: " + evenCount);

        // 6. Find the maximum number
        Optional<Integer> maximum = numbers.stream()
                .max(Integer::compareTo);

        // Print the maximum value or 0 if empty
        System.out.println("Maximum: " + maximum.orElse(0));

        // 7. Remove duplicate numbers
        List<Integer> uniqueNumbers = numbers.stream()
                .distinct()
                .collect(Collectors.toList());

        // Print the list of unique numbers
        System.out.println("Unique Numbers: " + uniqueNumbers);

        // 8. Square every number
        List<Integer> squares = numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());

        // Print the squared numbers
        System.out.println("Squares: " + squares);

        // 9. Sum all numbers
        int sum = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();

        // Print the sum of all numbers
        System.out.println("Sum: " + sum);
    }
}
