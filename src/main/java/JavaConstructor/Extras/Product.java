package JavaConstructor.Extras;
/*
 * Question:
 * Product Inventory: Create Product with instance variables productName and price, class variable totalProducts, instance method displayProductDetails(), and class method displayTotalProducts().
 *
 * Hint:
 * Use static for totalProducts and displayTotalProducts(). Increment totalProducts in the constructor.
 *
 * Author: Asher Mustafa
 * Date: 30 - 09 - 2026
 */

// Define the Product class to track product inventory
public class Product {
    // Declare an instance variable for the product name
    private String productName;
    // Declare an instance variable for the product price
    private double price;
    // Declare a static class variable to count total products created
    private static int totalProducts = 0;

    // Parameterized constructor to initialize a product and increment the total count
    public Product(String productName, double price) {
        // Assign the product name to the instance variable
        this.productName = productName;
        // Assign the price to the instance variable
        this.price = price;
        // Increment the shared product counter whenever a new Product is created
        totalProducts++;
    }

    // Instance method to display the details of a single product
    public void displayProductDetails() {
        // Print the product name
        System.out.println("Product Name: " + productName);
        // Print the product price
        System.out.println("Price: " + price);
    }

    // Static class method to display the total number of products created
    public static void displayTotalProducts() {
        // Print the shared totalProducts count
        System.out.println("Total Products: " + totalProducts);
    }

    // Main method to create Product objects and display inventory details
    public static void main(String[] args) {
        // Create the first Product object
        Product p1 = new Product("Laptop", 75000.0);
        // Create the second Product object
        Product p2 = new Product("Mouse", 1200.0);
        // Display details of the first product
        p1.displayProductDetails();
        // Display details of the second product
        p2.displayProductDetails();
        // Display the total count of created products using the static method
        Product.displayTotalProducts();
    }
}
