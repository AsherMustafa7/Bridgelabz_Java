package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java program to demonstrate a race condition when two threads concurrently increment a shared unsynchronized counter.

Hint =>
1. Instantiate a shared NoSYncCounter object.
2. Create two threads that each increment the counter 100,000 times.
3. Start both threads and wait for both to finish using join().
4. Print the final count to observe potential lost updates due to lack of synchronization.

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// public class NoSYncCounter {
//     private int count = 0;

//     public  void increment() {
//         count++;
//     }

//     public int getCount() {
//         return count;
//     }
// }


// Define the main class demonstrating an unsynchronized race condition
public class NOSyncronization18 {
    // Entry point declaring InterruptedException for join()
    public static void main(String[] args) throws InterruptedException {
        // Create a shared unsynchronized counter instance
        NoSYncCounter counter = new NoSYncCounter();

        // Create the first thread to increment the counter 100,000 times
        Thread t1 = new Thread(() -> {
            // Loop 100,000 times
            for (int i = 0; i < 100000; i++) {
                // Increment the shared counter without synchronization
                counter.increment();
            }
        });

        // Create the second thread to increment the counter 100,000 times
        Thread t2 = new Thread(() -> {
            // Loop 100,000 times
            for (int i = 0; i < 100000; i++) {
                // Increment the shared counter without synchronization
                counter.increment();
            }
        });

        // Start the first thread
        t1.start();
        // Start the second thread
        t2.start();

        // Wait for the first thread to complete
        t1.join();
        // Wait for the second thread to complete
        t2.join();

        // Print the resulting count (often less than 200,000 due to race conditions)
        System.out.println(counter.getCount());
    }
}