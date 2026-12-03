package JavaConstructor.level1;

/*
 * Question:
 * Write a Circle class with a radius attribute. Use constructor chaining to initialize radius with default and user-provided values.
 *
 * Hint:
 * Use this() in the default constructor to call the parameterized constructor. Calculate area and circumference.
 *
 * Author: Asher Mustafa
 * Date: 30 - 09 - 2026
 */

// Define the Circle class demonstrating constructor chaining
public class Circle {
    // Declare a private field to store the circle's radius
    private double radius;

    // Default constructor chaining to the parameterized constructor with default radius 1.0
    public Circle() {
        // Call the parameterized constructor with a default radius of 1.0
        this(1.0);
    }

    // Parameterized constructor to initialize the radius
    public Circle(double radius) {
        // Assign the provided radius to the instance variable
        this.radius = radius;
    }

    // Method to calculate the area of the circle
    public double calculateArea() {
        // Compute and return pi * radius^2
        return Math.PI * radius * radius;
    }

    // Method to calculate the circumference of the circle
    public double calculateCircumference() {
        // Compute and return 2 * pi * radius
        return 2 * Math.PI * radius;
    }

    // Method to display the radius, area, and circumference of the circle
    public void displayDetails() {
        // Print the circle's radius
        System.out.println("Radius: " + radius);
        // Calculate and print the circle's area
        System.out.println("Area: " + calculateArea());
        // Calculate and print the circle's circumference
        System.out.println("Circumference: " + calculateCircumference());
    }

    // Main method to test default and parameterized Circle constructors
    public static void main(String[] args) {
        // Create a Circle object using the default constructor
        Circle circle1 = new Circle();
        // Create a Circle object using the parameterized constructor
        Circle circle2 = new Circle(5.0);
        // Print label for default constructor output
        System.out.println("Default Constructor:");
        // Display details of the first circle
        circle1.displayDetails();
        // Print label for parameterized constructor output
        System.out.println("\nParameterized Constructor:");
        // Display details of the second circle
        circle2.displayDetails();
    }
}
