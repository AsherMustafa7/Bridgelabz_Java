package LinkListQuestion;

/*
 * Problem 8: Doubly Linked List: Undo/Redo Functionality for Text Editor
 * Each node stores one text state. Implement adding states, undo, redo,
 * displaying the current state, and a fixed history limit of 10 states.
 * Hint: prev represents undo and next represents redo. After a new state is
 * added following undo, discard all redo states. Remove oldest states when
 * the history becomes larger than the fixed limit.
 * Author: Asher Mustafa
 * Date: 08 - 10 - 2026
 */
// Node storing a single text snapshot in the undo/redo history
class TextNode {
    // Text content captured at this history state
    String text;
    // Links to the next (redo) and previous (undo) states
    TextNode next, prev;

    // Constructor to initialize a state node with text
    TextNode(String t) {
        // Store the text snapshot
        text = t;
    }
}

// Doubly linked list managing bounded undo/redo text history
class TextHistory {
    // Pointers to oldest state (head), newest state (tail), and active state (current)
    private TextNode head, tail, current;
    // Tracks the number of states currently stored in history
    private int size;
    // Maximum number of text states allowed in history
    private final int max = 10;

    // Initialize history with an initial text state
    TextHistory(String initial) {
        // Create the initial node and point head, tail, and current to it
        head = tail = current = new TextNode(initial);
        // Initialize history size to 1
        size = 1;
    }

    // Record a new text state, discarding any redo branch and enforcing history limit
    void add(String text) {
        // Discard all redo states after the current position
        current.next = null;
        // Reset tail to the current state before appending
        tail = current;
        // Create a new node for the updated text
        TextNode x = new TextNode(text);
        // Link the new state back to the current state
        x.prev = current;
        // Link the current state forward to the new state
        current.next = x;
        // Advance both current and tail to the new state
        current = tail = x;
        // Increment the stored state count
        size++;
        // Remove oldest states from the front while exceeding the max limit
        while (size > max) {
            // Advance head to drop the oldest state
            head = head.next;
            // Clear the backward link of the new head
            head.prev = null;
            // Decrement the stored state count
            size--;
        }
    }

    // Move one step backward in history if an earlier state exists
    void undo() {
        // Step back only when not already at the oldest state
        if (current != head)
            current = current.prev;
    }

    // Move one step forward in history if a redo state exists
    void redo() {
        // Step forward only when not already at the newest state
        if (current != tail)
            current = current.next;
    }

    // Display the active text state
    void display() {
        // Print the text stored in the current node
        System.out.println("Current: " + current.text);
    }
}

// Driver class to demonstrate text editor undo and redo operations
class DoublyTextEditorUndoRedo {
    // Program entry point
    public static void main(String[] a) {
        // Start text history with an empty document
        TextHistory h = new TextHistory("");
        // Add first edit state
        h.add("Hello");
        // Add second edit state
        h.add("Hello Java");
        // Add third edit state
        h.add("Hello Java World");
        // Display the latest state
        h.display();
        // Undo the last edit
        h.undo();
        // Display the state after undo
        h.display();
        // Redo the undone edit
        h.redo();
        // Display the state after redo
        h.display();
    }
}
