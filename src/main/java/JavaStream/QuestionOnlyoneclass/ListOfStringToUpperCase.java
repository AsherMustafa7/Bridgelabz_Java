package JavaStream.QuestionOnlyoneclass;

/*
Write a Java program using Streams to convert each string in a list to uppercase and print each result.

Hint =>
1. Create a List<String> containing sample names.
2. Stream the list, transform each string to uppercase with map(s -> s.toUpperCase()), and print each element with forEach().

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.*;
public class ListOfStringToUpperCase 
{
    public static void main(String[] args) 
    {
        // Initialize a list of sample strings
        List<String> str= Arrays.asList("Asher","Navya","Horahora");
        // Convert each string to uppercase and print it on a separate line
        str.stream().map(s->s.toUpperCase()).forEach(e->System.out.println(e));
    }
}
