package LinkListQuestion;

/*
 * Problem 6: Circular Linked List: Round Robin Scheduling Algorithm
 * Each node stores Process ID, Burst Time, and Priority.
 * Add processes at the end, execute them using a fixed time quantum,
 * remove a process after completion, display the circular queue after rounds,
 * and calculate average waiting and turn-around times.
 * Hint: Maintain a circular queue and record completion times. For all
 * processes arriving at time zero, turnaround equals completion time and
 * waiting equals turnaround minus burst time.
 * Author: Asher Mustafa
 * Date: 08 - 10 - 2026
 */
// Node representing a process in the circular round-robin queue
class ProcessNode {
    // Store process ID, burst time, remaining time, priority, and completion time
    int id, burst, remaining, priority, completion;
    // Reference to the next process in the circular list
    ProcessNode next;

    // Constructor initializing a process with ID, burst time, and priority
    ProcessNode(int i, int b, int p) {
        id = i;
        burst = b;
        remaining = b;
        priority = p;
    }
}

// Circular linked list implementing Round Robin CPU scheduling
class RoundRobinList {
    // Pointers to the first and last nodes in the circular list
    private ProcessNode head, tail;
    // Number of processes currently in the queue
    private int size;

    // Adds a new process to the end of the circular queue
    void add(int i, int b, int p) {
        // Create a new process node
        ProcessNode x = new ProcessNode(i, b, p);
        // Handle insertion into an empty queue
        if (head == null) {
            head = tail = x;
            x.next = x;
        } else {
            // Link the new node after tail and point it back to head
            x.next = head;
            tail.next = x;
            tail = x;
        }
        // Increment the process count
        size++;
    }

    // Displays all processes currently in the circular queue
    void display() {
        // Handle the empty queue case
        if (head == null) {
            System.out.println("Empty");
            return;
        }
        // Start circular traversal from head
        ProcessNode c = head;
        do {
            // Print process ID, remaining time, and priority
            System.out.println("P" + c.id + " remaining=" + c.remaining + " priority=" + c.priority);
            // Move to the next process
            c = c.next;
        } while (c != head);
    }

    // Executes processes in round-robin fashion using the specified time quantum
    void run(int quantum) {
        // Exit if there are no processes or the quantum is non-positive
        if (head == null || quantum <= 0) return;
        // Track total elapsed CPU time
        int time = 0;
        // Start execution from the head process
        ProcessNode c = head;
        // Continue scheduling until all processes finish
        while (head != null) {
            // Determine CPU time used in this turn (bounded by remaining time)
            int used = Math.min(quantum, c.remaining);
            // Deduct executed time from the current process
            c.remaining -= used;
            // Advance the system clock
            time += used;
            // Save reference to the next process before potential removal
            ProcessNode next = c.next;
            // Record completion time and remove the process if it finished
            if (c.remaining == 0) {
                c.completion = time;
                remove(c.id);
            }
            // Stop loop if the last process was just removed
            if (head == null) break;
            // Advance pointer to the saved next process
            c = next;
            // Verify that the next pointer still exists in the circular list
            boolean found = false;
            ProcessNode x = head;
            do {
                if (x == c) {
                    found = true;
                    break;
                }
                x = x.next;
            } while (x != head);
            // Fall back to head if the saved node is no longer in the list
            if (!found) c = head;
            // Display queue state after each round
            System.out.println("After round:");
            display();
        }
    }

    // Removes the process with the matching ID from the circular queue
    void remove(int id) {
        // Exit if the queue is empty
        if (head == null) return;
        // Track previous node (starting at tail) and current node (starting at head)
        ProcessNode p = tail, c = head;
        do {
            // Check if the current process matches the target ID
            if (c.id == id) {
                // Handle single-node list removal
                if (head == tail) {
                    head = tail = null;
                } else {
                    // Bypass the current node
                    p.next = c.next;
                    // Update head if the head node is removed
                    if (c == head) head = c.next;
                    // Update tail if the tail node is removed
                    if (c == tail) tail = p;
                    // Maintain circular link from tail to head
                    tail.next = head;
                }
                // Decrement the process count and stop searching
                size--;
                return;
            }
            // Advance both pointers
            p = c;
            c = c.next;
        } while (c != head);
    }
}

// Driver class to demonstrate Round Robin scheduling
class CircularRoundRobin {
    // Entry point of the program
    public static void main(String[] a) {
        // Create a new Round Robin process list
        RoundRobinList r = new RoundRobinList();
        // Add three sample processes (ID, burst time, priority)
        r.add(1, 5, 1);
        r.add(2, 3, 2);
        r.add(3, 7, 1);
        // Display the initial process queue
        r.display();
        // Run Round Robin scheduling with a time quantum of 2
        r.run(2);
    }
}
