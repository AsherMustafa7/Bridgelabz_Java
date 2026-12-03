package JavaDesignPatterns.StrategyPattern;

/*
Strategy Design Pattern (Category: Behavioral)
Defines a family of interchangeable algorithms, encapsulates each one in its own class,
and allows them to be swapped dynamically at runtime independently of the client context.
This program demonstrates a ShoppingCart context switching between CreditCard, UPI,
and PayPal payment strategies at runtime.

Hint =>
1. Define a PaymentStrategy interface with a pay(double amount) method.
2. Implement concrete strategies: CreditCardPayment, UpiPayment, and PayPalPayment.
3. Implement a ShoppingCart context that holds a PaymentStrategy reference and allows changing it at runtime.
4. Demonstrate swapping payment strategies dynamically during checkout in main().

* Author: Asher Mustafa
* Date: 03-12-2026
*/

// Strategy interface defining the common payment operation
interface PaymentStrategy {
    // Process a payment for the specified amount
    void pay(double amount);
}

// Concrete Strategy 1: Pay using a Credit Card
class CreditCardPayment implements PaymentStrategy {
    // Masked card number and cardholder name
    private final String cardHolder;
    private final String maskedCardNumber;

    // Initialize credit card payment details
    public CreditCardPayment(String cardHolder, String maskedCardNumber) {
        this.cardHolder = cardHolder;
        this.maskedCardNumber = maskedCardNumber;
    }

    // Execute credit card payment logic
    @Override
    public void pay(double amount) {
        System.out.printf("Paid $%.2f using Credit Card (%s - %s)%n",
                amount, cardHolder, maskedCardNumber);
    }
}

// Concrete Strategy 2: Pay using UPI
class UpiPayment implements PaymentStrategy {
    // User's UPI identifier
    private final String upiId;

    // Initialize UPI payment details
    public UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    // Execute UPI payment logic
    @Override
    public void pay(double amount) {
        System.out.printf("Paid $%.2f using UPI (%s)%n", amount, upiId);
    }
}

// Concrete Strategy 3: Pay using PayPal
class PayPalPayment implements PaymentStrategy {
    // PayPal account email address
    private final String email;

    // Initialize PayPal payment details
    public PayPalPayment(String email) {
        this.email = email;
    }

    // Execute PayPal payment logic
    @Override
    public void pay(double amount) {
        System.out.printf("Paid $%.2f using PayPal (%s)%n", amount, email);
    }
}

// Context class that delegates payment execution to the configured PaymentStrategy
class ShoppingCart {
    // Currently selected payment strategy
    private PaymentStrategy paymentStrategy;

    // Dynamically assign or swap the payment strategy at runtime
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    // Delegate checkout to the active payment strategy
    public void checkout(double totalAmount) {
        if (paymentStrategy == null) {
            throw new IllegalStateException("Payment strategy must be set before checkout.");
        }
        paymentStrategy.pay(totalAmount);
    }
}

// Client class demonstrating the Strategy Design Pattern
public class StrategyPattern {
    public static void main(String[] args) {
        // Create the ShoppingCart context
        ShoppingCart cart = new ShoppingCart();

        // Use CreditCardPayment strategy for the first checkout
        cart.setPaymentStrategy(new CreditCardPayment("Asher Mustafa", "****-****-****-4242"));
        cart.checkout(149.99);

        // Swap strategy at runtime to UpiPayment for the second checkout
        cart.setPaymentStrategy(new UpiPayment("asher@upi"));
        cart.checkout(45.50);

        // Swap strategy at runtime to PayPalPayment for the third checkout
        cart.setPaymentStrategy(new PayPalPayment("asher.mustafa@example.com"));
        cart.checkout(89.00);
    }
}
