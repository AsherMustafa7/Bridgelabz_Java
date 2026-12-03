package JavaDesignPatterns.SingleltonDesign;
/*
Demonstrate the Singleton design pattern using eager initialization so only a single instance of Config is ever created and shared across the application.

Hint =>
1. Create a Config class with a private static final instance initialized eagerly.
2. Make the Config constructor private to prevent external instantiation.
3. Provide a public static getInstance() method that returns the single instance.
4. In main, retrieve two references via getInstance(), invoke display(), and verify both references point to the same object.

* Author: Asher Mustafa
* Date: 27-10-2026
*/
// Singleton class managing shared configuration
class Config
{
    // Eagerly created single instance of Config
    private static final Config instance = new Config();
    // Private constructor prevents instantiation from outside the class
    private Config()
    {
        System.out.println("config object created");
    }
    // Global access point returning the sole Config instance
    public static Config getInstance()
    {
        return instance;
    }
    // Sample instance method on the singleton
    public void display()
    {
        System.out.println("display method called");
    }
}
// Client class demonstrating the Singleton pattern
public class SingletonDesgin 
{
    public static void main(String[] args) 
    {
        // Obtain the singleton instance twice
        Config c1= Config.getInstance();
        Config c2= Config.getInstance();
        // Call display on both references
        c1.display();
        c2.display();
        // Verify that both references refer to the exact same object (prints true)
        System.out.println(c1==c2);
    }
}
