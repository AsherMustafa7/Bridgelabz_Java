package JavaEPIAC.Rides;

/*
Program to implement credit card payment processing in the ride-sharing OOP system.

Hint =>
1. Implement the Payment interface in the Creditcard class.
2. Override the pay(double amount) method to process payment via credit card.
3. Display the paid amount and payment method to the console.

* Author: Asher Mustafa
* Date: 08-10-2026
*/

// Define the Creditcard class implementing the Payment interface
class Creditcard implements Payment {
    // Process the ride payment using a credit card
    public void pay(double amount) {
        // Print the payment confirmation message with the amount paid
        System.out.println("paid amount : " + amount + " using Credit card");
    }
}
