package OptionalClasses.OptionalClassTest1;

/*
Write a Java program using Streams and Optional to convert a list of strings to uppercase, wrap them in Optional objects, and print the unwrapped values.

Hint =>
1. Create a List<String> with sample string values.
2. Map each string to an Optional containing its uppercase form and collect into a List<Optional<String>>.
3. Print the list directly and then unwrap and print each element using forEach() with Optional.ifPresent().

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionalClassList {
    public static void main(String[] args) {
    
        // we learn to create an optional list and print the values using for each loop and also by converting them to upper case
        // Initialize a list of sample strings
        List<String> arr = Arrays.asList("Asher","hello","How are you");
        // Convert each string to uppercase, wrap it in an Optional, and collect into a list
        List<Optional<String>> str= arr.stream().map( s->Optional.of(s.toUpperCase()) ).toList();
        // Print the list of Optional objects directly
        System.out.println(str);
        // Print a heading before unwrapping elements via forEach
        System.out.println("Printing through foreach");
        // Unwrap and print each present uppercase string using ifPresent()
        str.forEach(s->s.ifPresent(t->System.out.println(t)));

    }
}
