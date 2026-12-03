package JavaConstructor.Extras;
/*
 * Question:
 * Book Library System: Design a Book class with ISBN public, title protected, and author private. Set and get author. Create subclass EBook to access ISBN and title.
 *
 * Hint:
 * All requested files share one package and Practice 1 already uses Book, so this implementation uses EBook as the public class name. Demonstrate public, protected, and private access.
 *
 * Author: Asher Mustafa
 * Date: 30 - 09 - 2026
 */

// Define the EBook class demonstrating public, protected, and private access modifiers
public class EBook {
    // Declare a public field to store the book ISBN
    public String ISBN;
    // Declare a protected field to store the book title
    protected String title;
    // Declare a private field to store the book author
    private String author;

    // Parameterized constructor to initialize book attributes
    public EBook(String ISBN, String title, String author) {
        // Assign the ISBN to the instance variable
        this.ISBN = ISBN;
        // Assign the title to the instance variable
        this.title = title;
        // Assign the author to the instance variable
        this.author = author;
    }

    // Getter method to retrieve the private author field
    public String getAuthor() { return author; }
    // Setter method to modify the private author field
    public void setAuthor(String author) { this.author = author; }

    // Method to display all details of the book
    public void displayDetails() {
        // Print the book ISBN
        System.out.println("ISBN: " + ISBN);
        // Print the book title
        System.out.println("Title: " + title);
        // Print the book author
        System.out.println("Author: " + author);
    }

    // Main method to test EBook and LibraryEBook access control
    public static void main(String[] args) {
        // Create a LibraryEBook object with initial values
        LibraryEBook book = new LibraryEBook("978-1234567890", "Java Programming", "Asher");
        // Display the initial book details
        book.displayDetails();
        // Update the private author field using the public setter
        book.setAuthor("Asher Mustafa");
        // Display the updated book details
        book.displayDetails();
        // Display the public and protected members inherited by LibraryEBook
        book.displayInheritedMembers();
    }
}

// Define LibraryEBook as a subclass of EBook
class LibraryEBook extends EBook {
    // Constructor passing parameters to the superclass EBook constructor
    public LibraryEBook(String ISBN, String title, String author) {
        // Call the parent constructor to initialize inherited fields
        super(ISBN, title, author);
    }

    // Method to access and display public and protected fields from EBook
    public void displayInheritedMembers() {
        // Print the inherited public ISBN field
        System.out.println("Public ISBN: " + ISBN);
        // Print the inherited protected title field
        System.out.println("Protected Title: " + title);
    }
}
