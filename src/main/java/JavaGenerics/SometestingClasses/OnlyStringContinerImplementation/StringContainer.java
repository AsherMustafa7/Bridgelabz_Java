package JavaGenerics.SometestingClasses.OnlyStringContinerImplementation;

/*
1. Write a Java class StringContainer that implements the generic Container<T> interface specifically for String values.

Hint =>
1. Implement Container<String> in the StringContainer class.
2. Maintain a private String field str to store the item.
3. Override add(String item) to assign the String value and get() to return the stored String.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

// Define a concrete class implementing the generic Container interface for String type
public class StringContainer implements Container<String>{
    // Private field to store the String item
    private String str;
    // Override add() to store the given String in the container
    @Override
    public void add(String item) {
        // Assign the passed String to the instance field
        this.str=item;
    }

    // Override get() to return the stored String
    @Override
    public String get() {
        // Return the currently stored String value
        return str;
    }
}
