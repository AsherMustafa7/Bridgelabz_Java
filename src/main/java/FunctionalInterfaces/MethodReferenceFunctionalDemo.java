package FunctionalInterfaces;

/*
8. Write a Java program to demonstrate all four kinds of method references (static, bound instance,
unbound instance, and constructor) with standard Java functional interfaces.

Hint =>
1. Create a helper class with static methods, instance methods, and constructors.
2. Demonstrate static method reference (ClassName::staticMethod) with Function.
3. Demonstrate bound instance method reference (instance::method) with Consumer.
4. Demonstrate unbound instance method reference (ClassName::instanceMethod) with BiFunction/Function.
5. Demonstrate constructor method reference (ClassName::new) with Supplier and BiFunction.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class MethodReferenceFunctionalDemo {

    // Helper class demonstrating static, instance, and constructor method references
    static class Book {
        private final String title;
        private final double price;

        // No-argument constructor for Supplier<Book>
        Book() {
            this("Untitled Book", 0.0);
        }

        // Parameterized constructor for BiFunction<String, Double, Book>
        Book(String title, double price) {
            this.title = title;
            this.price = price;
        }

        // Static utility method that parses a price string into a Double
        static double parsePrice(String rawPrice) {
            return Double.parseDouble(rawPrice.trim());
        }

        // Unbound instance method returning the uppercase title
        String getUpperTitle() {
            return title.toUpperCase();
        }

        // Return a readable description of the Book
        @Override
        public String toString() {
            return String.format("Book{title='%s', price=$%.2f}", title, price);
        }
    }

    // Helper printer class used for bound instance method reference
    static class LabelPrinter {
        private final String tag;

        // Store the tag prefix for this printer instance
        LabelPrinter(String tag) {
            this.tag = tag;
        }

        // Instance method to print a message with the configured tag
        void printTagged(String text) {
            System.out.println("[" + tag + "] " + text);
        }
    }

    public static void main(String[] args) {
        // 1. Static method reference: ClassName::staticMethod
        Function<String, Double> priceParser = Book::parsePrice;
        System.out.println("1. Static Method Ref -> Parsed Price: " + priceParser.apply("  49.99 "));

        // 2. Bound instance method reference: specificObject::instanceMethod
        LabelPrinter printer = new LabelPrinter("CATALOG");
        Consumer<String> taggedPrinter = printer::printTagged;
        System.out.println("\n2. Bound Instance Method Ref:");
        taggedPrinter.accept("Effective Java");
        taggedPrinter.accept("Clean Code");

        // 3. Unbound instance method reference: ClassName::instanceMethod
        // First parameter becomes the target instance on which the method is called
        Function<Book, String> titleExtractor = Book::getUpperTitle;
        BiFunction<String, String, Boolean> startsWithCheck = String::startsWith;

        // 4. Constructor method reference: ClassName::new
        Supplier<Book> defaultBookSupplier = Book::new;
        BiFunction<String, Double, Book> bookFactory = Book::new;

        // Create Book objects using constructor method references
        Book defaultBook = defaultBookSupplier.get();
        Book javaBook = bookFactory.apply("Modern Java in Action", 45.50);
        Book streamBook = bookFactory.apply("Java Streams Deep Dive", 38.00);

        // Display results for constructor and unbound instance method references
        System.out.println("\n3. Unbound Instance Method Ref:");
        System.out.println("Upper Title: " + titleExtractor.apply(javaBook));
        System.out.println("Starts with 'Java'? " + startsWithCheck.apply("Java Streams", "Java"));

        System.out.println("\n4. Constructor Method Ref:");
        List<Book> catalog = Arrays.asList(defaultBook, javaBook, streamBook);
        // Use System.out::println (another bound instance method reference) to print each book
        catalog.forEach(System.out::println);
    }
}
