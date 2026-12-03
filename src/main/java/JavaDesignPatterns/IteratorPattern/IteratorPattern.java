package JavaDesignPatterns.IteratorPattern;

/*
Iterator Design Pattern (Category: Behavioral)
Provides a way to access the elements of an aggregate collection sequentially
without exposing its underlying internal representation (such as an array or list).
This program demonstrates a custom BookCollection traversed using a custom Iterator.

Hint =>
1. Define a generic CustomIterator interface with hasNext() and next() methods.
2. Define a BookAggregate interface that declares a createIterator() factory method.
3. Implement BookCollection storing books internally in an array and returning a BookIterator.
4. Use the iterator in main() to traverse all books without accessing the internal array directly.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

// Generic Iterator interface defining sequential traversal operations
interface CustomIterator<T> {
    // Check whether more elements remain in the collection
    boolean hasNext();

    // Return the next element in the sequence
    T next();
}

// Aggregate interface declaring the factory method to obtain an iterator
interface BookAggregate {
    // Create and return an iterator for traversing the collection
    CustomIterator<String> createIterator();
}

// Concrete Aggregate holding books in an internal fixed-size array
class BookCollection implements BookAggregate {
    // Internal array storage hidden from client code
    private final String[] books;
    // Tracks the current number of stored books
    private int count = 0;

    // Initialize the collection with a specified maximum capacity
    public BookCollection(int capacity) {
        this.books = new String[capacity];
    }

    // Add a book title to the collection if space is available
    public void addBook(String title) {
        if (count < books.length) {
            books[count++] = title;
        }
    }

    // Return a new concrete iterator instance for this collection
    @Override
    public CustomIterator<String> createIterator() {
        return new BookIterator();
    }

    // Private inner Concrete Iterator that knows how to traverse the internal array
    private class BookIterator implements CustomIterator<String> {
        // Cursor tracking the current traversal position
        private int currentIndex = 0;

        // Return true if the cursor has not reached the end of stored books
        @Override
        public boolean hasNext() {
            return currentIndex < count;
        }

        // Return the current book and advance the cursor by one
        @Override
        public String next() {
            if (!hasNext()) {
                throw new IllegalStateException("No more elements in BookCollection.");
            }
            return books[currentIndex++];
        }
    }
}

// Client class demonstrating the Iterator Design Pattern
public class IteratorPattern {
    public static void main(String[] args) {
        // Create a concrete BookCollection with capacity for 4 books
        BookCollection library = new BookCollection(4);

        // Populate the collection with classic software engineering books
        library.addBook("Design Patterns: Elements of Reusable Object-Oriented Software");
        library.addBook("Clean Code");
        library.addBook("Effective Java");
        library.addBook("Refactoring");

        // Obtain an iterator without knowing how books are stored internally
        CustomIterator<String> iterator = library.createIterator();

        // Traverse and print each book sequentially using the iterator
        System.out.println("Traversing BookCollection via CustomIterator:");
        int index = 1;
        while (iterator.hasNext()) {
            // Retrieve the next book title and print it
            String book = iterator.next();
            System.out.println(index++ + ". " + book);
        }
    }
}
