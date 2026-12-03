package JavaMultiThreadingFolder.CreatingThreadClassExtending;

/*
Program to create and run a custom thread by extending the Thread class and overriding its run() method.

Hint =>
1. Create a subclass MyThread extending Thread and override run() with print statements.
2. Instantiate MyThread inside main().
3. Call t.start() to execute MyThread concurrently with the main thread.
4. Print a message from the main thread to observe concurrent execution.

* Author: Asher Mustafa
* Date: 25-10-2026
*/


// Define a custom thread subclass by extending Thread
class MyThread extends Thread
{
    // Override run() to specify the code executed by the new thread
    @Override
    public void run()
    {
        // Print first message from the worker thread
        System.out.println("Hello from A");
        // Print second message from the worker thread
        System.out.println("Hello from B");
    }
}
// Main class demonstrating thread creation via inheritance
public class ExtendingTheThreadClass5 {
    // Main entry point of the program
    public static void main(String[] args) 
    {
        // Create a new instance of MyThread
        MyThread t = new MyThread();
        // Start the thread so its run() method executes concurrently
        t.start();
        // Print a message from the main thread
        System.out.println("Hello from C");
    }
}
