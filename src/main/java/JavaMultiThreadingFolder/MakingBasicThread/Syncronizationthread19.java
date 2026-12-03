package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java program to demonstrate thread-safe concurrent increments using a synchronized Counter instance shared by two threads.

Hint =>
1. Instantiate a shared Counter object with a synchronized increment() method.
2. Create two threads that each increment the counter 100,000 times.
3. Start both threads and call join() so the main thread waits for both to complete.
4. Print the final count (200,000) to confirm no updates were lost.

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// class Counter {
//     private int count = 0;

//     public synchronized void increment() {
//         count++;
//     }

//     public int getCount() {
//         return count;
//     }
// }

// Define the main class demonstrating instance-level synchronized counting
public class Syncronizationthread19 {
    // Entry point declaring InterruptedException for join()
    public static void main(String[] args) throws InterruptedException {
        // Create a shared synchronized Counter instance
        Counter counter = new Counter();

        // Create the first thread to increment the counter 100,000 times
        Thread t1 = new Thread(() -> {
            // Loop 100,000 times
            for (int i = 0; i < 100000; i++) {
                // Increment the synchronized counter safely
                counter.increment();
            }
        });

        // Create the second thread to increment the counter 100,000 times
        Thread t2 = new Thread(() -> {
            // Loop 100,000 times
            for (int i = 0; i < 100000; i++) {
                // Increment the synchronized counter safely
                counter.increment();
            }
        });

        // Start the first worker thread
        t1.start();
        // Start the second worker thread
        t2.start();

        // Wait for the first worker thread to finish
        t1.join();
        // Wait for the second worker thread to finish
        t2.join();

        // Print the final count after both threads finish
        System.out.println(counter.getCount());
    }
}