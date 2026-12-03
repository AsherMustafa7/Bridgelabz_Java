package JavaStacksandQueues;
/*
Demonstrate basic operations on HashMap and ArrayList including insertion,
iteration, lookup by key, and element removal using keys, indices, and an Iterator.

Hint =>
1. Create a HashMap to store integer keys mapped to string values and an ArrayList to hold keys.
2. Insert sample entries into the HashMap and iterate over its key set to print key-value pairs.
3. Add keys to the ArrayList and use them to retrieve and print values from the HashMap.
4. Remove an entry from the HashMap by key, remove an element from the ArrayList by index, and safely remove an element using an Iterator.

* Author: Asher Mustafa
* Date: 13-10-2026
*/
import java.util.*;
// Class demonstrating HashMap and ArrayList operations
public class Something {
   // Entry point of the program
   public static void main(String[] args)
   {
        // Create a HashMap mapping Integer keys to String values
        HashMap<Integer,String>mpp = new HashMap<>();
        // Create an ArrayList to store Integer keys
        ArrayList<Integer> arr=new ArrayList<>();
        // Insert key-value pairs into the HashMap
        mpp.put(1,"Asher");
        mpp.put(2,"Mustafa");
        mpp.put(3,"Java");
        // for(Map.Entry<Integer,String>e:mpp.entrySet())
        // {
        //     System.out.println(e.getKey()+" "+e.getValue());
        // }
        // Iterate over all keys in the HashMap and print each key with its value
        for( Integer key:mpp.keySet())
        {
            System.out.println(key+" "+mpp.get(key));
        }
        // Add integer keys to the ArrayList
        arr.add(1);
        arr.add(2);
        arr.add(3);
        // Loop through the ArrayList and print the corresponding HashMap values
        for(int i=0;i<arr.size();i++){
            System.out.println(mpp.get(arr.get(i)));
        }
        // now lets try to see how we would remove an element from the hashmap
        // Remove the entry with key 2 from the HashMap
        mpp.remove(2);
        // Display remaining entries after removing key 2
        System.out.println("After removing key 2");
        for( Integer key:mpp.keySet())
        {
            System.out.println(key+" "+mpp.get(key));
        }
        // now lets try to see how we would remove an element from the arraylist
        // Remove the element at index 1 from the ArrayList
        arr.remove(1);
        // Display corresponding HashMap values for remaining ArrayList elements
        System.out.println("After removing index 1 from arraylist");
        for(int i=0;i<arr.size();i++){
            System.out.println(mpp.get(arr.get(i)));
        }
        // now lets try to see how we would remove an element from the arraylist using iterator
        // Obtain an Iterator to traverse the ArrayList safely during removal
        Iterator<Integer> it = arr.iterator();
        // Iterate while there are remaining elements
        while(it.hasNext()){
            // Fetch the next integer value from the iterator
            Integer value = it.next();
            // Check if the current value equals 3
            if(value==3){
                // Safely remove the current element using the iterator
                it.remove();
            }
        }
   }
    
    
}
