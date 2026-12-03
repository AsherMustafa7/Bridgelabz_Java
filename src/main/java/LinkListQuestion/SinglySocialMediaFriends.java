package LinkListQuestion;

/*
 * Problem 7: Singly Linked List: Social Media Friend Connections
 * Each user node stores User ID, Name, Age, and a linked list of Friend IDs.
 * Implement adding and removing connections, mutual-friend search, friend
 * display, user search by name or ID, and friend counting.
 * Hint: Use a singly linked list of users and a nested singly linked list of
 * friend IDs. Compare the nested lists to find mutual friends.
 * Author: Asher Mustafa
 * Date: 08 - 10 - 2026
 */
// Node storing a single friend's user ID inside a user's friend list
class FriendNode {
    // Connected friend's user ID
    int id;
    // Reference to the next friend node
    FriendNode next;

    // Constructor to initialize a friend reference node
    FriendNode(int i) {
        // Store the friend's ID
        id = i;
    }
}

// Node representing a user account in the social network
class UserNode {
    // User ID and age
    int id, age;
    // User's display name
    String name;
    // Head of this user's nested singly linked list of friend IDs
    FriendNode friends;
    // Reference to the next user in the main user list
    UserNode next;

    // Constructor to initialize a user node with profile details
    UserNode(int i, String n, int a) {
        // Store user ID
        id = i;
        // Store user name
        name = n;
        // Store user age
        age = a;
    }
}

// Singly linked list managing users and their mutual friend connections
class SocialList {
    // Head pointer to the first user in the network
    private UserNode head;

    // Add a new user at the end of the user list
    void addUser(int i, String n, int a) {
        // Create a new user node
        UserNode x = new UserNode(i, n, a);
        // Set head directly if this is the first user
        if (head == null) {
            head = x;
            return;
        }
        // Start from head to find the end of the user list
        UserNode c = head;
        // Advance until reaching the last user node
        while (c.next != null)
            c = c.next;
        // Append the new user node
        c.next = x;
    }

    // Search for a user by their unique user ID
    UserNode searchId(int i) {
        // Traverse the user list from head to end
        for (UserNode c = head; c != null; c = c.next)
            // Return the user node if ID matches
            if (c.id == i)
                return c;
        // Return null if no matching user exists
        return null;
    }

    // Search for a user by their name
    UserNode searchName(String n) {
        // Traverse the user list from head to end
        for (UserNode c = head; c != null; c = c.next)
            // Return the user node if name matches ignoring case
            if (c.name.equalsIgnoreCase(n))
                return c;
        // Return null if no matching user exists
        return null;
    }

    // Check whether a user already has a specific friend ID in their friend list
    boolean has(UserNode u, int id) {
        // Traverse the user's nested friend list
        for (FriendNode f = u.friends; f != null; f = f.next)
            // Return true if the friend ID is found
            if (f.id == id)
                return true;
        // Return false if the friend ID is not present
        return false;
    }

    // Add a one-way friend ID entry to a user's friend list if not already present
    void addOne(UserNode u, int id) {
        // Skip insertion to avoid duplicate friend entries
        if (has(u, id))
            return;
        // Create a new friend node for the given ID
        FriendNode x = new FriendNode(id);
        // Insert the friend node at the front of the user's friend list
        x.next = u.friends;
        // Update the user's friend list head
        u.friends = x;
    }

    // Create a bidirectional friendship between two users by their IDs
    void connect(int a, int b) {
        // Look up both user nodes
        UserNode x = searchId(a), y = searchId(b);
        // Add each user to the other's friend list if both exist
        if (x != null && y != null) {
            addOne(x, b);
            addOne(y, a);
        }
    }

    // Remove a one-way friend ID entry from a user's friend list
    void removeOne(UserNode u, int id) {
        // Track previous and current friend nodes during traversal
        FriendNode p = null, c = u.friends;
        // Traverse the user's friend list
        while (c != null) {
            // Check if the current friend node matches the target ID
            if (c.id == id) {
                // Remove from the front if it is the first friend node
                if (p == null)
                    u.friends = c.next;
                else
                    // Otherwise bypass the current friend node
                    p.next = c.next;
                // Stop once the friend entry is removed
                return;
            }
            // Advance previous pointer
            p = c;
            // Advance current pointer
            c = c.next;
        }
    }

    // Remove the bidirectional friendship between two users
    void remove(int a, int b) {
        // Look up both user nodes
        UserNode x = searchId(a), y = searchId(b);
        // Remove each user from the other's friend list if both exist
        if (x != null && y != null) {
            removeOne(x, b);
            removeOne(y, a);
        }
    }

    // Display the names of all friends for a given user ID
    void displayFriends(int id) {
        // Find the target user node
        UserNode u = searchId(id);
        // Exit early if the user does not exist
        if (u == null)
            return;
        // Iterate through each friend ID in the user's friend list
        for (FriendNode f = u.friends; f != null; f = f.next) {
            // Resolve the friend's ID to their user node
            UserNode x = searchId(f.id);
            // Print the friend's name if the user node exists
            if (x != null)
                System.out.println(x.name);
        }
    }

    // Find and display mutual friends shared by two users
    void mutual(int a, int b) {
        // Look up both user nodes
        UserNode x = searchId(a), y = searchId(b);
        // Exit early if either user does not exist
        if (x == null || y == null)
            return;
        // Iterate over user x's friends
        for (FriendNode f = x.friends; f != null; f = f.next)
            // Check if user y also has this friend ID
            if (has(y, f.id)) {
                // Resolve the mutual friend's user node
                UserNode z = searchId(f.id);
                // Print the mutual friend's name if found
                if (z != null)
                    System.out.println(z.name);
            }
    }

    // Count the total number of friends for a given user ID
    int count(int id) {
        // Find the target user node
        UserNode u = searchId(id);
        // Initialize friend counter
        int n = 0;
        // Traverse the user's friend list and increment counter
        if (u != null)
            for (FriendNode f = u.friends; f != null; f = f.next)
                n++;
        // Return the total friend count
        return n;
    }
}

// Driver class to demonstrate social media friend connections
class SinglySocialMediaFriends {
    // Program entry point
    public static void main(String[] a) {
        // Create an empty social network list
        SocialList s = new SocialList();
        // Register user Asher
        s.addUser(1, "Asher", 20);
        // Register user Rahul
        s.addUser(2, "Rahul", 21);
        // Register user Navya
        s.addUser(3, "Navya", 20);
        // Connect Asher and Rahul as friends
        s.connect(1, 2);
        // Connect Asher and Navya as friends
        s.connect(1, 3);
        // Connect Rahul and Navya as friends
        s.connect(2, 3);
        // Print header for Asher's friends
        System.out.println("Asher friends:");
        // Display all friends of user 1 (Asher)
        s.displayFriends(1);
        // Print header for mutual friends
        System.out.println("Mutual:");
        // Display mutual friends between Asher and Rahul
        s.mutual(1, 2);
        // Print Asher's total friend count
        System.out.println("Count: " + s.count(1));
    }
}
