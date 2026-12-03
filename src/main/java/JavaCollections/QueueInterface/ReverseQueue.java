/*
 * Question: Reverse the elements of a queue using queue operations.
 *
 * Hint => Remove each element from the queue and push it onto a stack.
 * Then pop the elements from the stack and add them back to the queue.
 *
 * Example:
 * Input: [10, 20, 30]
 * Output: [30, 20, 10]
 *
 * Author: Asher Mustafa
 * Date: 14-10-2026
 */

package JavaCollections.QueueInterface;

import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

// Class to reverse elements of a Queue using a Stack
public class ReverseQueue {
// Main method to demonstrate queue reversal
public static void main(String[] args) 
{
// Create a Queue backed by LinkedList
Queue<Integer> queue = new LinkedList<>();


    // Enqueue initial elements into the queue
    queue.add(10);
    queue.add(20);
    queue.add(30);

    // Create a Stack to temporarily reverse the order of elements
    Stack<Integer> stack = new Stack<>();

    // Dequeue all elements from the queue and push them onto the stack
    while (!queue.isEmpty()) {
        stack.push(queue.remove());
    }

    // Pop all elements from the stack and enqueue them back into the queue
    while (!stack.isEmpty()) {
        queue.add(stack.pop());
    }

    // Print the reversed queue
    System.out.println(queue);
}

}
