package FunctionalInterfaces;

/*
5. Write a Java program to demonstrate BiFunction<T, U, R> and BiPredicate<T, U> functional interfaces
operating on pairs of inputs with chaining via andThen(), and(), or(), and negate().

Hint =>
1. Import java.util.function.BiFunction, BiPredicate, and Function.
2. Define BiPredicate instances to validate pairs of inputs such as user credentials and numeric bounds.
3. Combine BiPredicates using and(), or(), and negate().
4. Define BiFunction instances to calculate discounted prices and format summaries, chaining with andThen().

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Function;

public class BiFunctionAndBiPredicateDemo {

    public static void main(String[] args) {
        // Define a BiPredicate to verify whether a username is valid (non-empty and >= 4 chars)
        BiPredicate<String, String> isValidUsername = (user, pass) -> user != null && user.length() >= 4;
        // Define a BiPredicate to verify whether a password is strong (at least 6 chars and contains a digit)
        BiPredicate<String, String> isStrongPassword = (user, pass) -> pass != null
                && pass.length() >= 6
                && pass.chars().anyMatch(Character::isDigit);

        // Combine both credential checks using BiPredicate.and()
        BiPredicate<String, String> canRegister = isValidUsername.and(isStrongPassword);
        // Negate the combined BiPredicate to detect invalid registrations
        BiPredicate<String, String> isRejected = canRegister.negate();

        // Test credential pairs using BiPredicate.test()
        System.out.println("--- BiPredicate Credential Checks ---");
        System.out.println("('asher', 'pass123') valid? " + canRegister.test("asher", "pass123"));
        System.out.println("('al', 'weak') valid? " + canRegister.test("al", "weak"));
        System.out.println("('al', 'weak') rejected? " + isRejected.test("al", "weak"));

        // Define a BiPredicate checking if the sum of two numbers is even
        BiPredicate<Integer, Integer> isSumEven = (a, b) -> (a + b) % 2 == 0;
        // Define a BiPredicate checking if the first number is greater than the second
        BiPredicate<Integer, Integer> isFirstGreater = (a, b) -> a > b;

        // Combine numeric BiPredicates using or()
        BiPredicate<Integer, Integer> evenSumOrFirstGreater = isSumEven.or(isFirstGreater);
        System.out.println("(7, 4) sum even OR first > second? " + evenSumOrFirstGreater.test(7, 4));

        // Define a BiFunction that computes the final price given base price and discount percentage
        BiFunction<Double, Double, Double> applyDiscount = (price, discountPercent) ->
                price - (price * discountPercent / 100.0);

        // Define a Function that formats a numeric price into a currency string
        Function<Double, String> formatCurrency = amount -> String.format("Final Payable Amount: $%.2f", amount);

        // Chain BiFunction with Function using andThen()
        BiFunction<Double, Double, String> calculateAndFormat = applyDiscount.andThen(formatCurrency);

        // Apply the BiFunction and chained pipeline to sample price/discount pairs
        System.out.println("\n--- BiFunction Calculations ---");
        System.out.println("Raw discounted price (1000, 15%): " + applyDiscount.apply(1000.0, 15.0));
        System.out.println(calculateAndFormat.apply(1000.0, 15.0));
        System.out.println(calculateAndFormat.apply(250.0, 10.0));

        // Define a BiFunction that builds a formatted full label from first name and role
        BiFunction<String, String, String> buildBadge = (name, role) -> name.toUpperCase() + " [" + role + "]";
        System.out.println("Employee Badge: " + buildBadge.apply("Asher", "Engineer"));
    }
}
