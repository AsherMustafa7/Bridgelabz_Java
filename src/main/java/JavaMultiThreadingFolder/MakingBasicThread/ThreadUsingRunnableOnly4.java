package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java program to create and start threads using the Runnable interface via both an anonymous inner class and a lambda expression.

Hint =>
1. Create a Runnable task using an anonymous inner class overriding run() to print messages A and B.
2. Wrap the Runnable in a Thread object and start it.
3. Create a second Runnable task using a lambda expression to print messages C and D.
4. Wrap the second Runnable in another Thread object and start it.

* Author: Asher Mustafa
* Date: 25-10-2026
*/

// Define the main class demonstrating Runnable creation with anonymous class and lambda
public class ThreadUsingRunnableOnly4 {
    // Entry point of the program
    public static void main(String[] args) {

        // Define a Runnable task using an anonymous inner class
        Runnable task = new Runnable() {
            // Override the run() method to define the thread's work
            @Override
            public void run() {
                // Print message A from the first thread
                System.out.println("Hello from A");
                // Print message B from the first thread
                System.out.println("Hello from B");
            }
        };

        // Pass the first Runnable task into a Thread object
        Thread t = new Thread(task);
        // Start the first thread
        t.start();
        // Print an informational message about using lambda syntax
        System.out.println("We can also use this syntax to create a thread using lambda expression");
        // Define a second Runnable task concisely using a lambda expression
        Runnable task2 = () -> {
            // Print message C from the second thread
            System.out.println("Hello from C");
            // Print message D from the second thread
            System.out.println("Hello from D");
        };
        // Pass the second Runnable task into a new Thread object
        Thread t2 = new Thread(task2);
        // Start the second thread
        t2.start();
    }
}

