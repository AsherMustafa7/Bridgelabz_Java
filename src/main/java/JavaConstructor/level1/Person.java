package JavaConstructor.level1;

/*
 * Question:
 * Create a Person class with a copy constructor that clones another person's attributes.
 *
 * Hint:
 * Create a parameterized constructor and a copy constructor that receives another Person object.
 *
 * Author: Asher Mustafa
 * Date: 30 - 09 - 2026
 */

// Class representing a person with parameterized and copy constructors
public class Person {
    // Store the person's name
    private String name;
    // Store the person's age
    private int age;

    // Parameterized constructor to initialize name and age
    public Person(String name, int age) {
        // Assign the person's name
        this.name = name;
        // Assign the person's age
        this.age = age;
    }

    // Copy constructor to clone another Person object's attributes
    public Person(Person person) {
        // Copy the name from the existing Person object
        this.name = person.name;
        // Copy the age from the existing Person object
        this.age = person.age;
    }

    // Method to display the person's details
    public void displayDetails() {
        // Print the person's name
        System.out.println("Name: " + name);
        // Print the person's age
        System.out.println("Age: " + age);
    }

    // Main method to demonstrate cloning a Person object
    public static void main(String[] args) {
        // Create the original Person instance
        Person person1 = new Person("Asher", 21);
        // Create a cloned Person instance using the copy constructor
        Person person2 = new Person(person1);
        // Print label for the original person
        System.out.println("Original Person:");
        // Display original person's details
        person1.displayDetails();
        // Print label for the copied person
        System.out.println("\nCopied Person:");
        // Display copied person's details
        person2.displayDetails();
    }
}
