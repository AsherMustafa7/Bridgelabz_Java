package JavaMultiThreadingFolder.MakingBasicThread;

/*
Program to demonstrate daemon threads in Java and how the JVM terminates them automatically once all non-daemon (user) threads finish.

Hint =>
1. Create a background thread running an infinite loop that prints a status message every 500 ms.
2. Mark the thread as a daemon thread using background.setDaemon(true) before starting it.
3. Start the daemon thread and let the main thread sleep for 1200 ms.
4. Print a completion message from the main thread and observe that the JVM exits even though the daemon loop is infinite.

* Author: Asher Mustafa
* Date: 27-10-2026
*/


// Main class demonstrating daemon thread lifecycle behavior
public class Dameonsthreads17 {
    // Main entry point declaring InterruptedException for Thread.sleep()
    public static void main(String[] args) throws InterruptedException {

        // Create a background thread that executes an infinite periodic task
        Thread background = new Thread(() -> {
            // Continuously run until interrupted or until the JVM exits
            while (true) {
                // Print status message from the background daemon thread
                System.out.println("Background task running");

                // Pause for 500 milliseconds between iterations
                try {
                    // Sleep for half a second
                    Thread.sleep(500);
                // Handle interruption if the thread is interrupted while sleeping
                } catch (InterruptedException e) {
                    // Restore the thread's interrupted status
                    Thread.currentThread().interrupt();
                    // Exit the thread cleanly
                    return;
                }
            }
        });

        // Mark the thread as a daemon thread so it does not prevent JVM shutdown
        background.setDaemon(true);
        // if you dont do this then it will keep executing even after the main thread is over
        // Start the daemon background thread
        background.start();

        // Pause the main thread for 1.2 seconds so the daemon thread can run a few times
        Thread.sleep(1200);

        // Print final message before the main (non-daemon) thread terminates
        System.out.println("Main thread is finishing");
    }
}