package JavaMultiThreadingFolder.MakingBasicThread;

/*
Program to submit a Callable task to an ExecutorService and retrieve its computed result asynchronously using a Future.

Hint =>
1. Define a Callable<Integer> task that sleeps briefly and returns a computed integer.
2. Create a single-thread ExecutorService using Executors.newSingleThreadExecutor().
3. Submit the Callable task to obtain a Future<Integer> handle while main continues running.
4. Retrieve the result with future.get() and shut down the executor with e.shutdown().

* Author: Asher Mustafa
* Date: 27-10-2026
*/


// Import Callable for defining tasks that return a value
import java.util.concurrent.Callable;
// Import ExecutorService for managing asynchronous task execution
import java.util.concurrent.ExecutorService;
// Import Executors factory utility for creating thread pools
import java.util.concurrent.Executors;
// Import Future to hold and retrieve the result of an asynchronous computation
import java.util.concurrent.Future;

// Main class demonstrating Callable, ExecutorService, Executors, and Future
public class CallableExecuterServiceExecutorsFuture11 {
    // Main entry point declaring Exception for Future.get()
    public static void main(String[] args) throws Exception {

        // 1. Define a task that returns an integer.
        // Create a Callable lambda that simulates work and returns 10 + 20
        Callable<Integer> task = () -> {
            // Print the name of the executor's worker thread executing the calculation
            System.out.println("Calculating in: "
                    + Thread.currentThread().getName());

            // Pause the worker thread for 2 seconds to simulate a long calculation
            Thread.sleep(2000);

            // Return the computed sum back to the caller via Future
            return 10 + 20;
        };

        // 2. Create an executor that manages a worker thread.
        // Instantiate a single-threaded ExecutorService
        ExecutorService e = Executors.newSingleThreadExecutor();

        // 3. Submit the task for execution.
        // Submit the Callable task asynchronously and capture its Future handle
        Future<Integer> future = e.submit(task);

        // Confirm on the main thread that the task was submitted
        System.out.println("Task submitted.");
        // Show that the main thread remains free to do other work before calling get()
        System.out.println("Main can do other work here.");

        // 4. Retrieve the result. This waits if the task isn't finished.
        // Block until the Callable finishes and retrieve its return value
        int result = future.get();

        // Print the computed result returned by the Future
        System.out.println("Result: " + result);

        // 5. Tell the executor we don't need to submit more tasks.
        // Gracefully shut down the ExecutorService so the JVM can exit
        e.shutdown();
    }
}

// what is the differnce then, i mean the thread also kind of executes tasks right? so like what is this executor different, you said the main can do it taks while the executor 
// will executes its own, but i guess just the thread also does the same thing right? 