package JavaConstructor.level1;

/*
 * Question:
 * Create a Book class with attributes title, author, and price. Provide both default and parameterized constructors.
 *
 * Hint:
 * Create a default constructor and a parameterized constructor. Use them to initialize and display Book objects.
 *
 * Author: Asher Mustafa
 * Date: 30 - 09 - 2026
 */

// Define the Book class with default and parameterized constructors
public class Book {
    // Declare a private field for the book title
    private String title;
    // Declare a private field for the book author
    private String author;
    // Declare a private field for the book price
    private double price;

    // Default constructor initializing attributes with default values via constructor chaining
    public Book() {
        // Call the parameterized constructor with default title, author, and price
        this("Unknown", "Unknown", 0.0);
    }

    // Parameterized constructor to initialize book attributes with provided values
    public Book(String title, String author, double price) {
        // Assign the title to the instance variable
        this.title = title;
        // Assign the author to the instance variable
        this.author = author;
        // Assign the price to the instance variable
        this.price = price;
    }

    // Method to display book details
    public void displayDetails() {
        // Print the book title
        System.out.println("Title: " + title);
        // Print the book author
        System.out.println("Author: " + author);
        // Print the book price
        System.out.println("Price: " + price);
    }

    // Main method to test default and parameterized constructors
    public static void main(String[] args) {
        // Create a Book object using the default constructor
        Book book1 = new Book();
        // Create a Book object using the parameterized constructor
        Book book2 = new Book("The Alchemist", "Paulo Coelho", 450.0);
        // Print label for default constructor output
        System.out.println("Default Constructor:");
        // Display details of the first book
        book1.displayDetails();
        // Print label for parameterized constructor output
        System.out.println("\nParameterized Constructor:");
        // Display details of the second book
        book2.displayDetails();
    }
}
