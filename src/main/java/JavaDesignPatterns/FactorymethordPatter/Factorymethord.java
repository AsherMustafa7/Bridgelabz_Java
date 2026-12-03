package JavaDesignPatterns.FactorymethordPatter;
/*
Demonstrate the Factory Method design pattern by delegating the instantiation of Notification objects (Email and SMS) to concrete factory subclasses.

Hint =>
1. Define a Notification product interface with a send method.
2. Implement concrete Email and SMS notification classes.
3. Create an abstract NotificationFactory class with an abstract create() factory method and a concrete notifyUser() method.
4. Implement EmailFactory and SMSFactory subclasses overriding create() to return the respective notification type.
5. In main, use NotificationFactory references to send both Email and SMS notifications without coupling to concrete product classes.

* Author: Asher Mustafa
* Date: 27-10-2026
*/
/*
 
public class Main {
    public static void main(String[] args) {
        String type = "EMAIL";

        if (type.equals("EMAIL")) {
            // Create EmailNotification
        } else if (type.equals("SMS")) {
            // Create SMSNotification
        }
    }
}
    The problem: Creating objects can make your code difficult to extend
    Suppose you're building a notification application. It can send messages by email or SMS.
    This works initially. But imagine adding WhatsApp notifications, push notifications, and more.

    The code that decides which object to create keeps growing. If that creation logic is repeated in multiple 
    places, maintenance becomes even harder.
    The important problem is that the calling code is tightly connected to the concrete classes it creates.

 */
// Product interface for sending notifications
interface Notification
{
    // Method to deliver the notification
    void send();
}
// Concrete product representing an Email notification
class Email implements Notification
{
    // Send an email notification
    public void send()
    {
        System.out.println("Email notification sent");
    }
}
// Concrete product representing an SMS notification
class SMS implements Notification
{
    // Send an SMS notification
    public void send()
    {
        System.out.println("SMS notification sent");
    }
}
// Abstract creator declaring the factory method and common notification workflow
abstract class NotificationFactory
{
    // Factory method to be implemented by subclasses to instantiate a Notification
    public abstract Notification create();
    // Template workflow that creates a notification and sends it
    public void notifyUser()
    {
      Notification n = create();
      n.send();
    }
}
// Concrete creator for Email notifications
class EmailFactory extends NotificationFactory
{
    // Instantiate and return an Email notification
    public Notification create()
    {
        return new Email();
    }
}
// Concrete creator for SMS notifications
class SMSFactory extends NotificationFactory
{
    // Instantiate and return an SMS notification
    public Notification create()
    {
        return new SMS();
    }
}
// Client class demonstrating the Factory Method pattern
public class Factorymethord 
{
    public static void main(String[] args) 
    {
        // Use EmailFactory to create and send an Email notification
        NotificationFactory f= new EmailFactory();
        f.notifyUser();

        // Switch to SMSFactory to create and send an SMS notification
        f= new SMSFactory();
        f.notifyUser();
    }
    
}
