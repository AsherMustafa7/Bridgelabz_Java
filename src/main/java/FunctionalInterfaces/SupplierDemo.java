package FunctionalInterfaces;

/*
4. Write a Java program to demonstrate the Supplier<T> functional interface using get()
to generate lazy default values, random 6-digit OTPs, and fresh object instances.

Hint =>
1. Import java.util.function.Supplier, Random, and LocalTime.
2. Create a helper method that evaluates a Supplier lazily only when a primary value is null or blank.
3. Create a Supplier that generates random 6-digit OTP strings on demand.
4. Create a Supplier that constructs new UserProfile objects when get() is invoked.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.time.LocalTime;
import java.util.Random;
import java.util.function.Supplier;

public class SupplierDemo {

    // Simple immutable-style class representing a user profile
    static class UserProfile {
        private final String username;
        private final String role;

        // Initialize UserProfile with username and role
        UserProfile(String username, String role) {
            this.username = username;
            this.role = role;
        }

        // Return a readable string representation of the profile
        @Override
        public String toString() {
            return "UserProfile{username='" + username + "', role='" + role + "'}";
        }
    }

    // Helper method that invokes the defaultSupplier lazily only when value is null or blank
    private static String getOrDefaultLazy(String value, Supplier<String> defaultSupplier) {
        // Check if the supplied value is already valid
        if (value != null && !value.isBlank()) {
            return value;
        }
        // Compute and return the fallback value only when needed
        return defaultSupplier.get();
    }

    public static void main(String[] args) {
        // Define a lazy default Supplier that announces when it actually executes
        Supplier<String> expensiveDefault = () -> {
            System.out.println("  -> Computing lazy default at " + LocalTime.now());
            return "DEFAULT_CONFIG_VALUE";
        };

        // Case 1: Present value does NOT trigger the Supplier
        System.out.println("With existing value: " + getOrDefaultLazy("CUSTOM_CONFIG", expensiveDefault));
        // Case 2: Null value triggers the Supplier lazily
        System.out.println("With null value: " + getOrDefaultLazy(null, expensiveDefault));

        // Create a Random instance for generating OTP digits
        Random random = new Random();
        // Define a Supplier that produces a random 6-digit OTP on each get() call
        Supplier<String> otpSupplier = () -> String.format("%06d", random.nextInt(1_000_000));

        // Generate and print three random OTPs
        System.out.println("\nGenerated OTPs:");
        for (int i = 1; i <= 3; i++) {
            System.out.println("OTP #" + i + ": " + otpSupplier.get());
        }

        // Define a Supplier that acts as a factory for default guest UserProfile objects
        Supplier<UserProfile> guestProfileFactory = () -> new UserProfile("guest_" + random.nextInt(1000), "VIEWER");

        // Obtain two distinct UserProfile instances using get()
        UserProfile firstGuest = guestProfileFactory.get();
        UserProfile secondGuest = guestProfileFactory.get();

        // Display the generated objects
        System.out.println("\nFactory Objects:");
        System.out.println("First Guest: " + firstGuest);
        System.out.println("Second Guest: " + secondGuest);
    }
}
