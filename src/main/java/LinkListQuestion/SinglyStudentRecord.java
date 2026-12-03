package LinkListQuestion;

/*
 * Problem 1: Singly Linked List: Student Record Management
 * Create a program to manage student records using a singly linked list.
 * Each node stores Roll Number, Name, Age, and Grade.
 * Implement insertion at beginning, end, and a specific position; 
 * deletion by Roll Number; search by Roll Number; display; and grade update.
 * Hint: Keep head as the first node and keep the last nodes next as null.
 * Update next pointers whenever nodes are inserted or deleted.
 * Author: Asher Mustafa
 * Date: 08 - 10 - 2026
 */
// Node representing a single student record in the singly linked list
class StudentNode {
    // Student's roll number and age
    int rollNumber, age;
    // Student's name and academic grade
    String name, grade;
    // Reference to the next student node in the list
    StudentNode next;

    // Constructor to initialize a student record node
    StudentNode(int r, String n, int a, String g) {
        // Store roll number
        rollNumber = r;
        // Store student name
        name = n;
        // Store student age
        age = a;
        // Store student grade
        grade = g;
    }
}

// Singly linked list managing student records
class StudentList {
    // Reference to the first student node in the list
    private StudentNode head;

    // Insert a new student record at the beginning of the list
    void addBeginning(int r, String n, int a, String g) {
        // Create a new student node
        StudentNode x = new StudentNode(r, n, a, g);
        // Link the new node to the current head
        x.next = head;
        // Update head to point to the new node
        head = x;
    }

    // Insert a new student record at the end of the list
    void addEnd(int r, String n, int a, String g) {
        // Create a new student node
        StudentNode x = new StudentNode(r, n, a, g);
        // Set head directly if the list is empty
        if (head == null) {
            head = x;
            return;
        }
        // Start traversal from head to reach the last node
        StudentNode c = head;
        // Walk until the node whose next reference is null
        while (c.next != null)
            c = c.next;
        // Attach the new student node at the end
        c.next = x;
    }

    // Insert a new student record at a specific 1-based position
    void addPosition(int p, int r, String n, int a, String g) {
        // Insert at the beginning if position is 1 or less, or list is empty
        if (p <= 1 || head == null) {
            addBeginning(r, n, a, g);
            return;
        }
        // Start from head to locate the predecessor node
        StudentNode c = head;
        // Advance to position (p - 1) or stop at the last node
        for (int i = 1; i < p - 1 && c.next != null; i++)
            c = c.next;
        // Create the new student node
        StudentNode x = new StudentNode(r, n, a, g);
        // Link the new node to c's successor
        x.next = c.next;
        // Link c to the new node
        c.next = x;
    }

    // Delete a student record matching the given roll number
    void delete(int r) {
        // Exit early if the list is empty
        if (head == null)
            return;
        // Remove the head node if its roll number matches
        if (head.rollNumber == r) {
            head = head.next;
            return;
        }
        // Start traversal from head to find the node before the target
        StudentNode c = head;
        // Advance while next node exists and does not match the roll number
        while (c.next != null && c.next.rollNumber != r)
            c = c.next;
        // Bypass the target node if found
        if (c.next != null)
            c.next = c.next.next;
    }

    // Search for a student record by roll number
    StudentNode search(int r) {
        // Start searching from head
        StudentNode c = head;
        // Traverse until the end of the list
        while (c != null) {
            // Return the node if roll number matches
            if (c.rollNumber == r)
                return c;
            // Move to the next student node
            c = c.next;
        }
        // Return null if no matching student is found
        return null;
    }

    // Update the grade of a student identified by roll number
    void updateGrade(int r, String g) {
        // Locate the student node by roll number
        StudentNode x = search(r);
        // Update the grade if the student record exists
        if (x != null)
            x.grade = g;
    }

    // Display all student records in the list
    void display() {
        // Start traversal from head
        StudentNode c = head;
        // Visit each student node until the end
        while (c != null) {
            // Print roll number, name, age, and grade
            System.out.println(c.rollNumber + " | " + c.name + " | " + c.age + " | " + c.grade);
            // Move to the next student node
            c = c.next;
        }
    }
}

// Driver class to demonstrate the singly linked list student record system
class SinglyStudentRecord {
    // Program entry point
    public static void main(String[] args) {
        // Create an empty student record list
        StudentList s = new StudentList();
        // Add Asher at the beginning of the list
        s.addBeginning(1, "Asher", 20, "A");
        // Add Rahul at the end of the list
        s.addEnd(2, "Rahul", 21, "B");
        // Insert Navya at position 2
        s.addPosition(2, 3, "Navya", 20, "A+");
        // Update Rahul's grade to A
        s.updateGrade(2, "A");
        // Display all student records
        s.display();
    }
}
