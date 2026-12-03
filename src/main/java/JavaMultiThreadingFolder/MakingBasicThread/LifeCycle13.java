package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java program to demonstrate basic thread lifecycle states (NEW and TERMINATED) before starting and after joining a worker thread.

Hint =>
1. Create a Thread instance with a simple task using a lambda expression.
2. Print the thread's state using getState() before calling start() (NEW).
3. Start the thread and call join() to wait for its completion.
4. Print the thread's state after join() completes (TERMINATED).

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// Define the main class to observe basic thread lifecycle states
public class LifeCycle13 {
    // Entry point declaring InterruptedException for join()
    public static void main(String[] args) throws InterruptedException {

        // Create a new worker thread with a lambda task
        Thread t = new Thread(() -> {
            // Print a message when the worker thread runs
            System.out.println("Worker is executing");
        });

        // Print the thread state before starting it (expected: NEW)
        System.out.println("Before start: " + t.getState());

        // Start execution of the worker thread
        t.start();

        // Wait for the worker thread to finish executing
        t.join();

        // Print the thread state after completion (expected: TERMINATED)
        System.out.println("After join: " + t.getState());
    }
}
