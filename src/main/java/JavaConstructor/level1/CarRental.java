package JavaConstructor.level1;

/*
 * Question:
 * Car Rental System: Create a CarRental class with attributes customerName, carModel, and rentalDays. Add constructors to initialize rental details and calculate total cost.
 *
 * Hint:
 * Use default and parameterized constructors. Add a method to calculate total cost using rental days and a fixed daily rate.
 *
 * Author: Asher Mustafa
 * Date: 30 - 09 - 2026
 */

// Define the CarRental class to manage rental details and cost calculation
public class CarRental {
    // Declare a private field for the customer name
    private String customerName;
    // Declare a private field for the car model
    private String carModel;
    // Declare a private field for the number of rental days
    private int rentalDays;
    // Declare a private field for the fixed daily rental rate
    private double dailyRate;

    // Default constructor initializing default rental details via constructor chaining
    public CarRental() {
        // Call the parameterized constructor with default values
        this("Unknown", "Standard", 1);
    }

    // Parameterized constructor to initialize customer name, car model, and rental days
    public CarRental(String customerName, String carModel, int rentalDays) {
        // Assign the customer name to the instance variable
        this.customerName = customerName;
        // Assign the car model to the instance variable
        this.carModel = carModel;
        // Assign the rental duration in days to the instance variable
        this.rentalDays = rentalDays;
        // Set the fixed daily rental rate
        this.dailyRate = 2000.0;
    }

    // Method to calculate the total rental cost
    public double calculateTotalCost() {
        // Multiply rental days by the daily rate and return the total cost
        return rentalDays * dailyRate;
    }

    // Method to display all car rental details and total cost
    public void displayDetails() {
        // Print the customer name
        System.out.println("Customer Name: " + customerName);
        // Print the car model
        System.out.println("Car Model: " + carModel);
        // Print the number of rental days
        System.out.println("Rental Days: " + rentalDays);
        // Calculate and print the total rental cost
        System.out.println("Total Cost: " + calculateTotalCost());
    }

    // Main method to test default and parameterized CarRental objects
    public static void main(String[] args) {
        // Create a CarRental object using the default constructor
        CarRental r1 = new CarRental();
        // Create a CarRental object using the parameterized constructor
        CarRental r2 = new CarRental("Asher", "Toyota Camry", 4);
        // Display details for the default rental
        r1.displayDetails();
        // Print a blank line to separate outputs
        System.out.println();
        // Display details for the parameterized rental
        r2.displayDetails();
    }
}
