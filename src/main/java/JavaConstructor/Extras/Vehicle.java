package JavaConstructor.Extras;
/*
 * Question:
 * Vehicle Registration: Create Vehicle with instance variables ownerName and vehicleType, class variable registrationFee, instance method displayVehicleDetails(), and class method updateRegistrationFee().
 *
 * Hint:
 * Use static for registrationFee because it is shared by all vehicles. Use a static method to update it.
 *
 * Author: Asher Mustafa
 * Date: 30 - 09 - 2026
 */

// Define the Vehicle class to manage vehicle registrations
public class Vehicle {
    // Declare an instance variable for the vehicle owner's name
    private String ownerName;
    // Declare an instance variable for the type of vehicle
    private String vehicleType;
    // Declare a static class variable for the shared registration fee
    private static double registrationFee = 5000.0;

    // Parameterized constructor to initialize vehicle details
    public Vehicle(String ownerName, String vehicleType) {
        // Assign the owner name to the instance variable
        this.ownerName = ownerName;
        // Assign the vehicle type to the instance variable
        this.vehicleType = vehicleType;
    }

    // Instance method to display vehicle and registration fee details
    public void displayVehicleDetails() {
        // Print the owner's name
        System.out.println("Owner Name: " + ownerName);
        // Print the vehicle type
        System.out.println("Vehicle Type: " + vehicleType);
        // Print the shared registration fee
        System.out.println("Registration Fee: " + registrationFee);
    }

    // Static class method to update the shared registration fee for all vehicles
    public static void updateRegistrationFee(double fee) {
        // Update the static registrationFee variable
        registrationFee = fee;
    }

    // Main method to test Vehicle instances and static registration fee updates
    public static void main(String[] args) {
        // Create the first Vehicle object
        Vehicle v1 = new Vehicle("Asher", "Car");
        // Create the second Vehicle object
        Vehicle v2 = new Vehicle("Rahul", "Bike");
        // Display details of the first vehicle before updating the registration fee
        v1.displayVehicleDetails();
        // Update the shared registration fee using the static class method
        Vehicle.updateRegistrationFee(7500.0);
        // Display details of the second vehicle with the updated fee
        v2.displayVehicleDetails();
        // Display details of the first vehicle to confirm the shared fee update
        v1.displayVehicleDetails();
    }
}
