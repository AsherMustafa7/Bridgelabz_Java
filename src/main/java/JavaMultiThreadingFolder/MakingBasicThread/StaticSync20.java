package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java program to demonstrate static synchronization where two threads operate on separate instances of StaticSyncCounter but share a class-level lock and static counter.

Hint =>
1. Create two separate instances of StaticSyncCounter.
2. Create two threads that each call increment() 100,000 times on their respective instances.
3. Start both threads and wait for them to finish using join().
4. Print the final shared static count to verify thread-safe class-level synchronization.

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// Define the main class demonstrating class-level static synchronization
public class StaticSync20 
{
    // Entry point of the program
    public static void main(String[] args)
    {
        // Create the first StaticSyncCounter instance
        StaticSyncCounter counter1 = new StaticSyncCounter();
        // Create the second StaticSyncCounter instance
        StaticSyncCounter counter2 = new StaticSyncCounter();
        // look the methord is static so we should call it with StaticSyncCounter.increment()
        // just know the memory is still syncronised among the object so eevn if we have different object they will update
        // the same memory
        // Create the first thread to increment the static counter 100,000 times via counter1
        Thread t1 = new Thread(() -> {
            // Loop 100,000 times
            for (int i = 0; i < 100000; i++) {
                // Call the static synchronized increment method
                counter1.increment();
            }
        });

        // Create the second thread to increment the static counter 100,000 times via counter2
        Thread t2 = new Thread(() -> {
            // Loop 100,000 times
            for (int i = 0; i < 100000; i++) {
                // Call the static synchronized increment method
                counter2.increment();
            }
        });

        // Start the first thread
        t1.start();
        // Start the second thread
        t2.start();
        // Wait for both worker threads to complete
        try {
            // Wait for t1 to finish
            t1.join();
            // Wait for t2 to finish
            t2.join();
        // Handle InterruptedException if waiting is interrupted
        } catch (InterruptedException e) {
            // Print the stack trace of the exception
            e.printStackTrace();
        }
       

        // Print the final synchronized static count (expected: 200000)
        System.out.println("Final count: " + counter1.getCount());
    }
}
