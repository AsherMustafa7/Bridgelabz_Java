package JavaMultiThreadingFolder.AtmoicStudent;

/*
Program to demonstrate thread-safe concurrent arithmetic updates on a shared Student object using AtomicInteger.

Hint =>
1. Create a Student class wrapping an AtomicInteger sum with getSum(), addToSum(), and multiplySum() methods.
2. Create thread t1 to repeatedly multiply the shared sum using updateAndGet().
3. Create thread t2 to repeatedly add values to the shared sum using addAndGet().
4. Start both threads, wait for them with join(), and print the final sum.

* Author: Asher Mustafa
* Date: 27-10-2026
*/


// Import AtomicInteger for lock-free thread-safe integer operations
import java.util.concurrent.atomic.AtomicInteger;

// Define Student class holding a shared atomic sum
class Student {
    // Store the sum in a thread-safe AtomicInteger reference
    private final AtomicInteger sum;

    // Constructor initializing the AtomicInteger with an initial sum value
    public Student(int sum) {
        // Wrap the initial integer in a new AtomicInteger instance
        this.sum = new AtomicInteger(sum);
    }

    // Return the current value of the atomic sum
    public int getSum() {
        // Atomically read and return the current value
        return sum.get();
    }

    // Atomically add a given value to the sum
    public void addToSum(int value) {
        // Add value to sum in a single atomic operation
        sum.addAndGet(value);
    }

    // Atomically multiply the current sum by a given value
    public void multiplySum(int value) {
        // Update sum atomically using a lambda multiplier function
        sum.updateAndGet(current -> current * value);
    }
}

// Main driver class testing concurrent atomic updates on Student
public class AtomicStudent16 {
    // Main entry point declaring InterruptedException for thread join()
    public static void main(String[] args) throws InterruptedException {
        // Create a shared Student object with an initial sum of 1
        Student s = new Student(1);

        // Define thread t1 to multiply the shared sum by 1 through 9
        Thread t1 = new Thread(() -> {
            // Loop from 1 to 9 for multiplication steps
            for (int i = 1; i < 10; i++) {
                // Capture loop index as the multiplier for this iteration
                int multiplier = i;
                
                // Print current iteration and sum before multiplying
                System.out.println("T1: i = " + multiplier +", sum before multiplication = " + s.getSum());

                // Atomically multiply the Student's sum by multiplier
                s.multiplySum(multiplier);
            }
        });
      
        // Define thread t2 to add values 1 through 9 to the shared sum
        Thread t2 = new Thread(() -> {
            // Loop from 1 to 9 for addition steps
            for (int i = 1; i < 10; i++) {
                // Print current iteration and sum before adding
                System.out.println("T2: i = " + i +", sum before addition = " + s.getSum());
                // Atomically add i to the Student's sum
                s.addToSum(i);
            }
        });

        // Start execution of thread t1
        t1.start();
        // Start execution of thread t2 concurrently
        t2.start();

        // Wait for thread t1 to finish execution
        t1.join();
        // Wait for thread t2 to finish execution
        t2.join();

        // Print the resulting final sum after both threads complete
        System.out.println("Final sum: " + s.getSum());
    }
}