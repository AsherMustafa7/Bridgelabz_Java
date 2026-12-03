package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java program to demonstrate two threads concurrently updating a shared AtomicInteger using multiplication and addition operations.

Hint =>
1. Initialize a shared AtomicInteger named sum with initial value 1.
2. Create thread t1 to multiply sum by numbers 1 through 9 using updateAndGet() with an effectively final local variable.
3. Create thread t2 to add numbers 1 through 99 to sum using addAndGet().
4. Start both threads, wait for them with join(), and print the final value of sum.

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// Import AtomicInteger for thread-safe atomic updates on an integer value
import java.util.concurrent.atomic.AtomicInteger;

// Define the main class demonstrating concurrent non-commutative updates on AtomicInteger
public class TwoThreadSumMess12 {
    // Entry point declaring InterruptedException for join()
    public static void main(String[] args) throws InterruptedException {

        // Create a shared AtomicInteger initialized to 1
        AtomicInteger sum = new AtomicInteger(1);

        // Create the first thread that repeatedly multiplies the shared sum
        Thread t1 = new Thread(() -> {
            
            // Loop from 1 to 9
            for (int i = 1; i < 10; i++)    
                {
                // Copy loop index to an effectively final variable for lambda capture
                int multiplier = i; // we need this by the way as we wont be able to change the value or use i sum.updateAndGet(value -> value * i); cause i is chaging
                
                // Print current loop index and current value of sum from T1
                System.out.println("T1: i is " + i+" and sum is " + sum.get());
                // Atomically multiply the current sum by multiplier
                sum.updateAndGet(value -> value * multiplier);
                
            }
        });

        // Create the second thread that repeatedly adds to the shared sum
        Thread t2 = new Thread(() -> {
            // Loop from 1 to 99
            for (int i = 1; i < 100; i++) {
                // Print current loop index and current value of sum from T2
                System.out.println("T2: i is " + i+" and sum is " + sum.get());
                // Atomically add i to the shared sum
                sum.addAndGet(i);
            }
        });

        // Start the first worker thread
        t1.start();
        // Start the second worker thread
        t2.start();

        // Wait for t1 to finish execution
        t1.join();
        // Wait for t2 to finish execution
        t2.join();

        // Print the final combined value of sum
        System.out.println("Final sum: " + sum.get());
    }
}