package LinkListQuestion;

/*
 * Problem 3: Circular Linked List: Task Scheduler
 * Each task stores Task ID, Task Name, Priority, and Due Date.
 * Implement insertion at beginning, end, and position; removal by ID;
 * current-task viewing and movement; display from head; and priority search.
 * Hint: The tail next must always point to head. Use circular traversal that
 * stops when the traversal reaches head again to avoid infinite loops.
 * Author: Asher Mustafa
 * Date: 08 - 10 - 2026
 */
// Node representing a task in the circular task scheduler
class TaskNode {
    // Store task ID and priority
    int id, priority;
    // Store task name and due date
    String name, due;
    // Reference to the next task in the circular list
    TaskNode next;

    // Constructor to initialize a task node
    TaskNode(int i, String n, int p, String d) {
        id = i;
        name = n;
        priority = p;
        due = d;
    }
}

// Circular linked list managing scheduled tasks
class TaskList {
    // Pointers to the first task, last task, and currently active task
    private TaskNode head, tail, current;

    // Inserts a new task at the beginning of the circular list
    void addBeginning(int i, String n, int p, String d) {
        // Create the new task node
        TaskNode x = new TaskNode(i, n, p, d);
        // Handle insertion into an empty list
        if (head == null) {
            head = tail = current = x;
            x.next = x;
        } else {
            // Point new node to current head and update head and tail links
            x.next = head;
            head = x;
            tail.next = head;
        }
    }

    // Inserts a new task at the end of the circular list
    void addEnd(int i, String n, int p, String d) {
        // Create the new task node
        TaskNode x = new TaskNode(i, n, p, d);
        // Handle insertion into an empty list
        if (head == null) {
            head = tail = current = x;
            x.next = x;
        } else {
            // Link new node after tail and point it back to head
            x.next = head;
            tail.next = x;
            tail = x;
        }
    }

    // Inserts a new task at the specified 1-based position
    void addPosition(int pos, int i, String n, int p, String d) {
        // Insert at the beginning if position is <= 1 or the list is empty
        if (pos <= 1 || head == null) {
            addBeginning(i, n, p, d);
            return;
        }
        // Traverse to the node immediately before the target position
        TaskNode c = head;
        for (int k = 1; k < pos - 1 && c.next != head; k++)
            c = c.next;
        // Append to the end if traversal reached the tail
        if (c == tail) {
            addEnd(i, n, p, d);
            return;
        }
        // Create and insert the new task node between c and c.next
        TaskNode x = new TaskNode(i, n, p, d);
        x.next = c.next;
        c.next = x;
    }

    // Removes the task matching the given ID from the circular list
    void remove(int id) {
        // Exit if the list is empty
        if (head == null)
            return;
        // Track previous node (starting at tail) and current node (starting at head)
        TaskNode prev = tail, c = head;
        do {
            // Check if the current task matches the target ID
            if (c.id == id) {
                // Clear all pointers if removing the only node in the list
                if (head == tail) {
                    head = tail = current = null;
                    return;
                }
                // Unlink the matching node from the circular list
                prev.next = c.next;
                // Update head if the head node is removed
                if (c == head)
                    head = c.next;
                // Update tail if the tail node is removed
                if (c == tail)
                    tail = prev;
                // Maintain circular link from tail to head
                tail.next = head;
                // Move current pointer forward if the current task was removed
                if (current == c)
                    current = c.next;
                return;
            }
            // Advance previous and current pointers
            prev = c;
            c = c.next;
        } while (c != head);
    }

    // Displays the current task and advances to the next task in the cycle
    void currentNext() {
        // Handle the case where no tasks exist
        if (current == null) {
            System.out.println("No tasks");
            return;
        }
        // Print the current task name
        System.out.println("Current: " + current.name);
        // Move to the next task in the circular list
        current = current.next;
    }

    // Displays all tasks starting from head
    void display() {
        // Exit if the list is empty
        if (head == null)
            return;
        // Traverse the circular list starting from head
        TaskNode c = head;
        do {
            // Print task details
            System.out.println(c.id + " | " + c.name + " | P" + c.priority + " | " + c.due);
            // Move to the next task
            c = c.next;
        } while (c != head);
    }

    // Searches and prints all tasks matching the specified priority
    void searchPriority(int p) {
        // Exit if the list is empty
        if (head == null)
            return;
        // Traverse the circular list starting from head
        TaskNode c = head;
        do {
            // Print the task name if its priority matches
            if (c.priority == p)
                System.out.println(c.name);
            // Move to the next task
            c = c.next;
        } while (c != head);
    }
}

// Driver class to demonstrate the circular task scheduler
class CircularTaskScheduler {
    // Entry point of the program
    public static void main(String[] a) {
        // Create a new circular task list
        TaskList t = new TaskList();
        // Add tasks at the beginning, end, and position 2
        t.addBeginning(1, "Study Java", 1, "08-10-2026");
        t.addEnd(2, "Assignment", 2, "09-10-2026");
        t.addPosition(2, 3, "LinkedList", 1, "10-10-2026");
        // Display all scheduled tasks
        t.display();
        // View current task and advance twice
        t.currentNext();
        t.currentNext();
        // Search and display tasks with priority 1
        System.out.println("Priority 1:");
        t.searchPriority(1);
        // Remove the task with ID 2
        t.remove(2);
    }
}
