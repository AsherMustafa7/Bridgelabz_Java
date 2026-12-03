package JavaEPIAC.Rides;

/*
Create a Bike subclass extending Vehical to represent a bike ride and calculate its fare based on distance.

Hint =>
1. Extend the Vehical class with a Bike subclass.
2. Call the superclass constructor with "Bike" as the vehicle type.
3. Override calculateFare(double distance) to compute the fare at rate 10 per unit distance.

* Author: Asher Mustafa
* Date: 08-10-2026
*/

// Subclass representing a bike ride extending Vehical
class Bike extends Vehical {
    // Constructor passing the vehicle type "Bike" to the superclass
    Bike() {
        // Invoke the parent Vehical constructor with vehicle type "Bike"
        super("Bike");
    }

    // Calculate the ride fare for a bike based on travel distance
    double calculateFare(double distance) {
        // Return fare computed at 10 per unit distance
        return distance * 10;
    }
}
