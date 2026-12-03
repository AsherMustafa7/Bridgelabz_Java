package JavaEPIAC.Rides;

/*
Program to coordinate a ride booking by connecting customer, driver, vehicle, and payment in the ride-sharing OOP system.

Hint =>
1. Store references to Customer, Driver, Vehical, and Payment objects in the Ride class.
2. Initialize all four components through the Ride constructor.
3. Implement bookride(double distance) to calculate fare using the vehicle, print ride details, and execute payment.

* Author: Asher Mustafa
* Date: 08-10-2026
*/

// Define the Ride class that composes customer, driver, vehicle, and payment
class Ride {
    // Reference to the customer taking the ride
    Customer customer;
    // Reference to the driver assigned to the ride
    Driver driver;
    // Reference to the vehicle used for the ride
    Vehical vehical;
    // Reference to the selected payment method
    Payment payment;

    // Constructor to initialize the ride with customer, driver, vehicle, and payment
    Ride(Customer customer, Driver driver, Vehical vehical, Payment payment) {
        // Assign the customer instance
        this.customer = customer;
        // Assign the driver instance
        this.driver = driver;
        // Assign the vehicle instance
        this.vehical = vehical;
        // Assign the payment instance
        this.payment = payment;
    }

    // Book the ride, display trip details, and process payment for the given distance
    void bookride(double distance) {
        // Calculate the total fare based on vehicle type and distance
        double price = vehical.calculateFare(distance);
        // Print the customer's name
        System.out.println("Customer: " + customer.name);
        // Print the driver's name
        System.out.println("Driver: " + driver.name);
        // Print the vehicle's name
        System.out.println("Vehical: " + vehical.name);
        // Print the travel distance
        System.out.println("Distance: " + distance);
        // Print the calculated fare price
        System.out.println("price: " + price);
        // Process the payment for the calculated price
        payment.pay(price);
    }
}
