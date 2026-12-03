package OptionalClasses.OptionalClassTest1;

/*
Write a Java program to demonstrate the difference between eager evaluation in Optional.orElse() and lazy evaluation in Optional.orElseGet().

Hint =>
1. Define a helper method getDefaultName() that logs a message when invoked and returns "Unknown".
2. Call orElse(getDefaultName()) on a non-empty Optional to observe that the fallback method is still eagerly evaluated.
3. Call orElseGet(() -> getDefaultName()) on an empty Optional to observe lazy evaluation via a Supplier lambda.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.*;
public class OptionalClassTest1 
{
    // Helper method that prints a trace message and returns a default name
    static String getDefaultName() {
        // Log whenever the default value supplier is executed
        System.out.println("Creating default");
        // Return the fallback name
        return "Unknown";
    }

    public static void main(String[] args) {
        // Create a non-empty Optional holding "Asher"
        Optional<String> name = Optional.of("Asher");

        // Retrieve the value with orElse(); getDefaultName() runs eagerly even though a value is present
        String a = name.orElse(getDefaultName());
        // Print the resolved value ("Asher")
        System.out.println(a);
        
        // Create an empty Optional containing no value
        Optional<String> name2= Optional.empty();
        // Retrieve the value with orElseGet(); supplier executes lazily because name2 is empty
        String b = name2.orElseGet(() -> getDefaultName());
        // Print the fallback value ("Unknown")
        System.out.println(b);
}
}