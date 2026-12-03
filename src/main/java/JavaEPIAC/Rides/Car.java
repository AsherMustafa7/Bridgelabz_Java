package JavaEPIAC.Rides;

/*
Create a Car subclass extending Vehical to represent a car ride and calculate its fare based on distance.

Hint =>
1. Extend the Vehical class with a Car subclass.
2. Call the superclass constructor with "Car" as the vehicle type.
3. Override calculateFare(double distance) to compute the fare at rate 20 per unit distance.

* Author: Asher Mustafa
* Date: 08-10-2026
*/

// Subclass representing a car ride extending Vehical
class Car extends Vehical {
    // Constructor passing the vehicle type "Car" to the superclass
    Car() {
        // Invoke the parent Vehical constructor with vehicle type "Car"
        super("Car");
    }

    // Calculate the ride fare for a car based on travel distance
    double calculateFare(double distance) {
        // Return fare computed at 20 per unit distance
        return distance * 20;
    }
}
