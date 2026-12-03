package JavaEPIAC.Rides;

/*
Program to implement UPI payment processing in the ride-sharing OOP system.

Hint =>
1. Implement the Payment interface in the UPI class.
2. Override the pay(double amount) method to process payment via UPI.
3. Display the paid amount and payment method to the console.

* Author: Asher Mustafa
* Date: 08-10-2026
*/

// Define the UPI class implementing the Payment interface
class UPI implements Payment {
    // Process the ride payment using UPI
    public void pay(double amount) {
        // Print the payment confirmation message with the amount paid
        System.out.println("paid amount : " + amount + " using UPI");
    }
}
