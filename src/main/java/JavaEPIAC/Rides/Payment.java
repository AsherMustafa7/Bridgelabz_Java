package JavaEPIAC.Rides;

/*
Interface defining the payment contract for different payment methods in the ride-sharing OOP system.

Hint =>
1. Declare the Payment interface to abstract payment processing.
2. Define the pay(double amount) method to be implemented by concrete payment classes.

* Author: Asher Mustafa
* Date: 08-10-2026
*/

// Define the Payment interface for polymorphic payment methods
interface Payment {
    // Process a payment for the specified amount
    void pay(double amount);
}
