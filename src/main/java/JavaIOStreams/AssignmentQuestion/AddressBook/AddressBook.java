package JavaIOStreams.AssignmentQuestion.AddressBook;
/*
Build a file-backed interactive Address Book console application that loads, adds, views, searches, deletes contacts, and generates a formatted text report using Java I/O streams.

Hint =>
1. Define a Contact inner class with id, name, phone, email, and city fields along with display and pipe-delimited file formatting methods.
2. On startup, ensure the output directory exists and load existing contacts from the saved output file (or initial input file).
3. Present a menu loop supporting Add, View All, Search (by ID or Name), Delete, Generate Report, and Exit operations.
4. Persist contact changes back to Outputfiles/contacts.txt using BufferedWriter and FileWriter.
5. Generate a formatted summary report in Outputfiles/address_book_report.txt with all contacts and the total count.

* Author: Asher Mustafa
* Date: 27-10-2026
*/


// Import file I/O streams and utility classes
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

// Main AddressBook application class
public class AddressBook {

    // Model class representing an individual contact entry
    static class Contact {
        // Contact fields
        int id;
        String name;
        String phone;
        String email;
        String city;

        // Constructor to initialize all contact fields
        Contact(int id, String name, String phone,
                String email, String city) {
            this.id = id;
            this.name = name;
            this.phone = phone;
            this.email = email;
            this.city = city;
        }

        // Format contact details for console display and reports
        public String toString() {
            return "ID: " + id
                    + " | Name: " + name
                    + " | Phone: " + phone
                    + " | Email: " + email
                    + " | City: " + city;
        }

        // Serialize contact fields into pipe-delimited storage format
        String toFileFormat() {
            return id + "|" + name + "|" + phone
                    + "|" + email + "|" + city;
        }
    }

    // Path to initial seed contacts file
    private static final String INPUT_FILE =
            "InputFiles/contacts.txt";

    // Path to persistent saved contacts file
    private static final String OUTPUT_FILE =
            "Outputfiles/contacts.txt";

    // Path to generated human-readable report file
    private static final String REPORT_FILE =
            "Outputfiles/address_book_report.txt";

    // In-memory list storing all loaded contacts
    private static final ArrayList<Contact> contacts =
            new ArrayList<>();

    // Shared scanner for reading console input
    private static final Scanner scanner =
            new Scanner(System.in);

    // Entry point driving the Address Book menu loop
    public static void main(String[] args) {

        // Ensure the output directory exists before saving files
        File outputDirectory = new File("Outputfiles");

        if (!outputDirectory.exists()) {
            outputDirectory.mkdirs();
        }

        // Load existing contacts into memory at startup
        loadContacts();

        // Variable to store the user's selected menu option
        int choice;

        // Repeat menu until the user selects 0 to exit
        do {
            System.out.println("\n===== ADDRESS BOOK =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Generate Report");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            // Read validated integer choice from the user
            choice = readInt();

            // Dispatch action based on user choice
            switch (choice) {
                case 1:
                    addContact();
                    break;

                case 2:
                    viewContacts();
                    break;

                case 3:
                    searchContact();
                    break;

                case 4:
                    deleteContact();
                    break;

                case 5:
                    generateReport();
                    break;

                case 0:
                    System.out.println(
                            "Exiting Address Book. Goodbye!"
                    );
                    break;

                default:
                    System.out.println(
                            "Invalid choice. Try again."
                    );
            }

        } while (choice != 0);

        // Close scanner resource before terminating
        scanner.close();
    }

    // Repeatedly prompt until the user enters a valid integer
    private static int readInt() {
        while (true) {
            try {
                // Parse trimmed line input as an integer
                return Integer.parseInt(
                        scanner.nextLine().trim()
                );
            } catch (NumberFormatException e) {
                // Prompt again if input is not a valid number
                System.out.print(
                        "Enter a valid number: "
                );
            }
        }
    }

    // Load contacts from saved output file or fallback input file
    private static void loadContacts() {

        // Prefer saved contacts from previous runs.
        // Use the input file if no saved file exists.
        File savedFile = new File(OUTPUT_FILE);

        String fileToRead = savedFile.exists()
                ? OUTPUT_FILE
                : INPUT_FILE;

        File inputFile = new File(fileToRead);

        // Exit early if neither contacts file exists
        if (!inputFile.exists()) {
            System.out.println(
                    "No existing contacts file found."
            );
            return;
        }

        // Open file with try-with-resources to auto-close reader
        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(inputFile))) {

            String line;

            // Read and parse each line from the contacts file
            while ((line = reader.readLine()) != null) {

                // Ignore blank lines
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Split line by pipe delimiter preserving empty fields
                String[] fields = line.split("\\|", -1);

                // Skip malformed lines that do not have exactly 5 fields
                if (fields.length != 5) {
                    System.out.println(
                            "Skipping invalid record: " + line
                    );
                    continue;
                }

                try {
                    // Parse contact ID from first column
                    int id = Integer.parseInt(
                            fields[0].trim()
                    );

                    // Create Contact object from trimmed field values
                    Contact contact = new Contact(
                            id,
                            fields[1].trim(),
                            fields[2].trim(),
                            fields[3].trim(),
                            fields[4].trim()
                    );

                    // Add parsed contact to the in-memory list
                    contacts.add(contact);

                } catch (NumberFormatException e) {
                    // Handle non-numeric contact IDs gracefully
                    System.out.println(
                            "Skipping invalid contact ID: " + line
                    );
                }
            }

            // Print summary of total contacts loaded
            System.out.println(
                    contacts.size() + " contact(s) loaded."
            );

        } catch (IOException e) {
            // Report any file read errors
            System.out.println(
                    "Error loading contacts: " + e.getMessage()
            );
        }
    }

    // Prompt user for contact details, validate, add, and save
    private static void addContact() {

        // Read and verify uniqueness of contact ID
        System.out.print("Enter contact ID: ");
        int id = readInt();

        if (findById(id) != null) {
            System.out.println(
                    "A contact with this ID already exists."
            );
            return;
        }

        // Read remaining contact fields from console
        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine().trim();

        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter city: ");
        String city = scanner.nextLine().trim();

        // Reject entry if any required field is blank
        if (name.isEmpty() || phone.isEmpty()
                || email.isEmpty() || city.isEmpty()) {
            System.out.println(
                    "All fields are required."
            );
            return;
        }

        // Construct new contact and add to list
        Contact contact = new Contact(
                id, name, phone, email, city
        );

        contacts.add(contact);

        // Save updated list to file and confirm addition
        if (saveContacts()) {
            System.out.println(
                    "Contact added successfully."
            );
        }
    }

    // Display all contacts currently stored in the address book
    private static void viewContacts() {

        // Notify user if no contacts exist
        if (contacts.isEmpty()) {
            System.out.println("Address book is empty.");
            return;
        }

        System.out.println("\n===== ALL CONTACTS =====");

        // Print each contact using its toString representation
        for (Contact contact : contacts) {
            System.out.println(contact);
        }
    }

    // Search for a contact by ID or case-insensitive name
    private static void searchContact() {

        // Present search criteria menu
        System.out.println("Search by:");
        System.out.println("1. ID");
        System.out.println("2. Name");
        System.out.print("Enter choice: ");

        int choice = readInt();
        Contact found = null;

        if (choice == 1) {
            // Search by numeric contact ID
            System.out.print("Enter contact ID: ");
            int id = readInt();
            found = findById(id);

        } else if (choice == 2) {
            // Search linearly by contact name (case-insensitive)
            System.out.print("Enter name: ");
            String name = scanner.nextLine().trim();

            for (Contact contact : contacts) {
                if (contact.name.equalsIgnoreCase(name)) {
                    found = contact;
                    break;
                }
            }

        } else {
            // Handle unsupported search option
            System.out.println("Invalid search choice.");
            return;
        }

        // Display search result
        if (found != null) {
            System.out.println("Contact found:");
            System.out.println(found);
        } else {
            System.out.println("Contact not found.");
        }
    }

    // Delete a contact by ID and persist changes to disk
    private static void deleteContact() {

        // Prompt for ID to remove
        System.out.print("Enter ID of contact to delete: ");
        int id = readInt();

        // Look up contact by ID
        Contact contact = findById(id);

        if (contact == null) {
            System.out.println("Contact not found.");
            return;
        }

        // Remove contact from memory and rewrite contacts file
        contacts.remove(contact);

        if (saveContacts()) {
            System.out.println(
                    "Contact deleted successfully."
            );
        }
    }

    // Find and return a contact matching the given ID, or null if absent
    private static Contact findById(int id) {

        for (Contact contact : contacts) {
            if (contact.id == id) {
                return contact;
            }
        }

        return null;
    }

    // Write all contacts in memory to OUTPUT_FILE in pipe-delimited format
    private static boolean saveContacts() {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(OUTPUT_FILE))) {

            // Serialize and write each contact on its own line
            for (Contact contact : contacts) {
                writer.write(contact.toFileFormat());
                writer.newLine();
            }

            return true;

        } catch (IOException e) {
            // Log error and signal failure if write fails
            System.out.println(
                    "Error saving contacts: " + e.getMessage()
            );
            return false;
        }
    }

    // Generate a formatted report file listing all contacts and total count
    private static void generateReport() {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(REPORT_FILE))) {

            // Write report title and divider
            writer.write("ADDRESS BOOK REPORT");
            writer.newLine();
            writer.write("==============================");
            writer.newLine();
            writer.newLine();

            // Write formatted string for every contact
            for (Contact contact : contacts) {
                writer.write(contact.toString());
                writer.newLine();
            }

            // Write footer summary with total contact count
            writer.newLine();
            writer.write(
                    "Total contacts: " + contacts.size()
            );
            writer.newLine();

            System.out.println(
                    "Report saved to " + REPORT_FILE
            );

        } catch (IOException e) {
            // Report any file writing errors during report generation
            System.out.println(
                    "Error generating report: " + e.getMessage()
            );
        }
    }
}
