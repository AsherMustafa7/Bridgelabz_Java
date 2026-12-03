package LinkListQuestion;

/*
 * Problem 4: Singly Linked List: Inventory Management System
 * Each item stores Item Name, Item ID, Quantity, and Price.
 * Implement insertion at beginning, end, and position; removal by ID;
 * quantity update; search by ID or name; total inventory value; and sorting
 * by price in ascending or descending order using a linked-list algorithm.
 * Hint: Traverse once for total value. Merge sort is suitable for linked lists.
 * Author: Asher Mustafa
 * Date: 08 - 10 - 2026
 */
// Node representing a single inventory item in the singly linked list
class InventoryNode {
    // Name of the inventory item
    String name;
    // Unique item ID and available stock quantity
    int id, qty;
    // Unit price of the item
    double price;
    // Reference to the next item node in the list
    InventoryNode next;

    // Constructor to initialize an inventory item node
    InventoryNode(String n, int i, int q, double p) {
        // Store item name
        name = n;
        // Store item ID
        id = i;
        // Store item quantity
        qty = q;
        // Store unit price
        price = p;
    }
}

// Singly linked list managing inventory items and operations
class InventoryList {
    // Reference to the first item in the inventory list
    private InventoryNode head;

    // Insert a new item at the beginning of the list
    void addBeginning(String n, int i, int q, double p) {
        // Create the new inventory node
        InventoryNode x = new InventoryNode(n, i, q, p);
        // Link the new node to the current head
        x.next = head;
        // Update head to the newly inserted node
        head = x;
    }

    // Insert a new item at the end of the list
    void addEnd(String n, int i, int q, double p) {
        // Create the new inventory node
        InventoryNode x = new InventoryNode(n, i, q, p);
        // Set head directly if the list is empty
        if (head == null) {
            head = x;
            return;
        }
        // Start traversing from head to find the last node
        InventoryNode c = head;
        // Walk until the node whose next reference is null
        while (c.next != null)
            c = c.next;
        // Attach the new node at the end
        c.next = x;
    }

    // Insert a new item at a specific 1-based position
    void addPosition(int pos, String n, int i, int q, double p) {
        // Insert at the beginning if position is 1 or less, or list is empty
        if (pos <= 1 || head == null) {
            addBeginning(n, i, q, p);
            return;
        }
        // Start from head to locate the predecessor node
        InventoryNode c = head;
        // Advance to position (pos - 1) or the last node if pos exceeds length
        for (int k = 1; k < pos - 1 && c.next != null; k++)
            c = c.next;
        // Create the new inventory node
        InventoryNode x = new InventoryNode(n, i, q, p);
        // Point the new node to c's current successor
        x.next = c.next;
        // Link c to the newly created node
        c.next = x;
    }

    // Remove an item from the inventory by its ID
    void remove(int id) {
        // Exit early if the list is empty
        if (head == null)
            return;
        // Remove the head node if it matches the target ID
        if (head.id == id) {
            head = head.next;
            return;
        }
        // Traverse to find the node preceding the target item
        InventoryNode c = head;
        // Advance while the next node exists and does not match the ID
        while (c.next != null && c.next.id != id)
            c = c.next;
        // Unlink the matching node if found
        if (c.next != null)
            c.next = c.next.next;
    }

    // Search for an inventory item by its ID
    InventoryNode searchId(int id) {
        // Traverse the list from head to end
        for (InventoryNode c = head; c != null; c = c.next)
            // Return the node if its ID matches
            if (c.id == id)
                return c;
        // Return null if not found
        return null;
    }

    // Search for an inventory item by its name
    InventoryNode searchName(String n) {
        // Traverse the list from head to end
        for (InventoryNode c = head; c != null; c = c.next)
            // Return the node if its name matches ignoring case
            if (c.name.equalsIgnoreCase(n))
                return c;
        // Return null if not found
        return null;
    }

    // Update the stock quantity for an item with the given ID
    void updateQuantity(int id, int q) {
        // Locate the target item node
        InventoryNode x = searchId(id);
        // Update quantity only if the item exists and quantity is non-negative
        if (x != null && q >= 0)
            x.qty = q;
    }

    // Calculate the combined monetary value of all items in inventory
    double totalValue() {
        // Accumulator for total inventory value
        double t = 0;
        // Traverse every item and add (quantity * unit price)
        for (InventoryNode c = head; c != null; c = c.next)
            t += c.qty * c.price;
        // Return the computed total value
        return t;
    }

    // Sort inventory items by unit price in ascending or descending order
    void sortByPrice(boolean asc) {
        // Replace head with the head of the merge-sorted list
        head = mergeSort(head, asc);
    }

    // Recursively sort a linked list segment using merge sort
    private InventoryNode mergeSort(InventoryNode h, boolean asc) {
        // Base case: an empty or single-node list is already sorted
        if (h == null || h.next == null)
            return h;
        // Use slow and fast pointers to find the midpoint of the list
        InventoryNode s = h, f = h.next;
        // Advance slow by one and fast by two until fast reaches the end
        while (f != null && f.next != null) {
            s = s.next;
            f = f.next.next;
        }
        // Start the right half right after the midpoint
        InventoryNode r = s.next;
        // Split the list into two separate halves
        s.next = null;
        // Sort both halves recursively and merge them in the requested order
        return merge(mergeSort(h, asc), mergeSort(r, asc), asc);
    }

    // Merge two sorted linked lists by price into a single sorted list
    private InventoryNode merge(InventoryNode a, InventoryNode b, boolean asc) {
        // Create a dummy head node and a tail builder pointer
        InventoryNode d = new InventoryNode("", 0, 0, 0), t = d;
        // Compare front nodes from both lists while neither is exhausted
        while (a != null && b != null) {
            // Decide whether to take from list a based on sort direction
            boolean take = asc ? a.price <= b.price : a.price >= b.price;
            if (take) {
                // Append node from list a
                t.next = a;
                // Advance list a
                a = a.next;
            } else {
                // Append node from list b
                t.next = b;
                // Advance list b
                b = b.next;
            }
            // Advance the merged list tail pointer
            t = t.next;
        }
        // Attach whichever remaining sublist is non-empty
        t.next = a != null ? a : b;
        // Return the merged list starting after the dummy node
        return d.next;
    }

    // Display all items in the inventory list
    void display() {
        // Traverse from head to end and print each item's fields
        for (InventoryNode c = head; c != null; c = c.next)
            System.out.println(c.id + " | " + c.name + " | " + c.qty + " | " + c.price);
    }
}

// Driver class to demonstrate the singly linked list inventory system
class SinglyInventoryManagement {
    // Program entry point
    public static void main(String[] a) {
        // Create an empty inventory list
        InventoryList i = new InventoryList();
        // Add Keyboard at the beginning
        i.addBeginning("Keyboard", 1, 5, 1200);
        // Add Mouse at the end
        i.addEnd("Mouse", 2, 10, 600);
        // Insert Monitor at position 2
        i.addPosition(2, "Monitor", 3, 3, 8000);
        // Print the total value of all inventory items
        System.out.println("Total: " + i.totalValue());
        // Update Mouse stock quantity to 15
        i.updateQuantity(2, 15);
        // Sort items by price in ascending order
        i.sortByPrice(true);
        // Display the sorted inventory
        i.display();
    }
}
