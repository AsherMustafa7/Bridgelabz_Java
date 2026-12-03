package FunctionalInterfaces;

/*
10. Write a Java program to demonstrate primitive specialized functional interfaces—IntPredicate,
IntFunction, ToIntFunction, IntConsumer, IntSupplier, and IntBinaryOperator—to process primitive
int values efficiently without autoboxing overhead.

Hint =>
1. Import IntPredicate, IntFunction, ToIntFunction, IntConsumer, IntSupplier, and IntBinaryOperator.
2. Use IntSupplier to generate primitive int values without boxing into Integer.
3. Use IntPredicate to test primitive conditions and ToIntFunction to extract primitive ints from objects.
4. Use IntFunction to convert primitive ints into formatted Strings and IntConsumer to process ints directly.
5. Use IntBinaryOperator to reduce an int stream cleanly.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntSupplier;
import java.util.function.ToIntFunction;
import java.util.stream.IntStream;

public class PrimitiveFunctionalInterfacesDemo {

    public static void main(String[] args) {
        // 1. IntSupplier: produces sequential primitive int IDs without Integer boxing
        AtomicInteger counter = new AtomicInteger(100);
        IntSupplier nextIdSupplier = counter::incrementAndGet;
        System.out.println("1. IntSupplier IDs: "
                + nextIdSupplier.getAsInt() + ", "
                + nextIdSupplier.getAsInt() + ", "
                + nextIdSupplier.getAsInt());

        // 2. IntPredicate: tests primitive int values directly (even and >= 10)
        IntPredicate isEven = n -> n % 2 == 0;
        IntPredicate isAtLeastTen = n -> n >= 10;
        IntPredicate validEven = isEven.and(isAtLeastTen);
        System.out.println("\n2. IntPredicate (is 14 even & >= 10?): " + validEven.test(14));
        System.out.println("   IntPredicate (is 6 even & >= 10?): " + validEven.test(6));

        // 3. IntFunction<R>: accepts a primitive int and returns a formatted String
        IntFunction<String> scoreToGrade = score -> {
            if (score >= 90) return score + " -> Grade A";
            if (score >= 75) return score + " -> Grade B";
            return score + " -> Grade C";
        };
        System.out.println("\n3. IntFunction<String>:");
        System.out.println("   " + scoreToGrade.apply(92));
        System.out.println("   " + scoreToGrade.apply(78));

        // 4. ToIntFunction<T>: extracts a primitive int (string length) from an object
        ToIntFunction<String> wordLength = String::length;
        List<String> topics = Arrays.asList("Streams", "Lambdas", "Primitives");
        // Compute total character count across all strings using mapToInt()
        int totalChars = topics.stream().mapToInt(wordLength).sum();
        System.out.println("\n4. ToIntFunction<String> total characters in " + topics + ": " + totalChars);

        // 5. IntConsumer: consumes primitive int values directly with no boxing
        IntConsumer printSquared = n -> System.out.println("   Value: " + n + " | Squared: " + (n * n));
        System.out.println("\n5. IntConsumer on filtered IntStream:");
        IntStream.of(4, 10, 13, 16, 20)
                .filter(validEven)
                .forEach(printSquared);

        // 6. IntBinaryOperator: combines two primitive ints into a single primitive int
        IntBinaryOperator multiply = (a, b) -> a * b;
        // Reduce numbers 1..5 to compute 5! (factorial) without boxing
        int factorialOfFive = IntStream.rangeClosed(1, 5).reduce(1, multiply);
        System.out.println("\n6. IntBinaryOperator (5! via IntStream.reduce): " + factorialOfFive);
    }
}
