package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java program to demonstrate that calling run() directly on a Thread executes synchronously on the main thread rather than starting a new thread.

Hint =>
1. Create a Thread with a lambda that prints "Hello from A" and "Hello from B".
2. Call t.run() directly instead of t.start().
3. Print "Hello from C" afterward and observe deterministic sequential execution.

* Author: Asher Mustafa
* Date: 25-10-2026
*/

// Define the main class demonstrating direct invocation of run()
public class TheadUsingRun3 
{
    // Entry point of the program
    public static void main(String[] args) 
    {
        // Create a Thread object with a lambda task that prints A and B
        Thread t = new Thread(()->{System.out.println("Hello from A"); System.out.println("Hello from B"); });
        // Call run() directly on the current thread instead of starting a new thread
        t.run();
        // Print message C after run() finishes executing sequentially
        System.out.println("Hello from C");
       
    }
}