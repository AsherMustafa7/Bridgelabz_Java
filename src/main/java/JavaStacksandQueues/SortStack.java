package JavaStacksandQueues;
/*
Sort a stack of integers using recursion without using any extra data structures.

Hint =>
1. Pop the top element from the stack and recursively sort the remaining stack.
2. Insert the popped element back into its correct sorted position using a helper recursive method.
3. While inserting, temporarily pop elements smaller than the current value, push the value, and restore the popped elements.

* Author: Asher Mustafa
* Date: 12-10-2026
*/

import java.util.Stack;

// Class to sort a stack recursively
class SortStack {

    // Recursively sorts the given stack so that the smallest element is at the top
    static void sortStack(Stack<Integer> stack) {
        // Base case: stop recursion when the stack is empty
        if (stack.isEmpty()) {
            return;
        }

        // Pop the top element from the stack
        int value = stack.pop();

        // Recursively sort the remaining elements in the stack
        sortStack(stack);

        // Insert the popped element back in sorted order
        insertSorted(stack, value);
    }

    // Recursively inserts a value into its proper sorted position in the stack
    static void insertSorted(Stack<Integer> stack, int value) {
        // Base case: push value if stack is empty or top element is greater than or equal to value
        if (stack.isEmpty() || stack.peek() >= value) {
            stack.push(value);
            return;
        }

        // Pop the top element temporarily since it is smaller than value
        int top = stack.pop();

        // Recursively find the correct position for value
        insertSorted(stack, value);

        // Push the temporarily removed element back onto the stack
        stack.push(top);
    }

    // Entry point to test recursive stack sorting
    public static void main(String[] args) {
        // Initialize a stack of integers
        Stack<Integer> stack = new Stack<>();

        // Push unsorted elements onto the stack
        stack.push(3);
        stack.push(1);
        stack.push(4);
        stack.push(2);

        // Sort the stack recursively
        sortStack(stack);
         

        // Print the sorted stack
        System.out.println(stack);
    }
}
