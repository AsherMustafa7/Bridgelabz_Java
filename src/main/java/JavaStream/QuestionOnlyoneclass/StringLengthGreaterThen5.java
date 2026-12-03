package JavaStream.QuestionOnlyoneclass;

/*
Write a Java program using Streams to filter and print all strings from a list whose length is greater than 5.

Hint =>
1. Create a List<String> with strings of varying lengths.
2. Filter the stream using s -> s.length() > 5.
3. Print each matching string using forEach().

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.Arrays;
import java.util.List;

public class StringLengthGreaterThen5 {
    public static void main(String[] args) 
    {
        // Initialize a list of strings with varying lengths
        List<String> str= Arrays.asList("Asher","Navya","Horahora");
        // Filter strings with length strictly greater than 5 and print each match
        str.stream().filter(s->s.length()>5).forEach(e->System.out.println(e+" "));
        
    }
}
