package OptionalClasses.ifPresentOrElsetest;

/*
Write a Java program to demonstrate Optional.ifPresentOrElse() on both a present String value and an empty Optional.

Hint =>
1. Create a non-empty Optional<String> using Optional.of() and print its value via ifPresentOrElse().
2. Create an empty Optional<String> using Optional.empty() and run the fallback Runnable via ifPresentOrElse().

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.*;

public class ifPresentOrElsetest 
{
    public static void main(String[] args) 
    {
        // Create an Optional containing the string "Asher"
        Optional <String> str= Optional.of("Asher");
        // Print the string if present, otherwise print a fallback message
        str.ifPresentOrElse(s->System.out.println(s),()->System.out.println("Nothing is found here"));
        // Create an empty Optional with no value
        Optional <String> str2=Optional.empty();
        // Run the fallback action since str2 is empty
        str2.ifPresentOrElse(s->System.out.println(s),()->System.out.println("Nothing is found here"));
    }
}
