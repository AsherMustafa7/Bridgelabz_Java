package FunctionalInterfaces;

/*
1. Write a Java program to demonstrate the Predicate<T> functional interface using test(), and(), or(), and negate()
to filter collections of numbers and strings.

Hint =>
1. Import java.util.function.Predicate and collection classes.
2. Define Predicates for checking even numbers, numbers greater than 10, and strings by length or prefix.
3. Combine predicates using and(), or(), and negate().
4. Evaluate single values with test() and filter lists using Streams.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateDemo {

    public static void main(String[] args) {
        // Create a sample list of integers to test number predicates
        List<Integer> numbers = Arrays.asList(3, 6, 10, 12, 15, 18, 21, 24);

        // Define a Predicate to check if a number is even
        Predicate<Integer> isEven = n -> n % 2 == 0;
        // Define a Predicate to check if a number is greater than 10
        Predicate<Integer> isGreaterThanTen = n -> n > 10;

        // Combine predicates with logical AND (even AND greater than 10)
        Predicate<Integer> isEvenAndGreaterThanTen = isEven.and(isGreaterThanTen);
        // Combine predicates with logical OR (even OR greater than 10)
        Predicate<Integer> isEvenOrGreaterThanTen = isEven.or(isGreaterThanTen);
        // Negate the isEven predicate to identify odd numbers
        Predicate<Integer> isOdd = isEven.negate();

        // Test individual values directly using Predicate.test()
        System.out.println("Is 12 even? " + isEven.test(12));
        System.out.println("Is 15 even and > 10? " + isEvenAndGreaterThanTen.test(15));

        // Filter numbers matching even AND greater than 10
        List<Integer> evenAndLarge = numbers.stream()
                .filter(isEvenAndGreaterThanTen)
                .collect(Collectors.toList());
        // Filter numbers matching even OR greater than 10
        List<Integer> evenOrLarge = numbers.stream()
                .filter(isEvenOrGreaterThanTen)
                .collect(Collectors.toList());
        // Filter odd numbers using the negated predicate
        List<Integer> oddNumbers = numbers.stream()
                .filter(isOdd)
                .collect(Collectors.toList());

        // Print the filtered integer lists
        System.out.println("Original Numbers: " + numbers);
        System.out.println("Even AND > 10: " + evenAndLarge);
        System.out.println("Even OR > 10: " + evenOrLarge);
        System.out.println("Odd Numbers (negate): " + oddNumbers);

        // Create a sample list of names to test string predicates
        List<String> names = Arrays.asList("Alice", "Ananya", "Bob", "Arjun", "Charlie", "Al");

        // Define a Predicate to check if a string starts with 'A'
        Predicate<String> startsWithA = s -> s.startsWith("A");
        // Define a Predicate to check if a string has more than 3 characters
        Predicate<String> longerThanThree = s -> s.length() > 3;

        // Filter strings starting with 'A' AND having length greater than 3
        List<String> filteredNames = names.stream()
                .filter(startsWithA.and(longerThanThree))
                .collect(Collectors.toList());
        // Filter strings that do NOT start with 'A'
        List<String> notStartingWithA = names.stream()
                .filter(startsWithA.negate())
                .collect(Collectors.toList());

        // Print the filtered string lists
        System.out.println("\nOriginal Names: " + names);
        System.out.println("Starts with 'A' AND length > 3: " + filteredNames);
        System.out.println("Does NOT start with 'A': " + notStartingWithA);
    }
}
