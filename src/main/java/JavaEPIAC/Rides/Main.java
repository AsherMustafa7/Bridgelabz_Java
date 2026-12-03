package JavaEPIAC.Rides;

/*
Driver program to demonstrate booking a ride and processing payment in the ride-sharing OOP system.

Hint =>
1. Create Customer and Driver objects with their respective names.
2. Instantiate a concrete Vehical subclass (Car) and a Payment implementation (UPI) using polymorphism.
3. Create a Ride object combining customer, driver, vehicle, and payment method.
4. Invoke bookRide on the customer with a distance to compute fare and complete payment.

* Author: Asher Mustafa
* Date: 08-10-2026
*/

// Define the Main entry-point class for the ride-sharing demonstration
public class Main {
    // Main method to execute the ride booking workflow
    public static void main(String[] args) {
        // Create a Customer instance named Asher
        Customer customer = new Customer("Asher");
        // Create a Driver instance named Rahul
        Driver driver = new Driver("Rahul");
        // Create a Car instance referenced via the abstract Vehical type
        Vehical vehical = new Car();
        // Create a UPI payment instance referenced via the Payment interface
        Payment payment = new UPI();
        // Create a Ride associating the customer, driver, vehicle, and payment method
        Ride ride = new Ride(customer, driver, vehical, payment);
        // Book the ride for a distance of 10 units
        customer.bookRide(ride, 10);
    }
}
