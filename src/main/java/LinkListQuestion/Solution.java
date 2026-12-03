package LinkListQuestion;
/*
Implement basic singly linked list operations including appending nodes,
inserting a node at a specific position, and deleting a node by value.

Hint =>
1. Define a Node class with an integer value and a reference to the next node.
2. Implement insertion at a given 1-based position by traversing to the predecessor node and updating links.
3. Implement deletion by value by handling the head node case and otherwise relinking around the matching node.
4. Read elements from user input to build the list and delete a user-specified value.

* Author: Asher Mustafa
* Date: 09-10-2026
*/
import java.util.Scanner;

// Class implementing singly linked list operations
public class Solution {

    // Node represents one element of the linked list
    static class Node {
        // Value stored in this node
        int val;
        // Reference to the next node in the list
        Node next;

        // Constructor to initialize node value and set next pointer to null
        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }
    // Inserting a node in between 10 20 30 40
    // Inserts a new node with the given value at the specified 1-based position
    static Node insert(Node head, int value, int position)
    {
        // Reject positions less than 1
        if(position<1)
        {
            System.out.println("Invalid position");
            return head;
        }
        // Return immediately if the list is empty
        if(head==null)
        {
            return head;
        }
        // Create the new node to insert
        Node newnode=new Node(value);
        // Handle insertion at the beginning of the list
        if(position==1)
        {
            newnode.next=head;
            head=newnode;
            return head;
        }
        // Traverse to the node just before the target position
        Node temp=head;
        while(temp.next!=null && position>2)
        {
            temp=temp.next;
            position--;
        }
        // Append at the end if traversal reached the last node
        if(temp.next==null)
        {
            temp.next=newnode;
            return head;
        }
        // Link the new node between temp and temp.next
        newnode.next=temp.next;
        temp.next=newnode;
            return head;
    }
    // deleting a node from the linked list
    // Deletes the first node matching the given value from the linked list
    static Node deletenode(int value, Node head)
    {
        // Return null if the list is empty
        if(head==null)
        {
            return head;
        }
        // Remove the head node if its value matches
        if(head.val==value)
        {
            head=head.next;
            return head;
        }
        // Traverse until the node before the target value or end of list
        Node temp=head;
        while(temp.next!=null && temp.next.val!=value)
        {
            temp=temp.next;
        }
        // Bypass the matching node if it was found
        if(temp.next!=null)
        {
            temp.next=temp.next.next;
        }
        // Return the updated head of the list
        return head;
    }
    // Appends a given node p to the end of the linked list
    static Node addnode(Node p,Node head)
    {
        // Set head to p if the list is currently empty
        if(head ==null)
        {
            head=p;
        }
        else
        {
            // Traverse to the last node in the list
            Node temp=head;
            while(temp.next!=null)
            {
                temp=temp.next;
            }
            // Attach the new node at the end
            temp.next=p;
        }
        // Return the head of the linked list
        return head;
    }
    
    // Entry point to build a linked list from user input and delete a value
    public static void main(String[] args) {
        // Initialize an empty linked list
        Node head =null;
        // Create a Scanner to read input from the console
        Scanner sc=new Scanner(System.in);
        // Prompt the user for the number of elements
        System.out.println("Enter the number of elements in the linked list:");
        int n=sc.nextInt();
        // Read n integer values and append each as a new node
        for(int i =0; i <n;i++)
        {
            Node newNode = new Node(sc.nextInt());
            head=addnode(newNode,head);
        }
        // Prompt the user for the value to delete
        System.out.println("Enter a node to delete");
        int value=sc.nextInt();
        // Delete the specified value from the linked list
        head=deletenode(value,head);
        // Close the Scanner resource
        sc.close();
    }
}