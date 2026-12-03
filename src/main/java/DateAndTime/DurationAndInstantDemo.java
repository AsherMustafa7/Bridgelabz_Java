package DateAndTime;

/*
7. Write a Java program to demonstrate Instant and Duration.between() by capturing UTC timestamps to measure code
   execution elapsed time and performing Duration arithmetic such as adding, subtracting, multiplying, and dividing
   time durations.

Hint =>
1. Import Instant and Duration from the java.time package.
2. Capture start and end timestamps with Instant.now() around a sample computation loop.
3. Compute elapsed execution time using Duration.between(start, end) and inspect milliseconds and nanoseconds.
4. Create custom Duration values using Duration.ofMinutes(), Duration.ofSeconds(), and Duration.ofHours().
5. Perform arithmetic with plusMinutes(), minusSeconds(), multipliedBy(), and dividedBy(), and print all results.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.time.Duration;
import java.time.Instant;

public class DurationAndInstantDemo {
    public static void main(String[] args) {
        // Capture the start timestamp in UTC using Instant.now()
        Instant startInstant = Instant.now();

        // Run a sample CPU-bound workload (summing squares) to measure elapsed execution time
        long sum = 0;
        for (int i = 1; i <= 2_000_000; i++) {
            sum += (long) i * i;
        }

        // Capture the end timestamp immediately after the loop finishes
        Instant endInstant = Instant.now();

        // Calculate the exact elapsed duration between startInstant and endInstant
        Duration elapsedTime = Duration.between(startInstant, endInstant);

        // Display execution measurement results
        System.out.println("=== Execution Time Measurement ===");
        System.out.println("Start Instant (UTC): " + startInstant);
        System.out.println("End Instant (UTC):   " + endInstant);
        System.out.println("Computed Sum:        " + sum);
        System.out.println("Elapsed Millis:      " + elapsedTime.toMillis() + " ms");
        System.out.println("Elapsed Nanos:       " + elapsedTime.toNanos() + " ns");

        // Create two sample Instant timestamps separated by a known interval
        Instant jobStart = Instant.parse("2026-12-03T08:00:00Z");
        Instant jobFinish = Instant.parse("2026-12-03T10:42:35Z");
        // Compute the Duration between the two job timestamps
        Duration jobDuration = Duration.between(jobStart, jobFinish);

        // Print the job duration breakdown
        System.out.println("\n=== Job Duration Breakdown ===");
        System.out.println("Job Start:       " + jobStart);
        System.out.println("Job Finish:      " + jobFinish);
        System.out.println("ISO Duration:    " + jobDuration);
        System.out.println("Total Hours:     " + jobDuration.toHours());
        System.out.println("Total Minutes:   " + jobDuration.toMinutes());
        System.out.println("Total Seconds:   " + jobDuration.getSeconds());

        // Perform Duration arithmetic operations (immutable results)
        Duration baseTimeout = Duration.ofMinutes(5).plusSeconds(30);
        Duration extendedTimeout = baseTimeout.plusMinutes(2).plusSeconds(15);
        Duration reducedTimeout = extendedTimeout.minusSeconds(45);
        Duration doubledTimeout = baseTimeout.multipliedBy(2);
        Duration halvedTimeout = baseTimeout.dividedBy(2);

        // Display all Duration arithmetic results
        System.out.println("\n=== Duration Arithmetic ===");
        System.out.println("Base Timeout:      " + baseTimeout + " (" + baseTimeout.getSeconds() + "s)");
        System.out.println("Extended Timeout:  " + extendedTimeout + " (" + extendedTimeout.getSeconds() + "s)");
        System.out.println("Reduced Timeout:   " + reducedTimeout + " (" + reducedTimeout.getSeconds() + "s)");
        System.out.println("Doubled Timeout:   " + doubledTimeout + " (" + doubledTimeout.getSeconds() + "s)");
        System.out.println("Halved Timeout:    " + halvedTimeout + " (" + halvedTimeout.getSeconds() + "s)");
    }
}
