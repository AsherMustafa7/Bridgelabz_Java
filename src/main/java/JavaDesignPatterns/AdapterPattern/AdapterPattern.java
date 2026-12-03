package JavaDesignPatterns.AdapterPattern;
/*
Demonstrate the Adapter design pattern by allowing an existing legacy class with an incompatible interface to work with a new target interface.

Hint =>
1. Define the target interface (TheNewTHing) with NewMethod.
2. Create the adaptee class (TheOldThing) with OldMethod.
3. Implement an Adapter class that implements TheNewTHing and wraps a TheOldThing instance.
4. Delegate NewMethod calls inside Adapter to OldMethod on the wrapped instance.
5. In main, instantiate Adapter with TheOldThing and invoke NewMethod.

* Author: Asher Mustafa
* Date: 27-10-2026
*/
// Target interface expected by the client
interface TheNewTHing
{
    // New method signature expected by clients
    void NewMethod(String f);
}
// Existing legacy class (adaptee) with an incompatible method signature
class TheOldThing
{
    // Legacy method to be adapted
    public void OldMethod(String f)
    {
        System.out.println("Helooo what is up my friend: " + f);
    }
}
// Adapter class that bridges TheNewTHing interface to TheOldThing
class Adapter implements TheNewTHing
{
    // Reference to the wrapped legacy object
    private TheOldThing old;
    // Constructor accepting the legacy object to adapt
    public Adapter(TheOldThing old)
    {
        this.old=old;
    }
    // Implement the target method by delegating to the legacy method
    public void NewMethod(String f)
    {
        old.OldMethod(f);
    }
}

// Client class demonstrating the Adapter pattern
public class AdapterPattern 
{
    public static void main(String[] args) 
    {
        // Wrap a new TheOldThing instance inside the Adapter
        Adapter a= new Adapter(new TheOldThing());
        // Call the new interface method, which delegates to the old method
        a.NewMethod("Hello");
    }
}
