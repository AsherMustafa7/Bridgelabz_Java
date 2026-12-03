package JavaBuiltInFunctions;

/*
4. Write a Java program to compute the Greatest Common Divisor (GCD), Least Common
   Multiple (LCM), and verify prime numbers using built-in BigInteger.gcd(),
   BigInteger.isProbablePrime(), Math.abs(), and Math.sqrt() functions.

Hint =>
1. Convert integer inputs to BigInteger using BigInteger.valueOf() and compute GCD via BigInteger.gcd().
2. Compute LCM using the relation |a * b| / gcd(a, b) with Math.abs() to handle negative values cleanly.
3. Check primality of numbers using BigInteger.isProbablePrime(certainty).
4. Cross-verify smaller integers with a deterministic trial-division helper bounded by Math.sqrt().

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.math.BigInteger;

public class GcdLcmAndPrimeBuiltIn {

    // Compute GCD of two integers using BigInteger.gcd()
    public static long computeGcd(long a, long b) {
        // Convert primitive longs to BigInteger instances
        BigInteger first = BigInteger.valueOf(a);
        BigInteger second = BigInteger.valueOf(b);
        // BigInteger.gcd() always returns a non-negative greatest common divisor
        return first.gcd(second).longValue();
    }

    // Compute LCM of two integers using Math.abs() and GCD
    public static long computeLcm(long a, long b) {
        // LCM with zero is defined as 0
        if (a == 0 || b == 0) {
            return 0;
        }
        // Compute GCD first to prevent overflow by dividing before multiplying
        long gcd = computeGcd(a, b);
        // Use Math.abs() to ensure a non-negative LCM even when inputs are negative
        return Math.abs((a / gcd) * b);
    }

    // Verify primality deterministically up to Math.sqrt(n)
    public static boolean isPrimeUsingSqrt(int n) {
        // Numbers less than 2 are not prime
        if (n < 2) {
            return false;
        }
        // Compute integer upper bound using built-in Math.sqrt()
        int limit = (int) Math.sqrt(n);
        // Check divisors from 2 through sqrt(n)
        for (int divisor = 2; divisor <= limit; divisor++) {
            if (n % divisor == 0) {
                return false;
            }
        }
        // No divisor found; number is prime
        return true;
    }

    public static void main(String[] args) {
        // Print section header for GCD and LCM calculations
        System.out.println("=== GCD and LCM (BigInteger.gcd & Math.abs) ===");

        // Define sample integer pairs including a negative number to show Math.abs() handling
        long[][] pairs = {
                {48, 18},
                {21, 6},
                {-36, 60},
                {17, 13}
        };

        // Compute and display GCD and LCM for each pair
        for (long[] pair : pairs) {
            long a = pair[0];
            long b = pair[1];
            long gcd = computeGcd(a, b);
            long lcm = computeLcm(a, b);
            System.out.printf("Pair (%d, %d) -> GCD: %d, LCM: %d%n", a, b, gcd, lcm);
        }

        // Print section header for prime checking
        System.out.println("\n=== Prime Number Check (BigInteger.isProbablePrime & Math.sqrt) ===");

        // Prepare sample integers for primality verification
        int[] candidates = {1, 2, 17, 25, 97, 100, 7919};

        // Check each number with both BigInteger.isProbablePrime() and Math.sqrt() helper
        for (int number : candidates) {
            // Convert integer to BigInteger and test with high certainty (20)
            boolean probablePrime = BigInteger.valueOf(number).isProbablePrime(20);
            // Cross-check with deterministic sqrt-bounded trial division
            boolean exactPrime = isPrimeUsingSqrt(number);
            // Display both results side by side
            System.out.printf("Number %4d -> isProbablePrime: %-5b | sqrt check: %-5b%n",
                    number, probablePrime, exactPrime);
        }

        // Demonstrate BigInteger.isProbablePrime() on a large prime beyond int range
        BigInteger largePrime = new BigInteger("1000000007");
        System.out.println("\nLarge BigInteger " + largePrime + " isProbablePrime(20): "
                + largePrime.isProbablePrime(20));
    }
}
