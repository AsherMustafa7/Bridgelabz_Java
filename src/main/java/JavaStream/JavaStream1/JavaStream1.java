package JavaStream.JavaStream1;

/*
Write a Java program using Streams to convert a list of strings to uppercase and display both the original and transformed lists.

Hint =>
1. Create a List<String> containing sample strings.
2. Print the original list.
3. Use stream().map(s -> s.toUpperCase()).toList() to convert each string to uppercase and print the resulting list.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.Arrays;
import java.util.List;

public class JavaStream1 
{
    public static void main(String[] args) 
    {
         // Initialize a list of sample strings
         List<String> narr = Arrays.asList("Asher","hello","How are you");
        // Print the original list before transformation
        System.out.println(narr);
        // Convert each string in the list to uppercase using Stream.map()
        List<String> result=narr.stream().map(s -> s.toUpperCase()).toList();

        // Print the resulting list of uppercase strings
        System.out.println(result);
    }
}
