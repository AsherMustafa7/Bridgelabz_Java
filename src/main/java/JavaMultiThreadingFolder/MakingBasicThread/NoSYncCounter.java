package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java class representing an unsynchronized counter used to demonstrate thread-safety issues in multithreaded environments.

Hint =>
1. Declare a private integer field count initialized to 0.
2. Provide an unsynchronized increment() method that increments count by 1.
3. Provide a getCount() method to return the current value of count.

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// Define an unsynchronized counter class
public class NoSYncCounter {
    // Store the current counter value
    private int count = 0;

    // Increment the counter without thread synchronization
    public  void increment() {
        // Increase count by one (non-atomic read-modify-write operation)
        count++;
    }

    // Return the current value of the counter
    public int getCount() {
        // Return the stored count
        return count;
    }
}
