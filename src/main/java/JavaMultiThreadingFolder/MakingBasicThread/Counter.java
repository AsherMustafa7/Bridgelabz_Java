package JavaMultiThreadingFolder.MakingBasicThread;

/*
Helper class representing a thread-safe counter using a synchronized increment method.

Hint =>
1. Declare a private integer field count initialized to 0.
2. Provide a synchronized increment() method to prevent race conditions when multiple threads increment count.
3. Provide a getCount() getter method to retrieve the current count value.

* Author: Asher Mustafa
* Date: 27-10-2026
*/



// Define a shared Counter class with synchronized mutation
class Counter {
    // Store the current count initialized to zero
    private int count = 0;

    // Synchronized method ensuring only one thread increments count at a time
    public synchronized void increment() {
        // Increment the counter by one
        count++;
    }

    // Return the current value of count
    public int getCount() {
        // Return the stored count value
        return count;
    }
}