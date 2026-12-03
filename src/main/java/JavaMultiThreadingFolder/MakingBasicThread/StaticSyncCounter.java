package JavaMultiThreadingFolder.MakingBasicThread;

/*
Write a Java counter class using a static field and a static synchronized increment method to enforce class-level locking across all instances.

Hint =>
1. Declare a private static integer count initialized to 0.
2. Provide a public static synchronized increment() method to safely increment count.
3. Provide a getCount() method to return the current static count.

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// Define a counter class with class-level static synchronization
public class StaticSyncCounter 
{
    // Shared static counter across all instances of this class
    private static int count = 0;

    // Synchronize on StaticSyncCounter.class so only one thread increments at a time
    public static synchronized void increment() {
        // Safely increment the shared static counter
        count++;
    }

    // Return the current value of the shared static counter
    public int getCount() {
        // Return the static count
        return count;
    }
}
