package JavaMultiThreadingFolder.MakingBasicThread;

/*
Program to implement a Callable<String> using a lambda expression and invoke its call() method inside a Thread.

Hint =>
1. Define a Callable<String> lambda that returns a greeting string.
2. Create a Thread whose Runnable lambda invokes c.call() inside a try-catch block.
3. Print the returned string and handle any checked Exception thrown by call().
4. Start the thread with t.start().

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// Import Callable functional interface from java.util.concurrent
import java.util.concurrent.Callable;
// Main class demonstrating basic Callable invocation inside a Thread
public class CallableImplementation10 
{
    // Main entry point of the program
    public static void main(String[] args) 
    {
        // Define a Callable task that returns a String result
        Callable<String> c = ()->{
        // Return the greeting message when call() is executed
        return "Hello from A";
        };
        
        // Create a Thread that wraps the Callable invocation in a Runnable lambda
        Thread t = new Thread(()->{
            // Handle checked Exception declared by Callable.call()
            try {
                // Execute the Callable and print its returned String
                System.out.println(c.call());
            // Catch any exception thrown during call() execution
            } catch (Exception e) {
                // Print the exception stack trace
                e.printStackTrace();
            }
        });
        // Start the thread to execute the Callable task
        t.start();
        }
   
}
