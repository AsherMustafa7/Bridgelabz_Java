package JavaDesignPatterns.AbstractFactory;
/*
Demonstrate the Abstract Factory design pattern by creating families of related UI components (Button and Checkbox) for Windows and Mac platforms without specifying their concrete classes.

Hint =>
1. Define abstract product interfaces (Button and Checkbox) with a render method.
2. Implement concrete Windows and Mac variants of Button and Checkbox.
3. Define a GUIFactory interface with factory methods to create a Button and a Checkbox.
4. Implement WindowsFactory and MacFactory to instantiate platform-specific UI components.
5. In main, use a GUIFactory reference to create and render a Button and Checkbox.

* Author: Asher Mustafa
* Date: 27-10-2026
*/
// Abstract product interface for a UI button
interface Button
{
    // Method to render the button
    void render();
}
// Abstract product interface for a UI checkbox
interface Checkbox
{
    // Method to render the checkbox
    void render();
}
// Concrete product representing a Windows-style button
class WindowsButton implements Button
{
    // Render the Windows button
    public void render()
    {
        System.out.println("Rendering Windows Button");
    }
}
// Concrete product representing a Windows-style checkbox
class WindowsCheckbox implements Checkbox
{
    // Render the Windows checkbox
    public void render()
    {
        System.out.println("Rendering Windows Checkbox");
    }
}
// Concrete product representing a Mac-style button
class MacButton implements Button
{
    // Render the Mac button
    public void render()
    {
        System.out.println("Rendering Mac Button");
    }
}
// Concrete product representing a Mac-style checkbox
class MacCheckbox implements Checkbox
{
    // Render the Mac checkbox
    public void render()
    {
        System.out.println("Rendering Mac Checkbox");
    }
}
// Abstract factory interface for creating families of UI components
interface GUIFactory
{
    // Factory method to create a Button
    Button CreateButton();
    // Factory method to create a Checkbox
    Checkbox CreateCheckbox();
}
// Concrete factory that produces Windows UI components
class WindowsFactory implements GUIFactory
{
    // Create and return a WindowsButton
    public Button CreateButton()
    {
        return new WindowsButton();
    }
    // Create and return a WindowsCheckbox
    public Checkbox CreateCheckbox()
    {
        return new WindowsCheckbox();
    }
}
// Concrete factory that produces Mac UI components
class MacFactory implements GUIFactory
{
    // Create and return a MacButton
    public Button CreateButton()
    {
        return new MacButton();
    }
    // Create and return a MacCheckbox
    public Checkbox CreateCheckbox()
    {
        return new MacCheckbox();
    }
}
// Client class demonstrating the Abstract Factory pattern
public class AbstractFactory 
{
    public static void main(String[] args) 
    {
        // Instantiate a MacFactory through the GUIFactory interface
        GUIFactory f= new MacFactory();
        // Create a Button using the selected factory
        Button b= f.CreateButton();
        // Create a Checkbox using the selected factory
        Checkbox c= f.CreateCheckbox();
        // Render the created button
        b.render();
        // Render the created checkbox
        c.render();
    }
}
