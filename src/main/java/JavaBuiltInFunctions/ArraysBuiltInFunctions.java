package JavaBuiltInFunctions;
/*
4. Write a Java program to demonstrate Java's built-in Arrays utility functions including sort, binarySearch, copyOf, copyOfRange, equals, fill, and toString.

Hint =>
1. Import java.util.Arrays and initialize an unsorted integer array.
2. Print array contents cleanly using Arrays.toString().
3. Sort the array in ascending order using Arrays.sort() and search for a target element with Arrays.binarySearch().
4. Create copies of the array using Arrays.copyOf() and Arrays.copyOfRange().
5. Compare arrays using Arrays.equals() and populate an array with a fixed value using Arrays.fill().

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.Arrays;

public class ArraysBuiltInFunctions {
    public static void main(String[] args) {
        // Initialize an unsorted integer array.
        int[] numbers = {45, 12, 89, 23, 7, 56, 31};

        // Display the original array using Arrays.toString().
        System.out.println("=== Java Arrays Built-In Functions ===");
        System.out.println("Original array (Arrays.toString): " + Arrays.toString(numbers));

        // Sort the array in ascending order using Arrays.sort().
        Arrays.sort(numbers);
        System.out.println("After Arrays.sort(): " + Arrays.toString(numbers));

        // Search for the value 31 in the sorted array using Arrays.binarySearch().
        int target = 31;
        int foundIndex = Arrays.binarySearch(numbers, target);
        System.out.println("Arrays.binarySearch(numbers, " + target + "): index " + foundIndex);

        // Create a full copy of the sorted array using Arrays.copyOf().
        int[] fullCopy = Arrays.copyOf(numbers, numbers.length);
        System.out.println("Arrays.copyOf(numbers, length): " + Arrays.toString(fullCopy));

        // Create a resized copy with extra elements (padded with zeros) using Arrays.copyOf().
        int[] extendedCopy = Arrays.copyOf(numbers, 10);
        System.out.println("Arrays.copyOf(numbers, 10): " + Arrays.toString(extendedCopy));

        // Copy elements from index 2 (inclusive) to index 5 (exclusive) using Arrays.copyOfRange().
        int[] rangeCopy = Arrays.copyOfRange(numbers, 2, 5);
        System.out.println("Arrays.copyOfRange(numbers, 2, 5): " + Arrays.toString(rangeCopy));

        // Check if numbers and fullCopy have identical elements in the same order using Arrays.equals().
        boolean areEqual = Arrays.equals(numbers, fullCopy);
        System.out.println("Arrays.equals(numbers, fullCopy): " + areEqual);

        // Check equality between numbers and rangeCopy using Arrays.equals().
        boolean areRangeEqual = Arrays.equals(numbers, rangeCopy);
        System.out.println("Arrays.equals(numbers, rangeCopy): " + areRangeEqual);

        // Create a new array and fill all elements with the value 99 using Arrays.fill().
        int[] filledArray = new int[5];
        Arrays.fill(filledArray, 99);
        System.out.println("After Arrays.fill(filledArray, 99): " + Arrays.toString(filledArray));
    }
}
