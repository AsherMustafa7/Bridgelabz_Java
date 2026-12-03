package JavaMultiThreadingFolder.ThreadLifeCyle;

/*
Write a Java program to observe thread lifecycle states while two worker threads concurrently modify a shared Student object's sum field.

Hint =>
1. Define a Student class with a sum field and methods to get, set, add to, and multiply sum.
2. Create two threads t1 (multiplying sum) and t2 (adding to sum and inspecting t1's state).
3. Print both threads' states before starting them, start both threads, and wait for them using join().
4. Print their states after joining along with the final computed sum.

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// Import AtomicInteger (unused import retained as part of the original file)
import java.util.concurrent.atomic.AtomicInteger;
// Define a Student class holding a shared mutable integer sum
class Student {
    // Store the shared sum value
    int sum;
    // Constructor to initialize sum with a starting value
    public Student(int sum) {
        // Assign the initial value to sum
        this.sum = sum;
    }
    // Return the current value of sum
    public int getSum() {
        // Return sum
        return sum;
    }
    // Update sum to a new value
    public void setSum(int sum) {
        // Assign the provided value to sum
        this.sum = sum;
    }
    // Add the given value to sum
    public void addToSum(int value) {
        // Increase sum by value
        this.sum += value;
    }
    // Multiply sum by the given value
    public void multiplySum(int value) {
        // Multiply sum by value
        this.sum *= value;
    }
}
// Define the main class demonstrating thread lifecycle states with two concurrent threads
public class LifeCycle14 
{
    // Entry point of the program
    public static void main(String[] args) 
    {
        // Create a shared Student object with initial sum 1
        Student s = new Student(1);
        // Create thread t1 to multiply the shared sum by 1 through 9
        Thread t1 = new Thread(() -> {
            // Loop from 1 to 9
            for (int i = 1; i < 10; i++) {
                // Print current index and sum from T1
                System.out.println("T1: i is " + i + " and sum is " + s.getSum());
                
                // Multiply the student's sum by i
                s.multiplySum(i);
            }
        });
        // Create thread t2 to add 1 through 9 to the shared sum and inspect t1's state
        Thread t2 = new Thread(() -> {
            // Loop from 1 to 9
            for (int i = 1; i < 10; i++) {
                // Print current index and sum from T2
                System.out.println("T2: i is " + i + " and sum is " + s.getSum());
                // Print the current lifecycle state of t1 from inside t2
                System.out.println("Before start: t1 " + t1.getState());
                
                // Add i to the student's sum
                s.addToSum(i);
            }
        });
        // Print t1's state before starting (NEW)
        System.out.println("Before start: t1 " + t1.getState());
        // Print t2's state before starting (NEW)
        System.out.println("Before start: t2 " + t2.getState());
        // Start thread t1
        t1.start();
        // Start thread t2
        t2.start();
        // Wait for both worker threads to finish
        try
        {
            // Wait for t1 to complete
            t1.join();
            // Print t1's state after joining (TERMINATED)
            System.out.println("Before start: t1 " + t1.getState());
            // Wait for t2 to complete
            t2.join();
            // Print t2's state after joining (TERMINATED)
            System.out.println("Before start: t2 " + t2.getState());
        }
        // Handle InterruptedException if waiting is interrupted
        catch (InterruptedException e) {
            // Print the stack trace of the exception
            e.printStackTrace();
        }
        // Print final state of t1
        System.out.println("Before start: t1 " + t1.getState());
        // Print final state of t2
        System.out.println("Before start: t2" + t2.getState());
        // Print the final sum stored in the Student object
        System.out.println("Final sum: " + s.getSum());
    }
}
