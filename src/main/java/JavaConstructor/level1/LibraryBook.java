package JavaConstructor.level1;

/*
 * Question:
 * Library Book System: Create a Book class with attributes title, author, price, and availability. Implement a method to borrow a book.
 *
 * Hint:
 * Because Practice 1 already uses Book.java and all files share the same package, this file uses LibraryBook so the complete practice set can compile together. Use borrowBook() to change availability.
 *
 * Author: Asher Mustafa
 * Date: 30 - 09 - 2026
 */

// Class representing a library book with borrow functionality
public class LibraryBook {
    // Store the book's title
    private String title;
    // Store the book's author
    private String author;
    // Store the book's price
    private double price;
    // Track whether the book is currently available for borrowing
    private boolean availability;
    // Default constructor delegating to the parameterized constructor with empty defaults
    public LibraryBook()
    {
        // Initialize book fields with default empty/zero/false values
        this("", "", 0.0, false);
    }
    // Parameterized constructor to initialize all book attributes
    public LibraryBook(String title, String author, double price, boolean availability) {
        // Set the book title
        this.title = title;
        // Set the book author
        this.author = author;
        // Set the book price
        this.price = price;
        // Set the initial availability status
        this.availability = availability;
    }
    // Copy constructor to clone another LibraryBook instance
    public LibraryBook(LibraryBook other) {
        // Copy title from the other book
        this.title = other.title;
        // Copy author from the other book
        this.author = other.author;
        // Copy price from the other book
        this.price = other.price;
        // Copy availability status from the other book
        this.availability = other.availability;
    }
    // Getter method to retrieve the book title
    public String getTitle() {
        // Return the current title
        return title;
    }
    // Getter method to retrieve the book author
    public String getAuthor() {
        // Return the current author
        return author;
    }
    // Getter method to retrieve the book price
    public double getPrice() {
        // Return the current price
        return price;
    }
    // Setter method to update the book title
    public void setTitle(String title) {
        // Assign the new title
        this.title = title;
    }
    // Setter method to update the book author
    public void setAuthor(String author) {
        // Assign the new author
        this.author = author;
    }
    // Setter method to update the book price
    public void setPrice(double price) {
        // Assign the new price
        this.price = price;
    }
    // Method to borrow the book if it is available
    public void borrowBook() {
        // Check if the book is currently available
        if (availability) {
            // Mark the book as no longer available
            availability = false;
            // Confirm successful borrowing
            System.out.println("Book borrowed successfully.");
        } else {
            // Inform the user that the book cannot be borrowed
            System.out.println("Book is not available.");
        }
    }

    // Method to display all details of the book
    public void displayDetails() {
        // Print the book title
        System.out.println("Title: " + title);
        // Print the book author
        System.out.println("Author: " + author);
        // Print the book price
        System.out.println("Price: " + price);
        // Print the availability status
        System.out.println("Available: " + availability);
    }

    // Main method to test creating, displaying, and borrowing a book
    public static void main(String[] args) {
        // Create an available LibraryBook instance
        LibraryBook book = new LibraryBook("Java Basics", "Asher", 500.0, true);
        // Display initial book details
        book.displayDetails();
        // Borrow the book to change its availability
        book.borrowBook();
        // Print heading before showing updated details
        System.out.println("After Borrowing:");
        // Display updated book details
        book.displayDetails();
    }
}
