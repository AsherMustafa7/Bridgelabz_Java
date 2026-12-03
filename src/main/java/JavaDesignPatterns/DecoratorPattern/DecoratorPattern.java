package JavaDesignPatterns.DecoratorPattern;
/*
Demonstrate the Decorator design pattern by dynamically adding ingredients (Milk and Sugar) to a SimpleCoffee object without modifying its class.

Hint =>
1. Define a Coffee interface with a getDescription method.
2. Implement SimpleCoffee as the base component returning "Simple Coffee".
3. Create MilkDecorator and SugarDecorator classes implementing Coffee and wrapping another Coffee object.
4. Override getDescription in each decorator to append its add-on to the wrapped coffee's description.
5. In main, wrap SimpleCoffee with each decorator and print their descriptions.

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// Component interface representing a coffee beverage
interface Coffee
{
    // Return a description of the coffee
    String getDescription();
}
// Concrete component representing a plain coffee
class SimpleCoffee implements Coffee
{
    // Return the base coffee description
    public String getDescription()
    {
        return "Simple Coffee";
    }
}

// Concrete decorator that adds milk to a Coffee
class MilkDecorator implements Coffee
{
    // Wrapped Coffee instance
    private Coffee c;
    // Constructor accepting the Coffee object to decorate
    public MilkDecorator(Coffee c)
    {
        this.c=c;
    }
    // Append ", Milk" to the wrapped coffee's description
    public String getDescription()
    {
        return c.getDescription() + ", Milk";
    }
}
// Concrete decorator that adds sugar to a Coffee
class SugarDecorator implements Coffee
{
    // Wrapped Coffee instance
    private Coffee c;
    // Constructor accepting the Coffee object to decorate
    public SugarDecorator(Coffee c)
    {
        this.c=c;
    }
    // Append ", Sugar" to the wrapped coffee's description
    public String getDescription()
    {
        return c.getDescription() + ", Sugar";
    }
}

// Client class demonstrating the Decorator pattern
public class DecoratorPattern 
{
    public static void main(String[] args) 
    {
        // Decorate a SimpleCoffee with MilkDecorator
        MilkDecorator md= new MilkDecorator(new SimpleCoffee());
        // Decorate a SimpleCoffee with SugarDecorator
        SugarDecorator sd= new SugarDecorator(new SimpleCoffee());
        // Print the milk-decorated coffee description
        System.out.println(md.getDescription());
        // Print the sugar-decorated coffee description
        System.out.println(sd.getDescription());
    }
   
}
