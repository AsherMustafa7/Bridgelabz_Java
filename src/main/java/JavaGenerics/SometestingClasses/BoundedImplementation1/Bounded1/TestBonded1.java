package JavaGenerics.SometestingClasses.BoundedImplementation1.Bounded1;

/*
 * Problem Statement: Demonstrate multiple upper bounds on a generic type parameter where the type extends Number and implements Printable.
 * Hint => Define Box<T extends Number & Printable> and pass a MyNumber class that extends Number and implements Printable.
 * Author: Asher Mustafa
 * Date: 19-10-2026
 */



// Main class testing a generic Box with multiple type bounds
public class TestBonded1 
{
    // Main entry point of the program
    public static void main(String[] args) {
        // Create a MyNumber instance with value 12
        MyNumber obj1 = new MyNumber(12);
        // Wrap obj1 in a generic Box bounded by Number and Printable
        Box<MyNumber> box = new Box<>(obj1);
        // Retrieve the stored MyNumber and invoke its print method
        box.getItem().print();
    }
}
// Generic Box class restricting T to types that extend Number and implement Printable
 class Box<T extends Number & Printable>
{
    // Field storing the bounded generic item
    private T item;

    // Constructor to initialize the Box with an item
    public Box(T item) {
        // Assign the provided item to the field
        this.item = item;
    }

    // Setter method to update the stored item
    public void setItem(T item) {
        // Replace the stored item with the new value
        this.item = item;
    }

    // Getter method to retrieve the stored item
    public T getItem() {
        // Return the stored item
        return item;
    }
}
// Interface defining a printable contract
interface Printable
{
    // Abstract method for printing the implementing object's state
    void print();
}
// Custom numeric class extending Number and implementing Printable to satisfy Box bounds
class MyNumber extends Number implements Printable
{
    // Underlying integer value stored by MyNumber
    private int value;
    // Constructor initializing MyNumber with an integer value
    MyNumber(int value)
    {
        // Store the provided integer value
        this.value=value;
    }
    
    // Implement print from the Printable interface
    @Override
    public void print() {
        // Display the numeric value
        System.out.println("MyNumber: " + value);
    }

    // Return the value as an int
    @Override
    public int intValue() {
        // Return the integer value
        return value;
    }

    // Return the value as a long
    @Override
    public long longValue() {
        // Return the value widened to long
        return value;
    }

    // Return the value as a float
    @Override
    public float floatValue() {
        // Return the value widened to float
        return value;
    }

    // Return the value as a double
    @Override
    public double doubleValue() {
        // Return the value widened to double
        return value;
    }
}