package LinkListQuestion;

/*
 * Problem 5: Doubly Linked List: Library Management System
 * Each node stores Book Title, Author, Genre, Book ID, and Availability Status.
 * Implement insertion at beginning, end, and position; removal by ID;
 * search by title or author; availability update; forward and reverse display;
 * and book counting.
 * Hint: Maintain head and tail and update both next and prev during deletion.
 * Author: Asher Mustafa
 * Date: 08 - 10 - 2026
 */
// Node representing a single book record in the doubly linked list
class LibraryNode {
    // Book title, author name, and genre
    String title, author, genre;
    // Unique identifier for the book
    int id;
    // Availability flag (true if available, false if checked out)
    boolean available;
    // Links to the next and previous book nodes
    LibraryNode next, prev;

    // Constructor to initialize a book node with its details
    LibraryNode(String t, String a, String g, int i, boolean v) {
        // Store book title
        title = t;
        // Store author name
        author = a;
        // Store book genre
        genre = g;
        // Store book ID
        id = i;
        // Store availability status
        available = v;
    }
}

// Doubly linked list managing the library book collection
class LibraryList {
    // Pointers to the first and last book nodes in the list
    private LibraryNode head, tail;
    // Tracks the total number of books in the library
    private int size;

    // Insert a new book at the beginning of the list
    void addBeginning(String t, String a, String g, int i, boolean v) {
        // Create a new book node
        LibraryNode x = new LibraryNode(t, a, g, i, v);
        // If the list is empty, set both head and tail to the new node
        if (head == null)
            head = tail = x;
        else {
            // Point the new node forward to the current head
            x.next = head;
            // Point the current head back to the new node
            head.prev = x;
            // Move head to the newly inserted node
            head = x;
        }
        // Increment the total book count
        size++;
    }

    // Insert a new book at the end of the list
    void addEnd(String t, String a, String g, int i, boolean v) {
        // Create a new book node
        LibraryNode x = new LibraryNode(t, a, g, i, v);
        // If the list is empty, set both head and tail to the new node
        if (tail == null)
            head = tail = x;
        else {
            // Link the current tail forward to the new node
            tail.next = x;
            // Link the new node backward to the current tail
            x.prev = tail;
            // Move tail to the newly inserted node
            tail = x;
        }
        // Increment the total book count
        size++;
    }

    // Insert a new book at a specific 1-based position
    void addPosition(int p, String t, String a, String g, int i, boolean v) {
        // Insert at the beginning if position is 1 or less, or list is empty
        if (p <= 1 || head == null) {
            addBeginning(t, a, g, i, v);
            return;
        }
        // Insert at the end if position exceeds the current list size
        if (p > size) {
            addEnd(t, a, g, i, v);
            return;
        }
        // Start traversing from head to reach the node before position p
        LibraryNode c = head;
        // Advance to the (p - 1)th node
        for (int k = 1; k < p - 1; k++)
            c = c.next;
        // Create the new book node to insert
        LibraryNode x = new LibraryNode(t, a, g, i, v);
        // Point new node forward to the successor of c
        x.next = c.next;
        // Point new node backward to c
        x.prev = c;
        // Update the successor's prev pointer to point back to x
        c.next.prev = x;
        // Update c's next pointer to point forward to x
        c.next = x;
        // Increment the total book count
        size++;
    }

    // Search for a book node by its unique ID
    LibraryNode searchId(int i) {
        // Traverse from head to tail looking for a matching ID
        for (LibraryNode c = head; c != null; c = c.next)
            // Return the node if its ID matches
            if (c.id == i)
                return c;
        // Return null if no matching book is found
        return null;
    }

    // Remove a book from the list by its ID
    void remove(int i) {
        // Locate the book node to delete
        LibraryNode x = searchId(i);
        // Exit early if the book does not exist
        if (x == null)
            return;
        // Bypass x from the predecessor side, or update head if x is first
        if (x.prev != null)
            x.prev.next = x.next;
        else
            head = x.next;
        // Bypass x from the successor side, or update tail if x is last
        if (x.next != null)
            x.next.prev = x.prev;
        else
            tail = x.prev;
        // Decrement the total book count
        size--;
    }

    // Search and display all books matching the given title
    void searchTitle(String t) {
        // Traverse the list from head to tail
        for (LibraryNode c = head; c != null; c = c.next)
            // Display the book if its title matches ignoring case
            if (c.title.equalsIgnoreCase(t))
                show(c);
    }

    // Search and display all books written by the given author
    void searchAuthor(String a) {
        // Traverse the list from head to tail
        for (LibraryNode c = head; c != null; c = c.next)
            // Display the book if its author matches ignoring case
            if (c.author.equalsIgnoreCase(a))
                show(c);
    }

    // Update the availability status of a book by its ID
    void updateAvailability(int i, boolean v) {
        // Find the target book node
        LibraryNode x = searchId(i);
        // Update availability if the book was found
        if (x != null)
            x.available = v;
    }

    // Display all books in forward order from head to tail
    void forward() {
        // Traverse using next pointers
        for (LibraryNode c = head; c != null; c = c.next)
            show(c);
    }

    // Display all books in reverse order from tail to head
    void reverse() {
        // Traverse using prev pointers
        for (LibraryNode c = tail; c != null; c = c.prev)
            show(c);
    }

    // Return the total number of books in the list
    int count() {
        // Return the maintained size counter
        return size;
    }

    // Print a single book node's details
    void show(LibraryNode x) {
        // Output ID, title, author, genre, and availability status
        System.out.println(x.id + " | " + x.title + " | " + x.author + " | " + x.genre + " | " + x.available);
    }
}

// Driver class to demonstrate the doubly linked list library system
class DoublyLibraryManagement {
    // Program entry point
    public static void main(String[] a) {
        // Create an empty library list
        LibraryList l = new LibraryList();
        // Add a book at the beginning of the list
        l.addBeginning("Java Basics", "James", "Programming", 1, true);
        // Add a book at the end of the list
        l.addEnd("Data Structures", "Robert", "CS", 2, true);
        // Insert a book at position 2
        l.addPosition(2, "Algorithms", "Thomas", "CS", 3, false);
        // Display all books in forward order
        l.forward();
        // Print header for reverse traversal output
        System.out.println("Reverse:");
        // Display all books in reverse order
        l.reverse();
        // Mark book ID 3 as available
        l.updateAvailability(3, true);
        // Print the total number of books
        System.out.println("Count: " + l.count());
    }
}
