package LinkListQuestion;

/*
 * Problem 2: Doubly Linked List: Movie Management System
 * Each node stores Movie Title, Director, Year of Release, and Rating.
 * Implement insertion at beginning, end, and position; removal by title;
 * search by director or rating; forward and reverse display; and rating update.
 * Hint: Maintain both head and tail and update next and prev on every change.
 * Author: Asher Mustafa
 * Date: 08 - 10 - 2026
 */
// Node representing a single movie record in the doubly linked list
class MovieNode {
    // Movie title and director name
    String title, director;
    // Release year of the movie
    int year;
    // Viewer or critic rating of the movie
    double rating;
    // Pointers to the next and previous movie nodes
    MovieNode next, prev;

    // Constructor to initialize a movie node with its details
    MovieNode(String t, String d, int y, double r) {
        // Store movie title
        title = t;
        // Store director name
        director = d;
        // Store release year
        year = y;
        // Store movie rating
        rating = r;
    }
}

// Doubly linked list managing a collection of movies
class MovieList {
    // Pointers to the first and last movie nodes
    private MovieNode head, tail;

    // Insert a movie at the beginning of the list
    void addBeginning(String t, String d, int y, double r) {
        // Create a new movie node
        MovieNode x = new MovieNode(t, d, y, r);
        // If the list is empty, set both head and tail to the new node
        if (head == null)
            head = tail = x;
        else {
            // Link new node forward to the current head
            x.next = head;
            // Link current head backward to the new node
            head.prev = x;
            // Update head to the newly inserted node
            head = x;
        }
    }

    // Insert a movie at the end of the list
    void addEnd(String t, String d, int y, double r) {
        // Create a new movie node
        MovieNode x = new MovieNode(t, d, y, r);
        // If the list is empty, set both head and tail to the new node
        if (tail == null)
            head = tail = x;
        else {
            // Link current tail forward to the new node
            tail.next = x;
            // Link new node backward to the current tail
            x.prev = tail;
            // Update tail to the newly inserted node
            tail = x;
        }
    }

    // Insert a movie at a specific 1-based position
    void addPosition(int p, String t, String d, int y, double r) {
        // Insert at the beginning if position is 1 or less, or list is empty
        if (p <= 1 || head == null) {
            addBeginning(t, d, y, r);
            return;
        }
        // Start traversal from head
        MovieNode c = head;
        // Move to the node just before position p, stopping early at the tail
        for (int i = 1; i < p - 1 && c.next != null; i++)
            c = c.next;
        // Append at the end if traversal reached the tail node
        if (c == tail) {
            addEnd(t, d, y, r);
            return;
        }
        // Create the new movie node to insert between c and c.next
        MovieNode x = new MovieNode(t, d, y, r);
        // Link new node forward to c's successor
        x.next = c.next;
        // Link new node backward to c
        x.prev = c;
        // Point c's successor backward to the new node
        c.next.prev = x;
        // Point c forward to the new node
        c.next = x;
    }

    // Search for a movie node by its title
    MovieNode searchTitle(String t) {
        // Start searching from head
        MovieNode c = head;
        // Traverse until the end of the list
        while (c != null) {
            // Return the node if the title matches ignoring case
            if (c.title.equalsIgnoreCase(t))
                return c;
            // Move to the next movie node
            c = c.next;
        }
        // Return null if no movie with that title exists
        return null;
    }

    // Remove a movie from the list by its title
    void remove(String t) {
        // Find the target movie node
        MovieNode x = searchTitle(t);
        // Exit early if the movie is not found
        if (x == null)
            return;
        // Bypass x from the predecessor side, or advance head if x is first
        if (x.prev != null)
            x.prev.next = x.next;
        else
            head = x.next;
        // Bypass x from the successor side, or move tail back if x is last
        if (x.next != null)
            x.next.prev = x.prev;
        else
            tail = x.prev;
    }

    // Search and display all movies by a specific director
    void searchDirector(String d) {
        // Traverse the list from head to tail
        for (MovieNode c = head; c != null; c = c.next)
            // Display the movie if director name matches ignoring case
            if (c.director.equalsIgnoreCase(d))
                show(c);
    }

    // Search and display all movies with an exact rating match
    void searchRating(double r) {
        // Traverse the list from head to tail
        for (MovieNode c = head; c != null; c = c.next)
            // Display the movie if its rating equals the target rating
            if (c.rating == r)
                show(c);
    }

    // Update the rating of a movie identified by its title
    void updateRating(String t, double r) {
        // Locate the movie node by title
        MovieNode x = searchTitle(t);
        // Assign the new rating if the movie exists
        if (x != null)
            x.rating = r;
    }

    // Display all movies from head to tail
    void forward() {
        // Traverse forward using next pointers
        for (MovieNode c = head; c != null; c = c.next)
            show(c);
    }

    // Display all movies from tail to head
    void reverse() {
        // Traverse backward using prev pointers
        for (MovieNode c = tail; c != null; c = c.prev)
            show(c);
    }

    // Print a single movie node's details
    void show(MovieNode x) {
        // Output title, director, year, and rating
        System.out.println(x.title + " | " + x.director + " | " + x.year + " | " + x.rating);
    }
}

// Driver class to demonstrate the doubly linked list movie management system
class DoublyMovieManagement {
    // Program entry point
    public static void main(String[] a) {
        // Create an empty movie list
        MovieList m = new MovieList();
        // Add Inception at the beginning
        m.addBeginning("Inception", "Nolan", 2010, 8.8);
        // Add Interstellar at the end
        m.addEnd("Interstellar", "Nolan", 2014, 8.7);
        // Insert Avatar at position 2
        m.addPosition(2, "Avatar", "Cameron", 2009, 7.8);
        // Display all movies in forward order
        m.forward();
        // Print header for reverse traversal output
        System.out.println("Reverse:");
        // Display all movies in reverse order
        m.reverse();
        // Update Avatar's rating to 8.0
        m.updateRating("Avatar", 8.0);
        // Remove Inception from the list
        m.remove("Inception");
    }
}
