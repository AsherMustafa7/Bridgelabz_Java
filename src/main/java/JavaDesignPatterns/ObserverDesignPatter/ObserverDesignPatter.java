package JavaDesignPatterns.ObserverDesignPatter;
/*
Demonstrate the Observer design pattern where a NewsChannel subject notifies all subscribed Subscriber observers whenever a news update is published.

Hint =>
1. Define an Observer interface with an update(String message) method.
2. Implement a Subscriber class that stores a name and prints received updates.
3. Create a NewsChannel subject class maintaining a list of Observer instances.
4. Provide subscribe(Observer) to register observers and NewUpdate(String) to notify all registered observers.
5. In main, register multiple subscribers with a NewsChannel and broadcast a breaking news message.

* Author: Asher Mustafa
* Date: 27-10-2026
*/
// Import list utilities to store registered observers
import java.util.ArrayList;
import java.util.List;
// Observer interface declaring the update callback
interface Observer
{
    // Called by the subject when a new message is published
    void update(String message);
}
// Concrete observer representing a news subscriber
class Subscriber implements Observer
{
    // Name of the subscriber
    private String name;
    // Initialize the subscriber with a name
    public Subscriber(String name)
    {
        this.name=name;
    }
    // Display the received news update
    public void update(String message)
    {
        System.out.println(name + " received message: " + message);
    }
}
// Subject class that maintains observers and broadcasts updates
class NewsChannel 
{
    // List holding all subscribed observers
    private List<Observer> oarr = new ArrayList<>();
    // Register a new observer to receive updates
    public void subscribe(Observer o)
    {
        this.oarr.add(o);
    }
    // Notify all registered observers with a new message
    public void NewUpdate(String m)
    {
        for(Observer obs: oarr)
        {
            obs.update(m);
        }
    }
}

// Client class demonstrating the Observer pattern
public class ObserverDesignPatter 
{
    public static void main(String[] args) 
    {
        // Create three subscriber instances
        Subscriber s1= new Subscriber("Subscriber 1");
        Subscriber s2= new Subscriber("Subscriber 2");
        Subscriber s3= new Subscriber("Subscriber 3");
        // Create the news channel subject
        NewsChannel nc= new NewsChannel();
        // Subscribe all three observers to the channel
        nc.subscribe(s1);
        nc.subscribe(s2);
        nc.subscribe(s3);
        // Broadcast a breaking news update to all subscribers
        nc.NewUpdate("Breaking News: Observer Design Pattern Implemented!");
    }
}
