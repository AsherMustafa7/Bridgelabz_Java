package FunctionalInterfaces;

/*
7. Write a Java program to define custom @FunctionalInterface interfaces containing a single abstract method,
default helper methods, and static utility methods, and use them with lambda expressions.

Hint =>
1. Annotate custom interfaces with @FunctionalInterface to enforce the single abstract method rule.
2. Add default methods for chaining or shared behavior and static methods for reusable factory/utility logic.
3. Implement the custom functional interfaces using concise lambda expressions in main().
4. Invoke abstract, default, and static methods to verify full functionality.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

public class CustomFunctionalInterfaceDemo {

    // Custom functional interface for performing an arithmetic operation on two doubles
    @FunctionalInterface
    interface MathOperation {
        // Single abstract method to compute a result from two operands
        double compute(double a, double b);

        // Default method that computes the result and prints a formatted label
        default void computeAndPrint(String label, double a, double b) {
            double result = compute(a, b);
            System.out.printf("%s (%.1f, %.1f) = %.2f%n", label, a, b, result);
        }

        // Static utility method that returns a standard percentage calculation operation
        static MathOperation percentageOf() {
            return (value, percent) -> (value * percent) / 100.0;
        }
    }

    // Custom functional interface for formatting or transforming messages
    @FunctionalInterface
    interface MessageFormatter {
        // Single abstract method to format an input string
        String format(String message);

        // Default method to chain another MessageFormatter after this one
        default MessageFormatter andThenFormat(MessageFormatter next) {
            return msg -> next.format(this.format(msg));
        }

        // Static utility method to create a prefix-adding MessageFormatter
        static MessageFormatter withPrefix(String prefix) {
            return msg -> prefix + msg;
        }
    }

    public static void main(String[] args) {
        // Implement MathOperation using lambda expressions for addition, division, and power
        MathOperation addition = (a, b) -> a + b;
        MathOperation power = Math::pow;
        // Obtain the percentage operation from the static helper method
        MathOperation percentage = MathOperation.percentageOf();

        // Execute operations using the default helper method
        System.out.println("--- Custom MathOperation Interface ---");
        addition.computeAndPrint("Addition", 15.5, 4.5);
        power.computeAndPrint("Power", 2.0, 5.0);
        percentage.computeAndPrint("Percentage", 250.0, 20.0);

        // Implement MessageFormatter using lambdas and static factory methods
        MessageFormatter trim = String::trim;
        MessageFormatter uppercase = String::toUpperCase;
        MessageFormatter addInfoPrefix = MessageFormatter.withPrefix("[INFO] ");

        // Chain multiple custom formatters via the default andThenFormat() method
        MessageFormatter pipeline = trim.andThenFormat(uppercase).andThenFormat(addInfoPrefix);

        // Apply the composed custom formatter to a sample message
        System.out.println("\n--- Custom MessageFormatter Interface ---");
        String output = pipeline.format("   custom functional interface ready   ");
        System.out.println(output);
    }
}
