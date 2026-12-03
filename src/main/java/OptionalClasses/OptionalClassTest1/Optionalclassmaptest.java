package OptionalClasses.OptionalClassTest1;

/*
Write a Java program using Streams and Optional to transform a list of strings to uppercase both directly and wrapped inside Optional objects.

Hint =>
1. Create a List<String> of sample strings and print the original list.
2. Transform each element to uppercase using stream().map() and print the resulting list.
3. Wrap each uppercase string in an Optional using Optional.of(), collect into a list, and print each value via ifPresent(System.out::println).

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.*;
public class Optionalclassmaptest 
{
    public static void main(String [] args)
    {
        // Initialize a list of sample strings
        List<String> narr = Arrays.asList("Asher","hello","How are you");
        // Print the original list of strings
        System.out.println(narr);
        // Convert each string to uppercase and collect into a new list
        List<String> result=narr.stream().map(s -> s.toUpperCase()).toList();

        // Print the list of uppercase strings
        System.out.println(result);
        // Convert each string to uppercase and wrap each result inside an Optional
        List<Optional<String>> result2=narr.stream().map(s -> Optional.of(s.toUpperCase())).toList();
        // Iterate over the Optional list and print each present value using a method reference
        result2.forEach(s->s.ifPresent(System.out::println));
    }
}

// Hello my name is Asher 