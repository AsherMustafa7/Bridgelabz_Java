package JavaStream.QuestionOnlyoneclass;

/*
Write a Java program using a LinkedHashMap and Streams to count the frequency of each non-space character in a string while preserving insertion order.

Hint =>
1. Create a LinkedHashMap<Character, Integer> to preserve the order of character appearance.
2. Iterate through str.toCharArray() and increment each character's count using getOrDefault().
3. Stream the map entries, filter out spaces, and print each character with its frequency.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.*;
public class CountCharactersinaString 
{
    public static void main(String[] args) 
    {
        // Initialize a LinkedHashMap to store character counts in insertion order
        Map<Character,Integer> mpp=new LinkedHashMap<>();
        
        // Define the input string whose characters will be counted
        String str="Asher Mustafa";
        // Traverse each character in the string and update its frequency in the map
        for(char c:str.toCharArray())
            {
                mpp.put(c,mpp.getOrDefault(c,0)+1);
            }
        // Filter out space characters and print each remaining character with its count
        mpp.entrySet().stream().filter(e->e.getKey()!=' ').forEach(e->System.out.println(e.getKey() +" "+ e.getValue()));
    }
}
