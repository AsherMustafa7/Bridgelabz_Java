package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java program to observe a named worker thread transitioning through NEW, RUNNABLE, TIMED_WAITING, and TERMINATED lifecycle states.

Hint =>
1. Create a named Thread ("Worker Bro") that prints its state before and after sleeping for 2000 ms.
2. Print the worker thread's state before starting it (NEW).
3. Start the worker thread, pause the main thread for 200 ms, and inspect the worker's state (TIMED_WAITING).
4. Wait for the worker thread to finish using join() and print its final state (TERMINATED).

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// Define the main class demonstrating full thread lifecycle state transitions
public class ThreadLifeCycle17 {
    // Entry point declaring InterruptedException for sleep() and join()
    public static void main(String[] args) throws InterruptedException {

        // Create a named worker thread with a lambda task
        Thread t = new Thread(() -> {
            // Try sleeping inside the worker thread
            try {
                // Announce that the worker thread has started running
                System.out.println("Worker is running");
                // Print the worker thread's state while actively running (RUNNABLE)
                System.out.println(Thread.currentThread().getName() + " State 4: " + Thread.currentThread().getState());
                // Put the worker thread into TIMED_WAITING state for 2000 ms
                Thread.sleep(2000);
                // Print the worker thread's state right after waking up (RUNNABLE)
                System.out.println(Thread.currentThread().getName() + " State 5: " + Thread.currentThread().getState());
                // Announce that the worker finished sleeping
                System.out.println("Worker finished sleeping");
            // Handle InterruptedException if the sleeping worker is interrupted
            } catch (InterruptedException e) {
                // Restore the thread's interrupted status
                Thread.currentThread().interrupt();
            }
        },"Worker Bro");

        // Print the worker's state from the main thread before calling start() (NEW)
        System.out.println(Thread.currentThread().getName() + " State 1: " + t.getState());

        // Start execution of the worker thread
        t.start();

        // Pause the main thread briefly so the worker can enter sleep()
        Thread.sleep(200);

        // Print the worker's state while it is sleeping (expected: TIMED_WAITING)
        System.out.println(Thread.currentThread().getName() + " State 2: " + t.getState());

        // Wait for the worker thread to finish execution
        t.join();

        // Print the worker's state after completion (expected: TERMINATED)
        System.out.println(Thread.currentThread().getName() + " State 3: " + t.getState());
    }
}