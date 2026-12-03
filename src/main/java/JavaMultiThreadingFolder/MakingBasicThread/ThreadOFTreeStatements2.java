package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java program to demonstrate concurrent interleaving between a worker thread printing two statements and the main thread printing a third statement.

Hint =>
1. Create a worker thread that prints "Hello from A" followed by "Hello from B".
2. Start the worker thread using start() so it runs concurrently with main.
3. Print "Hello from C" from the main thread and observe how output order can interleave while preserving A before B.

* Author: Asher Mustafa
* Date: 25-10-2026
*/

// Define the main class demonstrating concurrent thread scheduling
public class ThreadOFTreeStatements2 
{
    // Entry point of the program
    public static void main(String[] args) 
    {
        // Create a worker thread with a lambda printing A then B
        Thread t = new Thread(()->
        {System.out.println("Hello from A"); 
        // Print the second statement in order within the worker thread
        System.out.println("Hello from B"); 
        });
        // Start the worker thread to execute concurrently with the main thread
        t.start();
        
        // Print message C from the main thread concurrently
        System.out.println("Hello from C");
       
    }
}
// What I want to show is that depending on the main thread or the thread t we will have the sequence of output , it can be A, B ,c or C,B ,A or A, C ,B like that.
// Do note that thread preserve the order of there own statements SO A and B is fixed order of execution meaning B always come after A even in (A,C,B) when C is in the middle cause the
// scheduler decided to pause the thread t, but C can be Anywhere.