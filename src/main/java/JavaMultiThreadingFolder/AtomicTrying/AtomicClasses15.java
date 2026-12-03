package JavaMultiThreadingFolder.AtomicTrying;

/*
Program to demonstrate concurrent non-synchronized modifications on a shared Student object's integer field by two threads, illustrating why synchronization or atomic classes are needed.

Hint =>
1. Create a Student class with a plain int sum field and arithmetic methods (addToSum, multiplySum).
2. Create two threads that concurrently multiply and add values from 1 to 9 on the same Student instance.
3. Start both threads and use join() inside a try-catch block to wait for completion.
4. Print the final sum after both threads finish.

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// Import AtomicInteger (referenced for studying atomic classes)
import java.util.concurrent.atomic.AtomicInteger;
// Define Student class holding a non-atomic shared sum
class Student {
    // Plain integer field shared across threads without synchronization
    int sum;
    // Constructor to initialize the sum value
    public Student(int sum) {
        // Assign the initial value to sum
        this.sum = sum;
    }
    // Getter method returning the current sum
    public int getSum() {
        // Return the current value of sum
        return sum;
    }
    // Setter method to update the sum directly
    public void setSum(int sum) {
        // Assign the new value to sum
        this.sum = sum;
    }
    // Add the given value to the shared sum
    public void addToSum(int value) {
        // Perform non-atomic compound addition on sum
        this.sum += value;
    }
    // Multiply the shared sum by the given value
    public void multiplySum(int value) {
        // Perform non-atomic compound multiplication on sum
        this.sum *= value;
    }
}
// Main class demonstrating concurrent updates on a shared non-atomic field
public class AtomicClasses15 
{
    // Main entry point of the program
    public static void main(String[] args) 
    {
        // Instantiate a shared Student object initialized with sum = 1
        Student s = new Student(1);
        // Create thread t1 to multiply the shared sum by values 1 through 9
        Thread t1 = new Thread(() -> {
            // Loop from 1 to 9
            for (int i = 1; i < 10; i++) 
            {
                
                // Display the current loop index and sum before multiplication
                System.out.println("T1: i is " + i + " and sum is " + s.getSum());
                
                // Multiply the shared sum by i
                s.multiplySum(i);
            }
        });
        // Create thread t2 to add values 1 through 9 to the shared sum
        Thread t2 = new Thread(() -> {
            // Loop from 1 to 9
            for (int i = 1; i < 10; i++) {
                
                
                // Add i to the shared sum
                s.addToSum(i);
            }
        });
        
        // Start thread t1
        t1.start();
        // Start thread t2 concurrently
        t2.start();
        // Wait for both worker threads to finish
        try
        {
            // Block main thread until t1 completes
            t1.join();
            
            // Block main thread until t2 completes
            t2.join();
            
        }
        // Handle thread interruption during join()
        catch (InterruptedException e) {
            // Print stack trace if interrupted
            e.printStackTrace();
        }
       
        // Output the final sum after both threads have completed
        System.out.println("Final sum: " + s.getSum());
    }
}
