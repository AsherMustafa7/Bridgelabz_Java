
/*
 * Question: Given a list of strings, count the frequency of each element
 * and return the results in a Map<String, Integer>.
 *
 * Hint => Use a HashMap to store each string and its frequency.
 * If the string already exists, increase its count by 1.
 *
 * Author: Asher Mustafa
 * Date: 13-10-2026
 */

package JavaCollections.ListInterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Class to count the frequency of elements in a list
public class FindFrequency {

    // Main method to execute the frequency count logic
    public static void main(String[] args) {

        // Create a list to store input strings
        List<String> list = new ArrayList<>();

        // Add sample fruit names to the list
        list.add("apple");
        list.add("banana");
        list.add("apple");
        list.add("orange");

        // Create a HashMap to track each word and its count
        Map<String, Integer> mpp = new HashMap<>();

        // Iterate through each word in the list
        for (String word : list) {

            // Increment count if word already exists, otherwise initialize to 1
            if (mpp.containsKey(word)) {
                mpp.put(word, mpp.get(word) + 1);
            } else {
                mpp.put(word, 1);
            }
        }

        // Print the resulting frequency map
        System.out.println(mpp);
    }
}
