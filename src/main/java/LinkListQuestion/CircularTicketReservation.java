package LinkListQuestion;

/*
 * Problem 9: Circular Linked List: Online Ticket Reservation System
 * Each node stores Ticket ID, Customer Name, Movie Name, Seat Number, and
 * Booking Time. Implement insertion at the end, removal by Ticket ID,
 * display, search by customer or movie, and total ticket count.
 * Hint: Keep tail next connected to head. Use circular traversal that stops
 * after returning to head and preserve the circular link during deletion.
 * Author: Asher Mustafa
 * Date: 08 - 10 - 2026
 */
// Node representing a single booked ticket in the circular linked list
class TicketNode {
    // Unique ticket identifier
    int id;
    // Customer name, movie title, seat number, and booking timestamp
    String customer, movie, seat, time;
    // Reference to the next ticket node in the circular chain
    TicketNode next;

    // Constructor to initialize a ticket node with booking details
    TicketNode(int i, String c, String m, String s, String t) {
        // Store ticket ID
        id = i;
        // Store customer name
        customer = c;
        // Store movie name
        movie = m;
        // Store seat number
        seat = s;
        // Store booking time
        time = t;
    }
}

// Circular linked list managing all active ticket reservations
class TicketList {
    // Pointers to the first and last ticket nodes in the circle
    private TicketNode head, tail;
    // Tracks the total number of booked tickets
    private int size;

    // Insert a new ticket reservation at the end of the circular list
    void add(int i, String c, String m, String s, String t) {
        // Create a new ticket node with the given booking details
        TicketNode x = new TicketNode(i, c, m, s, t);
        // Handle inserting into an empty list
        if (head == null) {
            // Set both head and tail to the first node
            head = tail = x;
            // Point the single node back to itself to form a circle
            x.next = x;
        } else {
            // Link the new node to head to keep the list circular
            x.next = head;
            // Connect the current tail to the new node
            tail.next = x;
            // Advance tail to the newly added node
            tail = x;
        }
        // Increment the total ticket count
        size++;
    }

    // Remove a ticket reservation matching the specified ticket ID
    void remove(int id) {
        // Exit early if there are no tickets to remove
        if (head == null)
            return;
        // Start with previous at tail and current at head for circular traversal
        TicketNode p = tail, c = head;
        // Traverse the circle once until returning to head
        do {
            // Check if the current node matches the target ticket ID
            if (c.id == id) {
                // If only one node exists, clear both head and tail
                if (head == tail)
                    head = tail = null;
                else {
                    // Bypass the current node by linking previous to next
                    p.next = c.next;
                    // Update head if the first node is being removed
                    if (c == head)
                        head = c.next;
                    // Update tail if the last node is being removed
                    if (c == tail)
                        tail = p;
                    // Maintain the circular link from tail back to head
                    tail.next = head;
                }
                // Decrement the ticket count after deletion
                size--;
                // Stop searching once the ticket is removed
                return;
            }
            // Advance previous pointer to current node
            p = c;
            // Advance current pointer to the next node
            c = c.next;
        } while (c != head);
    }

    // Display all booked tickets in the circular list
    void display() {
        // Exit early if the list is empty
        if (head == null)
            return;
        // Start traversal from the head node
        TicketNode c = head;
        // Visit each node once around the circle
        do {
            // Print the current ticket's details
            show(c);
            // Move to the next ticket in the circle
            c = c.next;
        } while (c != head);
    }

    // Search and display all tickets booked under a given customer name
    void searchCustomer(String n) {
        // Exit early if the list is empty
        if (head == null)
            return;
        // Start traversal from head
        TicketNode c = head;
        // Traverse the entire circle to check every ticket
        do {
            // Print the ticket if customer name matches ignoring case
            if (c.customer.equalsIgnoreCase(n))
                show(c);
            // Move to the next node
            c = c.next;
        } while (c != head);
    }

    // Search and display all tickets booked for a given movie name
    void searchMovie(String n) {
        // Exit early if the list is empty
        if (head == null)
            return;
        // Start traversal from head
        TicketNode c = head;
        // Traverse the entire circle to check every ticket
        do {
            // Print the ticket if movie name matches ignoring case
            if (c.movie.equalsIgnoreCase(n))
                show(c);
            // Move to the next node
            c = c.next;
        } while (c != head);
    }

    // Return the total number of booked tickets
    int count() {
        // Return the maintained size counter
        return size;
    }

    // Print a single ticket node in formatted form
    void show(TicketNode x) {
        // Output ticket ID, customer, movie, seat, and booking time
        System.out.println(x.id + " | " + x.customer + " | " + x.movie + " | " + x.seat + " | " + x.time);
    }
}

// Driver class to demonstrate the circular ticket reservation system
class CircularTicketReservation {
    // Program entry point
    public static void main(String[] a) {
        // Create an empty circular ticket reservation list
        TicketList t = new TicketList();
        // Book first ticket for Asher
        t.add(1, "Asher", "Interstellar", "A10", "10:00 AM");
        // Book second ticket for Rahul
        t.add(2, "Rahul", "Inception", "B12", "10:15 AM");
        // Book third ticket for Navya
        t.add(3, "Navya", "Interstellar", "A11", "10:30 AM");
        // Display all currently booked tickets
        t.display();
        // Print section header for movie search results
        System.out.println("Interstellar:");
        // Search and display tickets for Interstellar
        t.searchMovie("Interstellar");
        // Print the total number of active reservations
        System.out.println("Count: " + t.count());
        // Remove the ticket with ID 2
        t.remove(2);
    }
}
