package JavaMultiThreadingFolder.LIVELOCK;

/*
1. Write a Java multithreading program to simulate a livelock scenario where two people (threads)
repeatedly step left and right in lockstep using a CyclicBarrier, staying active without making progress past each other.

Hint =>
1. Create a shared CyclicBarrier for 2 threads to keep both threads synchronized on each round.
2. Implement a move(String person, int round) helper that alternates between "LEFT" and "RIGHT" based on the round number.
3. Use barrier.await() after each move and after realizing the path is still blocked so both threads retry together.
4. Start two threads (Person A and Person B) that run move() for 5 rounds.

* Author: Asher Mustafa
* Date: 03-11-2026
*/



// Import CyclicBarrier to synchronize the two threads during each livelock round
import java.util.concurrent.CyclicBarrier;

// Define the main class simulating a classic hallway livelock scenario
public class LiveLock1 {

    // Shared CyclicBarrier configured for 2 participating threads
    static final CyclicBarrier barrier = new CyclicBarrier(2);

    // Helper method simulating a person stepping aside in a given round
    static void move(String person, int round) {
        // Choose "LEFT" on odd rounds and "RIGHT" on even rounds
        String direction = (round % 2 == 1) ? "LEFT" : "RIGHT";

        // Print the direction the person steps in
        System.out.println(person + " steps " + direction);

        // Synchronize both threads at the barrier while handling potential exceptions
        try {
            // Wait until both people have made their move
            barrier.await();

            // Print that both people stepped the same way and are still blocking each other
            System.out.println(
                    person + " realizes the other person is also blocking the way!"
            );

            // Both finish this round before trying again
            barrier.await();

        // Catch InterruptedException or BrokenBarrierException
        } catch (Exception e) {
            // Restore the current thread's interrupted status
            Thread.currentThread().interrupt();
        }
    }

    // Main method serving as the program entry point
    public static void main(String[] args) {
        // Create the thread representing Person A performing 5 rounds of movement
        Thread personA = new Thread(() -> {
            // Loop through rounds 1 to 5
            for (int i = 1; i <= 5; i++) {
                // Execute move for Person A in round i
                move("Person A", i);
            }
        });

        // Create the thread representing Person B performing 5 rounds of movement
        Thread personB = new Thread(() -> {
            // Loop through rounds 1 to 5
            for (int i = 1; i <= 5; i++) {
                // Execute move for Person B in round i
                move("Person B", i);
            }
        });

        // Start Person A's thread
        personA.start();
        // Start Person B's thread
        personB.start();
    }
}