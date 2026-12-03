package JavaExceptions.Assignment2.UserRegistrations;

/*
Write a Java program to manage user registrations and existence checks using custom checked exceptions.

Hint =>
1. Define two custom checked exceptions: UserAlreadyExistsException and UserNotFoundException.
2. Create a UserService class backed by a HashSet with registerUser and checkUserExistence methods that throw the respective custom exceptions.
3. In main, test duplicate user registration and checking a non-existent user inside separate try-catch blocks.

* Author: Asher Mustafa
* Date: 21-10-2026
*/

// Import HashSet to store unique registered usernames
import java.util.HashSet;
// Import Set interface for the users collection
import java.util.Set;

// Custom checked exception thrown when registering an already existing user
class UserAlreadyExistsException extends Exception {
    // Constructor passing the error message to Exception
    public UserAlreadyExistsException(String message) {
        // Call parent constructor with message
        super(message);
    }
}

// Custom checked exception thrown when looking up a non-existent user
class UserNotFoundException extends Exception {
    // Constructor passing the error message to Exception
    public UserNotFoundException(String message) {
        // Call parent constructor with message
        super(message);
    }
}

// Service class handling user registration and lookup
class UserService {
    // Set storing registered usernames to prevent duplicates
    private Set<String> users = new HashSet<>();

    // Registers a new user or throws UserAlreadyExistsException if already present
    public void registerUser(String username)
            throws UserAlreadyExistsException {

        // Check whether the username is already registered
        if (users.contains(username)) {
            // Throw custom exception for duplicate registration
            throw new UserAlreadyExistsException(
                "User already exists: " + username
            );
        }

        // Add the new username to the set
        users.add(username);
        // Print registration confirmation
        System.out.println("User registered: " + username);
    }

    // Verifies whether a user exists or throws UserNotFoundException
    public void checkUserExistence(String username)
            throws UserNotFoundException {

        // Check whether the username is absent from the set
        if (!users.contains(username)) {
            // Throw custom exception when the user is not found
            throw new UserNotFoundException(
                "User not found: " + username
            );
        }

        // Print confirmation that the user exists
        System.out.println("User exists: " + username);
    }
}

// Main class demonstrating custom exceptions for user registration and lookup
public class UserRegistrations {
    // Entry point of the program
    public static void main(String[] args) {
        // Instantiate UserService
        UserService service = new UserService();

        // Test registering a user and attempting a duplicate registration
        try {
            // Register "Asher" for the first time (succeeds)
            service.registerUser("Asher");
            // Attempt to register "Asher" again (throws UserAlreadyExistsException)
            service.registerUser("Asher");
        // Handle duplicate user registration exception
        } catch (UserAlreadyExistsException e) {
            // Print the duplicate user error message
            System.out.println(e.getMessage());
        }

        // Test checking existence of an unregistered user
        try {
            // Check for "Rahul" who has not been registered (throws UserNotFoundException)
            service.checkUserExistence("Rahul");
        // Handle user not found exception
        } catch (UserNotFoundException e) {
            // Print the user not found error message
            System.out.println(e.getMessage());
        }
    }
}
