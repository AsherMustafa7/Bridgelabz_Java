package JavaDesignPatterns.VisitorPattern;

/*
Visitor Design Pattern (Category: Behavioral)
Separates algorithms/operations from the object structure on which they operate using
double dispatch, allowing new operations to be added without modifying the element classes.
This program demonstrates a ShoppingItem hierarchy (BookItem, ElectronicsItem) visited by
PriceCalculatorVisitor and TaxCalculatorVisitor.

Hint =>
1. Define a ShoppingItem (Element) interface declaring an accept(CartVisitor visitor) method.
2. Define a CartVisitor (Visitor) interface with overloaded visit() methods for each concrete item type.
3. Implement BookItem and ElectronicsItem that invoke visitor.visit(this) for double dispatch.
4. Implement PriceCalculatorVisitor and TaxCalculatorVisitor and apply both to a cart of items in main().

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.Arrays;
import java.util.List;

// Visitor interface declaring overloaded visit operations for each concrete element
interface CartVisitor {
    // Visit operation specialized for a BookItem
    void visit(BookItem book);

    // Visit operation specialized for an ElectronicsItem
    void visit(ElectronicsItem electronics);
}

// Element interface declaring the accept method for double dispatch
interface ShoppingItem {
    // Accept a visitor and route execution to the matching overloaded visit() method
    void accept(CartVisitor visitor);
}

// Concrete Element 1: Represents a book item in the cart
class BookItem implements ShoppingItem {
    // Book title and base price
    private final String title;
    private final double price;

    // Initialize book item properties
    public BookItem(String title, double price) {
        this.title = title;
        this.price = price;
    }

    // Getter for title
    public String getTitle() {
        return title;
    }

    // Getter for price
    public double getPrice() {
        return price;
    }

    // Double dispatch: invoke the visitor's BookItem-specific visit method
    @Override
    public void accept(CartVisitor visitor) {
        visitor.visit(this);
    }
}

// Concrete Element 2: Represents an electronics item in the cart
class ElectronicsItem implements ShoppingItem {
    // Product name and base price
    private final String model;
    private final double price;

    // Initialize electronics item properties
    public ElectronicsItem(String model, double price) {
        this.model = model;
        this.price = price;
    }

    // Getter for model name
    public String getModel() {
        return model;
    }

    // Getter for price
    public double getPrice() {
        return price;
    }

    // Double dispatch: invoke the visitor's ElectronicsItem-specific visit method
    @Override
    public void accept(CartVisitor visitor) {
        visitor.visit(this);
    }
}

// Concrete Visitor 1: Computes discounted item prices and running subtotal
class PriceCalculatorVisitor implements CartVisitor {
    // Accumulated subtotal across visited items
    private double totalPrice = 0.0;

    // Apply a 10% reader discount to books
    @Override
    public void visit(BookItem book) {
        double discounted = book.getPrice() * 0.90;
        totalPrice += discounted;
        System.out.printf("Book '%s': base $%.2f -> discounted $%.2f%n",
                book.getTitle(), book.getPrice(), discounted);
    }

    // Electronics are billed at full base price
    @Override
    public void visit(ElectronicsItem electronics) {
        totalPrice += electronics.getPrice();
        System.out.printf("Electronics '%s': price $%.2f%n",
                electronics.getModel(), electronics.getPrice());
    }

    // Return the accumulated subtotal
    public double getTotalPrice() {
        return totalPrice;
    }
}

// Concrete Visitor 2: Computes category-specific sales tax without altering element classes
class TaxCalculatorVisitor implements CartVisitor {
    // Accumulated tax across visited items
    private double totalTax = 0.0;

    // Books carry a reduced 5% tax rate
    @Override
    public void visit(BookItem book) {
        double tax = book.getPrice() * 0.05;
        totalTax += tax;
        System.out.printf("Tax on Book '%s' (5%%): $%.2f%n", book.getTitle(), tax);
    }

    // Electronics carry a standard 18% tax rate
    @Override
    public void visit(ElectronicsItem electronics) {
        double tax = electronics.getPrice() * 0.18;
        totalTax += tax;
        System.out.printf("Tax on Electronics '%s' (18%%): $%.2f%n", electronics.getModel(), tax);
    }

    // Return the accumulated tax total
    public double getTotalTax() {
        return totalTax;
    }
}

// Client class demonstrating the Visitor Design Pattern
public class VisitorPattern {
    public static void main(String[] args) {
        // Create a heterogeneous list of shopping cart items
        List<ShoppingItem> cart = Arrays.asList(
                new BookItem("Design Patterns", 50.00),
                new BookItem("Clean Architecture", 40.00),
                new ElectronicsItem("Noise-Cancelling Headphones", 200.00)
        );

        // Apply PriceCalculatorVisitor across all items via double dispatch
        System.out.println("--- Price Calculation ---");
        PriceCalculatorVisitor priceVisitor = new PriceCalculatorVisitor();
        for (ShoppingItem item : cart) {
            item.accept(priceVisitor);
        }
        System.out.printf("Total Discounted Price: $%.2f%n%n", priceVisitor.getTotalPrice());

        // Apply TaxCalculatorVisitor as a second independent operation without touching item classes
        System.out.println("--- Tax Calculation ---");
        TaxCalculatorVisitor taxVisitor = new TaxCalculatorVisitor();
        for (ShoppingItem item : cart) {
            item.accept(taxVisitor);
        }
        System.out.printf("Total Tax: $%.2f%n", taxVisitor.getTotalTax());
    }
}
