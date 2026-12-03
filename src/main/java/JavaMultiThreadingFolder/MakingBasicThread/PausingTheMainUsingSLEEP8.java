package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java program to pause the main thread using sleep() so that a worker thread finishes printing before the main thread continues.

Hint =>
1. Create a worker thread that prints two statements ("Hello from A" and "Hello from B").
2. Start the worker thread using start().
3. Pause the main thread briefly using Thread.currentThread().sleep(10) inside a try-catch block.
4. Print "Hello from C" from the main thread after waking up.

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// Define the main class demonstrating pausing the main thread with sleep()
public class PausingTheMainUsingSLEEP8 
{
    // Entry point of the program
    public static void main(String[] args) 
    {
        // Create a worker thread that prints messages A and B
        Thread t = new Thread(()->
        {System.out.println("Hello from A"); 
        // Print the second message from the worker thread
        System.out.println("Hello from B"); 
        });
        // Start execution of the worker thread
        t.start();
        // Try pausing the main thread for 10 milliseconds
        try {
            // Put the current (main) thread to sleep for 10 ms
            Thread.currentThread().sleep(10);
        // Handle InterruptedException if the sleeping thread is interrupted
        } catch (InterruptedException e) {
            // Print the stack trace if an interruption occurs
            e.printStackTrace();
        }
        // Print message C from the main thread after sleeping
        System.out.println("Hello from C");
       
    }
}
// we get
// Hello from A
// Hello from B
// Hello from C
// cause we pause the main before it hit the print statement of C so the thread t get a chance to run and finish its execution before main thread print C