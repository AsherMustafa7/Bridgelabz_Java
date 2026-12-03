package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java program to print a greeting from the main thread and display the current thread's name.

Hint =>
1. Print a message from inside the main method.
2. Call Thread.currentThread().getName() to retrieve and print the name of the executing thread.

* Author: Asher Mustafa
* Date: 25-10-2026
*/

// Define the main class to inspect the default main thread
public class ThreadFIlemain1 
{
    // Entry point of the program
    public static void main(String[] args) 
    {
        
    
        // Print a greeting message from the main thread
        System.out.println("hello mi am main");
        // Retrieve and print the name of the currently executing thread
        System.out.println("current thread name is: "+Thread.currentThread().getName());
    }    
}
