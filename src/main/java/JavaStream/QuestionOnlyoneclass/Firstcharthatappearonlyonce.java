package JavaStream.QuestionOnlyoneclass;

/*
Write a Java program using LinkedHashMap, Streams, and Optional to find the first non-repeating character in a string.

Hint =>
1. Count character frequencies in a LinkedHashMap to maintain insertion order.
2. Stream the map entries, filter entries with count equal to 1, map to the key, and call findFirst().
3. Print the first unique character using Optional.ifPresent().

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class Firstcharthatappearonlyonce 
{
 public static void main(String[] args) 
    {
        // Initialize a LinkedHashMap to record character counts in order of appearance
        Map<Character,Integer> mpp=new LinkedHashMap<>();
        
        // Define the input string to inspect
        String str="Asher Mustafa";
        // Populate the map with the frequency of each character
        for(char c:str.toCharArray())
            {
                mpp.put(c,mpp.getOrDefault(c,0)+1);
            }
        // Find the first character whose frequency is exactly 1
        Optional <Character>ch =mpp.entrySet().stream().filter(e->e.getValue()==1).map(p->p.getKey()).findFirst();
        // Print the character if a non-repeating character exists
        ch.ifPresent(c->System.out.println(c));
    }   
}
