package JavaDesignPatterns.MediatorPattern;

/*
Mediator Design Pattern (Category: Behavioral)
Defines a central mediator object that encapsulates how a set of colleague objects
interact, promoting loose coupling by preventing objects from referring to each other directly.
This program demonstrates a ChatRoom mediator coordinating messages between ChatUser colleagues.

Hint =>
1. Define a ChatMediator interface with methods to register users and relay messages.
2. Create an abstract User colleague holding a reference to the ChatMediator and its name.
3. Implement ConcreteChatRoom to track registered users and broadcast messages to all except the sender.
4. Implement ChatUser and demonstrate multi-user communication routed through the ChatRoom in main().

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.ArrayList;
import java.util.List;

// Mediator interface declaring communication and registration methods
interface ChatMediator {
    // Register a new user with the chat room
    void addUser(User user);

    // Broadcast a message from a sender to all other registered users
    void sendMessage(String message, User sender);
}

// Abstract Colleague class that communicates only via the ChatMediator
abstract class User {
    // Reference to the central mediator
    protected final ChatMediator mediator;
    // Display name of the user
    protected final String name;

    // Initialize the user with a mediator and a name
    public User(ChatMediator mediator, String name) {
        this.mediator = mediator;
        this.name = name;
    }

    // Return the user's name
    public String getName() {
        return name;
    }

    // Send a message through the mediator
    public abstract void send(String message);

    // Receive a message forwarded by the mediator
    public abstract void receive(String message, String senderName);
}

// Concrete Mediator managing the list of users and routing messages
class ChatRoom implements ChatMediator {
    // Internal list of participating users
    private final List<User> users = new ArrayList<>();

    // Add a user to the chat room roster
    @Override
    public void addUser(User user) {
        users.add(user);
        System.out.println("[ChatRoom] " + user.getName() + " joined the room.");
    }

    // Forward the message to every user except the original sender
    @Override
    public void sendMessage(String message, User sender) {
        for (User user : users) {
            // Avoid echoing the message back to the sender
            if (user != sender) {
                user.receive(message, sender.getName());
            }
        }
    }
}

// Concrete Colleague representing an individual participant in the chat room
class ChatUser extends User {
    // Construct a ChatUser bound to the given ChatMediator
    public ChatUser(ChatMediator mediator, String name) {
        super(mediator, name);
    }

    // Delegate message delivery to the mediator
    @Override
    public void send(String message) {
        System.out.println(name + " sends: \"" + message + "\"");
        mediator.sendMessage(message, this);
    }

    // Display a received message from another colleague
    @Override
    public void receive(String message, String senderName) {
        System.out.println("  -> " + name + " received from " + senderName + ": \"" + message + "\"");
    }
}

// Client class demonstrating the Mediator Design Pattern
public class MediatorPattern {
    public static void main(String[] args) {
        // Create the central ChatRoom mediator
        ChatMediator chatRoom = new ChatRoom();

        // Create colleague users connected to the same mediator
        User alice = new ChatUser(chatRoom, "Alice");
        User bob = new ChatUser(chatRoom, "Bob");
        User charlie = new ChatUser(chatRoom, "Charlie");

        // Register all users in the chat room
        chatRoom.addUser(alice);
        chatRoom.addUser(bob);
        chatRoom.addUser(charlie);

        System.out.println();

        // Users communicate solely via the mediator without direct references to each other
        alice.send("Hello everyone! Ready for the design review?");
        System.out.println();
        bob.send("Yes, I am ready!");
    }
}
