package JavaGenerics.SometestingClasses.GenericMethord.GenericWildcards.GenericWildcardtest1;

/*
1. Write a Java program to demonstrate unbounded (?), upper-bounded (? extends Number),
and lower-bounded (? super Integer) generic wildcards with ArrayList.

Hint =>
1. Create an ArrayList of Integers and an ArrayList of Strings.
2. Define printArraylist(ArrayList<?>) to read and print elements from any list type.
3. Define printArraylist2(ArrayList<? extends Number>) to read numeric elements safely.
4. Define addToList(ArrayList<? super Integer>, Integer) to add Integer values using a lower-bounded wildcard.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

// Import ArrayList for creating dynamic list collections
import java.util.ArrayList;
// Define the class demonstrating generic wildcards
public class GenericWIldcardtest1 
{
    // please remeber as you can see we are only printing the valuse that is reading the values so 
    // we can use the unbounded wildcards here as we are not writing any values to the list
    // if we are writing values to the list then we can use the bounded wildcards here
    // Main method serving as the program entry point
    public static void main(String[] args) 
    {
        // Create an ArrayList to hold Integer elements
        ArrayList<Integer> intList = new ArrayList<>();
        // Add integer 10 to intList
        intList.add(10);
        // Add integer 20 to intList
        intList.add(20);
        // Create an ArrayList to hold String elements
        ArrayList<String> strList = new ArrayList<>();
        // Add "Hello" to strList
        strList.add("Hello");
        // Add "World" to strList
        strList.add("World");
        // Create an instance of GenericWIldcardtest1 to invoke instance methods
        GenericWIldcardtest1 obj = new GenericWIldcardtest1();
        // Print strList using the unbounded wildcard method
        obj.printArraylist(strList);
        // Print a blank line for readability
        System.out.println();
        // Print intList using the upper-bounded wildcard method
        obj.printArraylist2(intList);
        // Print a blank line for readability
        System.out.println();
        // use the addtolist method to add values to the list
        // Add 200 to intList using the lower-bounded wildcard method
        obj.addToList(intList,200);
        // Print a blank line for readability
        System.out.println();
        // Print the updated intList using the unbounded wildcard method
        obj.printArraylist(intList);
    }
    // Method accepting an ArrayList of any type using an unbounded wildcard
    public void printArraylist(ArrayList<?> ls)
    {
        // Iterate over each element as Object
        for(Object element:ls)
        {
            // Print the current element followed by a space
            System.out.print(element+" ");
        }
    }
    // Method accepting an ArrayList of Number or any of its subclasses
    public void printArraylist2(ArrayList<? extends Number> ls)
    {
        // Iterate over each element in the numeric list
        for(Object element:ls)
        {
            // Print the current element followed by a space
            System.out.print(element+" ");
            // nothing I am write object here cause we dont really know which one will it be , would it be integer or double or float so we are just writing object here
            // if we try to do something else like 
            // ls.add(10); // this will give an error as we dont know what type of list it is so we cannot add any value to it
            // we can only read from the list, not write to it
            // cause the Number the above class and other like integer and double are all subclasses of Number
            // so we dont know which one it is so we cannot add any value to it
        }
    }
    // okay a few things to keep in my as you can see i name both of the function differenly 
    // cause if i name both of the function same then it will give me an error as the compiler will not be able to differentiate between the two functions
    // this is because ava uses a process called type erasure for generics. At runtime, the generic type arguments are erased, so both methods effectively have this parameter type:
    

    // WHAT IF I WANT TO ADD VALUES TO THE LIST THEN I CAN USE BOUNDED WILDCARDS LIKE THIS
    // Method accepting an ArrayList of Integer or any superclass of Integer to allow adding Integers
    public void addToList(ArrayList<? super Integer> ls,Integer value)
    {
        // Add the Integer value into the lower-bounded wildcard list
        ls.add(value);;
        // Iterate through the updated list and print each element
        for(Object element:ls)
        {
            // Print the current element followed by a space
            System.out.print(element+" ");
        }
        // this works cause Integer is a subclass of Number , that means if we write ls.add(10);
        // then it works, now ls.add(0.5) will not work as 0.5 is a double and not an integer
        // cause its like number -> Integer and Number -> double and Number -> Float and Number -> Long and Number -> Short and Number -> Byte
        // so ? super Integer means that it can be any superclass of Integer, so it can be Number or Object but not Double or Float or Long or Short or Byte
        // so even if the ? is a Number or object then it will work cause Integer is a subclass of Number and Object is a superclass of Number

    }
}
