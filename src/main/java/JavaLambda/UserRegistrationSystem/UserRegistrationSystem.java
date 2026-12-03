package JavaLambda.UserRegistrationSystem;

/*
1. Write a Java program for a User Registration System that validates user inputs (First Name, Last Name,
Email, Mobile Number, and Password) using Java's Predicate<String> functional interface and regular expressions.

Hint =>
1. Import Scanner for reading user input and Predicate for defining validation lambdas.
2. Create Predicate<String> lambdas with regex patterns for first name, last name, email, mobile number, and password.
3. Prompt the user to enter each registration field via Scanner.
4. Evaluate each input using Predicate.test() and print the boolean validation results.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

// Import Scanner to read user input from the console
import java.util.Scanner;
// Import Predicate functional interface for validation lambdas
import java.util.function.Predicate;

// Define the main class for validating user registration fields
public class UserRegistrationSystem {

    // Main method serving as the program entry point
    public static void main(String[] args) {

        // Create a Scanner object to capture console input
        Scanner sc = new Scanner(System.in);

        // Functional interfaces using lambda expressions
        // Validate first name: starts with an uppercase letter followed by at least 2 lowercase letters
        Predicate<String> validateFirstName =
                name -> name.matches("[A-Z][a-z]{2,}");

        // Validate last name: starts with an uppercase letter followed by at least 2 lowercase letters
        Predicate<String> validateLastName =
                name -> name.matches("[A-Z][a-z]{2,}");

        // Validate email format with local part, @ symbol, domain name, and top-level domain(s)
        Predicate<String> validateEmail =
                email -> email.matches(
                    "^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)*@" +
                    "[a-zA-Z0-9]+(\\.[a-zA-Z]{2,})+$"
                );

        // Validate mobile number: 2-digit country code, a space, and a 10-digit number
        Predicate<String> validateMobile =
                mobile -> mobile.matches("^[0-9]{2} [0-9]{10}$");

        // Validate password: minimum 8 characters with at least one uppercase letter, digit, and special character
        Predicate<String> validatePassword =
                password -> password.matches(
                    "^(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*()_+\\-]).{8,}$"
                );

        // Prompt the user to enter their first name
        System.out.print("Enter First Name: ");
        // Read the first name input line
        String firstName = sc.nextLine();

        // Prompt the user to enter their last name
        System.out.print("Enter Last Name: ");
        // Read the last name input line
        String lastName = sc.nextLine();

        // Prompt the user to enter their email address
        System.out.print("Enter Email: ");
        // Read the email input line
        String email = sc.nextLine();

        // Prompt the user to enter their mobile number
        System.out.print("Enter Mobile (e.g., 91 9876543210): ");
        // Read the mobile number input line
        String mobile = sc.nextLine();

        // Prompt the user to enter their password
        System.out.print("Enter Password: ");
        // Read the password input line
        String password = sc.nextLine();

        // Print a header for the validation output section
        System.out.println("\n--- Validation Results ---");

        // Test and print whether the first name is valid
        System.out.println("First Name: " +
                validateFirstName.test(firstName));

        // Test and print whether the last name is valid
        System.out.println("Last Name: " +
                validateLastName.test(lastName));

        // Test and print whether the email is valid
        System.out.println("Email: " +
                validateEmail.test(email));

        // Test and print whether the mobile number is valid
        System.out.println("Mobile: " +
                validateMobile.test(mobile));

        // Test and print whether the password is valid
        System.out.println("Password: " +
                validatePassword.test(password));

        // Close the Scanner to release input resources
        sc.close();
    }
}
