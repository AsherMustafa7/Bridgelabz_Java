package JavaConstructor.level1;

/*
 * Question:
 * Hotel Booking System: Create a HotelBooking class with attributes guestName, roomType, and nights. Use default, parameterized, and copy constructors to initialize bookings.
 *
 * Hint:
 * Create three constructors: default, parameterized, and copy. Display each booking.
 *
 * Author: Asher Mustafa
 * Date: 30 - 09 - 2026
 */

// Class representing a hotel booking with multiple constructors
public class HotelBooking {
    // Store the guest's name
    private String guestName;
    // Store the booked room type
    private String roomType;
    // Store the number of nights for the stay
    private int nights;
    // Default constructor delegating to the parameterized constructor with default values
    public HotelBooking()
    {
        // Initialize with default guest name, room type, and 1 night
        this("Unknown","Unknown",1);
    }
    // Parameterized constructor to initialize booking with provided values
    public HotelBooking(String guestName, String roomType, int nights)
    {
        // Assign the guest's name
        this.guestName=guestName;
        // Assign the room type
        this.roomType=roomType;
        // Assign the number of nights
        this.nights=nights;
    }
    // Copy constructor to duplicate an existing HotelBooking object
    public HotelBooking(HotelBooking obj)
    {
        // Copy the number of nights from the source booking
        this.nights= obj.nights;
        // Copy the room type from the source booking
        this.roomType= obj.roomType;;
        // Copy the guest's name from the source booking
        this.guestName= obj.guestName;
    }
    // Method to print all booking details to the console
    public void display()
    {
        // Print the number of nights
        System.out.println("Nights : "+ nights);
        // Print the room type
        System.out.println("Room type : "+ roomType);
        // Print the guest's name
        System.out.println("Guest name : "+guestName);
    }
    // Main method to test default, parameterized, and copy constructors
    public static void main(String[] args)
    {
        // Create a booking using the default constructor
        HotelBooking obj1= new HotelBooking();
        // Create a booking using the parameterized constructor
        HotelBooking obj2= new HotelBooking("Asher","luxury",10);
        // Create a booking by copying obj2 using the copy constructor
        HotelBooking obj3= new HotelBooking(obj2);
        // Display details of the default booking
        obj1.display();
        // Display details of the parameterized booking
        obj2.display();
        // Display details of the copied booking
        obj3.display();
    }
}
