package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java program to demonstrate coordinating worker threads with the main thread using Thread.sleep() and Thread.join(), and printing thread priorities.

Hint =>
1. Create and start a first worker thread that prints numbers 1 to 5.
2. Pause the main thread using Thread.sleep(1000) so the first worker thread can complete.
3. Create and start a second worker thread and call join() so the main thread waits for it to finish.
4. Handle InterruptedException and IllegalThreadStateException appropriately.
5. Print the priorities of both worker threads and the main thread.

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// Define the main class demonstrating sleep, join, and thread priorities
public class JoiningWithTheMainThreadTomakeitWait9 {
    // Entry point of the program
    public static void main(String[] args) {
        // Create the first worker thread using a lambda expression
        Thread t = new Thread(() -> {
            // Loop from 1 to 5 inside the first worker thread
            for (int i = 1; i <= 5; i++) {
                // Print the current worker iteration number
                System.out.println("Worker: " + i);
                
            }
        });

        // Start execution of the first worker thread
        t.start();

        // Print a message from the main thread immediately after starting t
        System.out.println("Main: Done");
        // Try pausing the main thread so the first worker thread can complete
        try
        {
            // Pause the main thread for 1000 milliseconds
            Thread.sleep(1000); 
            /*This line is essential cause without it our output was  
            Main: Done
            Main: Waiting will now wait ------------- for worker thread to finish
            Worker: 1
            Worker: 1
            Worker: 2
            Worker: 2
            Worker: 3
            Worker: 3
            Worker: 4
            Worker: 4
            Worker: 5
            Worker: 5
            Main: Done
            Now listen, for some reason the main is given more priority than the worker thread.
            so as you can see it will execute till it can execute till this line of ----------
            but after that we are doing a join, that cause main to pause before t2 can be over , but now t1 and t2 are having the same priority and as
            you will observe they are running like alternatively in round robin so we go that output, so keep that in mind, we make the 
            main to sleep and that cause the shedular to give contorl to the t1 so that it can finish itself and we didnt really reach t2 till then , after that we came back to the main so we printing -------
            and  then join caused it to wait for t2 now */
        }
        // Catch interruption while the main thread is sleeping
        catch(InterruptedException e)
        {
            // Notify that the thread was interrupted
            System.out.println("Thread was interrupted while waiting.");
        } 
        // Sleep for 1 second to allow the worker thread to finish
        System.out.println("Main: Waiting will now wait ------------- for worker thread to finish");
        // Create a second worker thread using a lambda expression
        Thread t2 = new Thread(() -> {
            
            // Loop from 1 to 5 inside the second worker thread
            for (int i = 1; i <= 5; i++) {
                // Print the current iteration from the second worker thread
                System.out.println("Worker: " + i);
            }
        });
        // Try starting the second worker thread and waiting for it to finish
        try
        {
            // Start the second worker thread
            t2.start();
            // Make the main thread wait until t2 completes
            t2.join();
        }
        // Catch if the thread is started more than once
        catch(IllegalThreadStateException e)
        {
            // Print an error message for an illegal thread state
            System.out.println("Thread has already been started and cannot be started again.");
        }
        // Catch if the main thread is interrupted while waiting on join()
        catch(InterruptedException e)
        {
            // Notify that waiting was interrupted
            System.out.println("Thread was interrupted while waiting.");
        }
        // Print completion message after t2 finishes
        System.out.println("Main: Done");
        // Print the priority of the first worker thread
        System.out.println("Priority of t :"+ t.getPriority());
        // Print the priority of the second worker thread
        System.out.println("Priority of t2 :"+ t2.getPriority());
        // Print the priority of the main thread
        System.out.println("Priority of main :"+ Thread.currentThread().getPriority());
    }
}
