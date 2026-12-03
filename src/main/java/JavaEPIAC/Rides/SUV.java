
package JavaEPIAC.Rides;

/*
Program to implement the SUV vehicle type and its fare calculation in the ride-sharing OOP system.

Hint =>
1. Extend the abstract Vehical class in the SUV subclass.
2. Call the superclass constructor with the vehicle name "SUV".
3. Override calculateFare(double distance) to compute the fare at a rate of 300 per unit distance.

* Author: Asher Mustafa
* Date: 08-10-2026
*/

// Define the SUV subclass extending the abstract Vehical class
class SUV extends Vehical {
    // Constructor to set the vehicle name to "SUV"
    SUV() {
        // Invoke the parent Vehical constructor with "SUV"
        super("SUV");
    }

    // Calculate the ride fare for an SUV based on distance
    double calculateFare(double distance) {
        // Return the fare computed at 300 per unit distance
        return distance * 300;
    }
}
