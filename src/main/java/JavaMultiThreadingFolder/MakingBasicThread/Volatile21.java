package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java program to explore thread visibility with a shared static boolean flag and stopping a worker thread using timed join() and interrupt().

Hint =>
1. Declare a shared static boolean flag running initialized to true.
2. Create a worker thread that loops while running is true, checks for interruption, and counts iterations.
3. Start the worker, sleep briefly on the main thread, and set running to false.
4. Wait up to 5000 ms with worker.join(5000), print "Main finished", and interrupt the worker if still alive.

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// Define the main class demonstrating shared flag visibility and thread interruption
public class Volatile21 {
    // Shared flag controlling the worker loop (non-volatile to observe visibility behavior)
    static  boolean running = true;

    // Entry point declaring InterruptedException for sleep() and join()
    public static void main(String[] args) throws InterruptedException {

        // Create a worker thread that loops until running becomes false or interrupted
        Thread worker = new Thread(() -> {
            // Track the number of loop iterations executed
            int i =0;
            // Continue looping while the shared running flag is true
            while (running) {
                // Keep working
                 // Check whether the worker thread has been interrupted
                 if (Thread.currentThread().isInterrupted()) {
                    // Print a message when interruption is detected
                    System.out.println("Worker noticed interruption");
                    // Exit the worker thread early
                    return;
                }
                // Increment the iteration counter
                i++;
            }
            // Print total iterations completed before the loop stopped
            System.out.println("No of iterations: " + i);
            // Confirm that the worker exited normally
            System.out.println("Worker stopped");
        });

        // Start the worker thread
        worker.start();

        // Let the worker run briefly for 3 milliseconds
        Thread.sleep(3);

        // Signal the worker thread to stop by setting running to false
        running = false;

        // Wait at most 5000 milliseconds for the worker thread to terminate
        worker.join(5000);

        // Print completion message from the main thread
        System.out.println("Main finished");
        // Send an interrupt signal to the worker thread as a fallback
        worker.interrupt();
    }
}