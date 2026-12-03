package JavaGenerics.SometestingClasses.GenericMethord.GenericMethord3;

/*
1. Write a Java program to demonstrate a generic method with bounded type parameters inside an enum
to perform arithmetic operations (ADD, SUBTRACT, MULTIPLY, DIVIDE) on numeric values.

Hint =>
1. Define an enum Operation with constants ADD, SUBTRACT, MULTIPLY, and DIVIDE.
2. Create a generic method apply(T a, T b) bounded by Number that converts operands using doubleValue().
3. Use a switch statement on the enum instance to compute and return the result.
4. Call apply() on each Operation constant in the main method and print the results.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

// Define the main class to test the generic enum operations
public class GenericEnumImplementation
{
    // Main method serving as the program entry point
    public static void main(String[] args)
    {
        // The following code demonstrates the use of generic enums with bounded type parameters.
        // Perform addition on two integer values using Operation.ADD
        double result = Operation.ADD.apply(10,20);
        // Print the addition result
        System.out.println("Result: " + result);
        // Perform subtraction on two integer values using Operation.SUBTRACT
        double result2=  Operation.SUBTRACT.apply(10,20);
        // Print the subtraction result
        System.out.println("Result2: " + result2);
        // Perform multiplication on two integer values using Operation.MULTIPLY
        double result3=  Operation.MULTIPLY.apply(10,20);
        // Print the multiplication result
        System.out.println("Result3: " + result3);
        // Perform division on two integer values using Operation.DIVIDE
        double result4=  Operation.DIVIDE.apply(10,20);
        // Print the division result
        System.out.println("Result4: " + result4);
        // Declare a local integer variable
        int i = 5;
    }
}
// Define an enum representing basic arithmetic operations
enum Operation
{
    // Enum constants for the four arithmetic operations
    ADD, SUBTRACT, MULTIPLY,DIVIDE;
    // Generic method bounded to Number subclasses to apply the selected operation
    public <T extends Number> double apply(T a, T b)
    {
        // Initialize the result variable
        double value=0.0;
        // Switch on the current enum constant to decide the operation
        switch(this)
        {
           // Handle addition
           case ADD:
               // Convert operands to double and add them
               value = a.doubleValue() + b.doubleValue();
               // Exit the switch block
               break;
            // Handle subtraction
            case SUBTRACT:
                // Convert operands to double and subtract b from a
                value = a.doubleValue() - b.doubleValue();
                // Exit the switch block
                break;
            // Handle multiplication
            case MULTIPLY:
                // Convert operands to double and multiply them
                value = a.doubleValue() * b.doubleValue();
                // Exit the switch block
                break;
            // Handle division
            case DIVIDE:
                // Convert operands to double and divide a by b
                value = a.doubleValue() / b.doubleValue();
                // Exit the switch block
                break;
            // Handle any unexpected enum value
            default:
                // Throw an AssertionError for an unknown operation
                throw new AssertionError("Unknown operation " + this);
        }
        // Return the computed result
        return value;
    }
}
