package JavaBuiltInFunctions;

/*
2. Write a Java program to demonstrate Java's built-in random number utilities using
   java.util.Random (nextInt, nextDouble, nextBoolean) and Math.random() to generate
   a 6-digit OTP, simulate dice rolls, flip coins, and compute summary statistics.

Hint =>
1. Create a Random instance and demonstrate nextInt(), nextDouble(), and nextBoolean().
2. Generate a 6-digit numeric OTP using Random.nextInt() and a bounded score using Math.random().
3. Simulate multiple 6-sided dice rolls and track frequency, sum, minimum, maximum, and average.
4. Simulate coin flips using nextBoolean() and print clear summary statistics.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.Random;

public class RandomBuiltInFunctions {

    // Generate a 6-digit One-Time Password (OTP) between 100000 and 999999
    public static int generateSixDigitOtp(Random random) {
        // nextInt(900000) yields [0, 899999]; adding 100000 shifts it to [100000, 999999]
        return 100000 + random.nextInt(900000);
    }

    // Generate a random integer in [min, max] using Math.random()
    public static int randomInRangeUsingMath(int min, int max) {
        // Math.random() returns a double in [0.0, 1.0); scale and shift to [min, max]
        return min + (int) (Math.random() * ((max - min) + 1));
    }

    public static void main(String[] args) {
        // Initialize a seeded Random generator for reproducible demonstration output
        Random random = new Random(2026L);

        // Print section header for basic Random and Math.random() outputs
        System.out.println("=== Basic Random Built-In Methods ===");

        // Generate a random integer between 0 (inclusive) and 100 (exclusive)
        int randomInt = random.nextInt(100);
        // Generate a random double between 0.0 (inclusive) and 1.0 (exclusive)
        double randomDouble = random.nextDouble();
        // Generate a random boolean value (true or false)
        boolean randomBool = random.nextBoolean();
        // Generate a random percentage using Math.random()
        double mathRandomSample = Math.random();

        // Display basic generated values
        System.out.println("Random.nextInt(100)     : " + randomInt);
        System.out.printf("Random.nextDouble()     : %.4f%n", randomDouble);
        System.out.println("Random.nextBoolean()    : " + randomBool);
        System.out.printf("Math.random() sample    : %.4f%n", mathRandomSample);

        // Print section header for OTP generation
        System.out.println("\n=== 6-Digit OTP Generation ===");
        for (int i = 1; i <= 3; i++) {
            // Generate and print each 6-digit OTP
            int otp = generateSixDigitOtp(random);
            System.out.println("Generated OTP #" + i + "        : " + otp);
        }

        // Demonstrate bounded random integer generation using Math.random()
        int luckyNumber = randomInRangeUsingMath(1, 50);
        System.out.println("Lucky Number (1-50 via Math.random): " + luckyNumber);

        // Print section header for dice roll simulation and statistics
        System.out.println("\n=== Dice Roll Simulation & Statistics ===");

        // Define number of dice rolls to simulate
        int totalRolls = 20;
        // Track frequency of faces 1 through 6 (index 0 unused for clarity)
        int[] faceCounts = new int[7];
        // Initialize statistics accumulators
        int sum = 0;
        int minRoll = Integer.MAX_VALUE;
        int maxRoll = Integer.MIN_VALUE;

        // Print individual roll results inline
        System.out.print("Dice rolls (" + totalRolls + "): ");
        for (int i = 0; i < totalRolls; i++) {
            // Roll a 6-sided die yielding a value from 1 to 6
            int roll = random.nextInt(6) + 1;
            // Record frequency of the rolled face
            faceCounts[roll]++;
            // Update sum, minimum, and maximum statistics
            sum += roll;
            minRoll = Math.min(minRoll, roll);
            maxRoll = Math.max(maxRoll, roll);
            // Print current roll value
            System.out.print(roll + (i < totalRolls - 1 ? ", " : "\n"));
        }

        // Calculate average roll value
        double averageRoll = (double) sum / totalRolls;

        // Display computed dice statistics
        System.out.println("Sum of rolls            : " + sum);
        System.out.println("Minimum roll            : " + minRoll);
        System.out.println("Maximum roll            : " + maxRoll);
        System.out.printf("Average roll            : %.2f%n", averageRoll);

        // Display frequency distribution for each die face
        System.out.println("Face frequency distribution:");
        for (int face = 1; face <= 6; face++) {
            System.out.println("  Face " + face + ": " + faceCounts[face] + " time(s)");
        }

        // Print section header for coin flip simulation using nextBoolean()
        System.out.println("\n=== Coin Flip Simulation (nextBoolean) ===");

        // Initialize counters for heads and tails
        int totalFlips = 10;
        int headsCount = 0;
        int tailsCount = 0;

        // Simulate coin flips
        for (int i = 0; i < totalFlips; i++) {
            // Treat true as Heads and false as Tails
            if (random.nextBoolean()) {
                headsCount++;
            } else {
                tailsCount++;
            }
        }

        // Display coin flip summary
        System.out.println("Total Flips: " + totalFlips + " | Heads: " + headsCount + " | Tails: " + tailsCount);
    }
}
