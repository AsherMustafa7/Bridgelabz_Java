package JavaMultiThreadingFolder.CyclicBarriers;

/*
1. Write a Java multithreading program using CyclicBarrier to synchronize three named worker threads
across multiple repeated phases, showing how a CyclicBarrier resets and can be reused in a loop.

Hint =>
1. Create a CyclicBarrier initialized with 3 parties (one for each worker thread).
2. Define a Runnable task that loops 3 times, printing work progress, calling barrier.await(), and continuing once all threads arrive.
3. Handle exceptions by restoring the thread's interrupt status.
4. Start three named threads (Thread-A, Thread-B, Thread-C) running the shared task.

* Author: Asher Mustafa
* Date: 03-11-2026
*/


// Import CyclicBarrier from java.util.concurrent for multi-thread synchronization
import java.util.concurrent.CyclicBarrier;

// Define the main class demonstrating CyclicBarrier reuse across multiple rounds
public class CyclicBarrierNames {
    // Main method serving as the program entry point
    public static void main(String[] args) {
        // Initialize a CyclicBarrier that waits for 3 threads at each synchronization point
        CyclicBarrier barrier = new CyclicBarrier(3);

        // Define the Runnable task executed by each worker thread
        Runnable task = () -> {
            // Wrap barrier operations in a try-catch block to handle interruption or broken barrier exceptions
            try {
                // Repeat the work-and-synchronize cycle 3 times to demonstrate barrier reuse
                for (int i = 0; i < 3; i++) 
                {
                 
                // Get the current thread's assigned name
                String name = Thread.currentThread().getName();

                // Log that the current thread is performing work for iteration i
                System.out.println(name + " is working "+i);
                

                // Log that the current thread has arrived at the barrier for iteration i
                System.out.println(name + " reached the barrier "+i);
                // Block until all 3 threads call await(), then release them together
                barrier.await();

                // Log that the current thread is proceeding past the barrier for iteration i
                System.out.println(name + " continues after the barrier "+i);
            }

            } 
            // Catch InterruptedException or BrokenBarrierException
            catch (Exception e) 
            {
                // Restore the interrupted status of the current thread
                Thread.currentThread().interrupt();
            }
            
        };

        // Create and start worker Thread-A
        new Thread(task, "Thread-A").start();
        // Create and start worker Thread-B
        new Thread(task, "Thread-B").start();
        // Create and start worker Thread-C
        new Thread(task, "Thread-C").start();
    }
}