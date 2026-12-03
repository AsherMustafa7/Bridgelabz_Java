package JavaEPIAC.Rides;

/*
Program to represent a customer who can book a ride in the ride-sharing OOP system.

Hint =>
1. Create a Customer class with a name field.
2. Initialize the customer's name using a constructor.
3. Define a bookRide method that delegates ride booking for a given distance to the Ride object.

* Author: Asher Mustafa
* Date: 08-10-2026
*/

// Define the Customer class representing a passenger
class Customer {
    // Store the customer's name
    String name;

    // Constructor to initialize the customer's name
    Customer(String name) {
        // Assign the provided name to the instance variable
        this.name = name;
    }

    // Book a ride for the specified distance
    void bookRide(Ride ride, double distance) {
        // Delegate booking and fare calculation to the Ride instance
        ride.bookride(distance);
    }
}
