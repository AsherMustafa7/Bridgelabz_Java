package JavaEPIAC.Rides;

/*
Abstract base class defining common properties and fare calculation contract for vehicles in the ride-sharing OOP system.

Hint =>
1. Declare an abstract Vehical class with a name field.
2. Initialize the vehicle name via a constructor.
3. Declare an abstract calculateFare(double distance) method for subclasses to implement.

* Author: Asher Mustafa
* Date: 08-10-2026
*/

// Define the abstract Vehical base class for different ride vehicle types
abstract class Vehical {
    // Store the name of the vehicle type
    String name;

    // Constructor to initialize the vehicle name
    Vehical(String name) {
        // Assign the provided vehicle name to the instance variable
        this.name = name;
    }

    // Abstract method to calculate ride fare based on travel distance
    abstract double calculateFare(double distance);
}
