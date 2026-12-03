package JavaStacksandQueues;
/*
Find all contiguous subarrays in an integer array whose elements sum to zero using prefix sums and a HashMap.

Hint =>
1. Maintain a running prefix sum while traversing the array from left to right.
2. Use a HashMap to store each prefix sum mapped to a list of indices where that sum occurred, initializing sum 0 with index -1.
3. Whenever the current prefix sum already exists in the map, every subarray from (stored index + 1) to the current index has a sum of zero.

* Author: Asher Mustafa
* Date: 12-10-2026
*/
import java.util.*;
// Class to find all zero-sum contiguous subarrays using prefix sums
public class prefixsum {
    // Returns a list of all contiguous subarrays whose sum equals zero
    static List<List<Integer>> findall(int[] ar)
    {
        // Store all discovered zero-sum subarrays
        List<List<Integer>> result=new ArrayList<>();
        // Map each prefix sum to the list of indices where it occurred
        HashMap<Integer,List<Integer>>mp=new HashMap<>();
        // Store the length of the input array
        int n=ar.length;
        // Initialize the running prefix sum
        int sum=0;
        // Initialize prefix sum 0 at index -1 to handle subarrays starting at index 0
        mp.put(0,new ArrayList<>());
        mp.get(0).add(-1);
        // Traverse each element of the array
        for(int i =0;i<n;i++)
        {
            // Add the current element to the running prefix sum
            sum+=ar[i];
            // If this prefix sum was seen before, zero-sum subarrays end at index i
            if(mp.containsKey(sum))
            {
                // Iterate over all previous indices with the same prefix sum
                for(int start:mp.get(sum))
                {
                    // Build the subarray from start + 1 to i
                    List<Integer> ls=new ArrayList<>();
                    for(int j=start+1;j<=i;j++)
                    {
                        // Add each element in the zero-sum range to the list
                        ls.add(ar[j]);
                    }
                    // Add the completed zero-sum subarray to the result
                    result.add(ls);
                }
            }
            // Create a new index list if this prefix sum has not been recorded yet
            mp.putIfAbsent(sum,new ArrayList<>());
            // Record the current index for this prefix sum
            mp.get(sum).add(i);
        }
        // Return all found zero-sum subarrays
        return result;
    }
    // Entry point of the program
    public static void main(String[] args) {

        // Create a sample integer array.
        int[] values = {2, -2, 3, 1, -1, 2, -3};

        // Find every contiguous subarray whose sum is zero.
        List<List<Integer>> result = findall(values);

        // Display the array.
        System.out.println("Original Array:");

        // Print all array elements.
        for (int value : values) {
            System.out.print(value + " ");
        }

        // Move to the next line.
        System.out.println();

        // Display all discovered zero-sum subarrays.
        System.out.println("\nZero-Sum Subarrays:");

        // Check whether any matching subarrays were found.
        if (result.isEmpty()) {
            System.out.println("No zero-sum subarrays found.");
        } else {

            // Print every matching subarray.
            for (List<Integer> subarray : result) {
                System.out.println(subarray);
            }
        }
    }
}
