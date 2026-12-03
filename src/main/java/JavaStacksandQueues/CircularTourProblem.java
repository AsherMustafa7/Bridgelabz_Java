/*
 * Problem 5: Circular Tour Problem
Given petrol pumps represented by petrol and distance to the next pump, determine the starting pump index from which a full circular tour can be completed. Return -1 if no solution exists.
Track the total petrol surplus and the current tour surplus to identify a valid starting point.
 *
 * Hint:
 * If the current surplus becomes negative, no pump from the current start through this pump can be the answer. Start checking from the next pump.
 *
 * Author: Asher Mustafa
 * Date: 09 - 10 - 2026
 */
package JavaStacksandQueues;


// Class to solve the Circular Tour petrol pump problem
class CircularTourProblem {
    // Finds the starting petrol pump index to complete a full circular tour, or -1 if impossible
    static int findStart(int[] petrol, int[] distance) {
        // Track net petrol surplus across all pumps
        int total = 0;
        // Track current tank surplus from the candidate starting pump
        int current = 0;
        // Candidate starting pump index
        int start = 0;

        // Traverse each petrol pump
        for (int i = 0; i < petrol.length; i++) {
            // Compute net petrol gained or lost traveling from pump i to the next pump
            int surplus = petrol[i] - distance[i];

            // Accumulate total and current surplus
            total += surplus;
            current += surplus;

            // If current tank runs dry, reset start to the next pump and zero current surplus
            if (current < 0) {
                start = i + 1;
                current = 0;
            }
        }

        // If overall petrol is less than overall distance, no circular tour is possible
        if (total < 0) {
            return -1;
        }

        // Return the valid starting pump index
        return start;
    }

    // Entry point to test the circular tour calculation
    public static void main(String[] args) {
        // Sample petrol available at each pump
        int[] petrol = {4, 6, 7, 4};
        // Sample distance from each pump to the next
        int[] distance = {6, 5, 3, 5};

        // Print the valid starting pump index
        System.out.println(findStart(petrol, distance));
    }
}
