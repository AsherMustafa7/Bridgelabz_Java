package JavaMultiThreadingFolder.ChangingNameOFThreadToUnderstandRunAndStart;

/*
Program to demonstrate the difference between calling run() directly and calling start() on a named Thread instance.

Hint =>
1. Create a Runnable task (MyTask) that prints the name of the currently executing thread.
2. Wrap the task in a Thread named "Worker" inside main().
3. Call t.run() directly to observe execution on the main thread.
4. Call t.start() to spawn a new thread and observe execution on the "Worker" thread.

* Author: Asher Mustafa
* Date: 25-10-2026
*/


// Define a Runnable task that reports which thread executes it
class MyTask implements Runnable 
{
    // Override run() to define the task logic
    @Override
    public void run() {
        // Print the name of the thread currently running this method
        System.out.println("Task thread: "+ Thread.currentThread().getName());
    }
}

// Main driver class comparing Thread.run() versus Thread.start()
public class RUNvsSTART7 {
    // Main entry point of the program
    public static void main(String[] args) 
    {
        // Create an instance of the Runnable task
        MyTask task = new MyTask();

        // Create a Thread with the task and give it the custom name "Worker"
        Thread t = new Thread(task, "Worker");

        // Display the name of the main thread
        System.out.println("Main thread: " + Thread.currentThread().getName());

        // Calling run() directly executes on the current (main) thread without starting a new thread
        t.run();

        // Calling start() creates a new thread and invokes run() on the "Worker" thread
        t.start();

        /* we cant do this
        Thread t = new Thread(() -> {
        System.out.println("Working");
        });

        t.start();
        t.start();
        but we can do this
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();
         */
    }
}
