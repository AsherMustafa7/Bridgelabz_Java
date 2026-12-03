package JavaConstructor.Extras;
/*
 * Question:
 * University Management System: Create Student with rollNumber public, name protected, and CGPA private. Access and modify CGPA using public methods. Create subclass PostgraduateStudent to demonstrate protected members.
 *
 * Hint:
 * Use public, protected, and private as specified. Use getter/setter for CGPA. Let the subclass access name and rollNumber.
 *
 * Author: Asher Mustafa
 * Date: 30 - 09 - 2026
 */

// Define the Student class demonstrating public, protected, and private access modifiers
public class Student {
    // Declare a public field for the student roll number
    public int rollNumber;
    // Declare a protected field for the student name
    protected String name;
    // Declare a private field for the student CGPA
    private double CGPA;

    // Parameterized constructor to initialize student details
    public Student(int rollNumber, String name, double CGPA) {
        // Assign the roll number to the instance variable
        this.rollNumber = rollNumber;
        // Assign the name to the instance variable
        this.name = name;
        // Assign the CGPA to the instance variable
        this.CGPA = CGPA;
    }

    // Getter method to retrieve the private CGPA
    public double getCGPA() { return CGPA; }
    // Setter method to modify the private CGPA
    public void setCGPA(double CGPA) { this.CGPA = CGPA; }

    // Method to display all student details
    public void displayDetails() {
        // Print the student roll number
        System.out.println("Roll Number: " + rollNumber);
        // Print the student name
        System.out.println("Name: " + name);
        // Print the student CGPA
        System.out.println("CGPA: " + CGPA);
    }

    // Main method to test Student and PostgraduateStudent member access
    public static void main(String[] args) {
        // Create a PostgraduateStudent object with initial details
        PostgraduateStudent student = new PostgraduateStudent(101, "Asher", 8.5);
        // Display the initial student details
        student.displayDetails();
        // Directly modify the public rollNumber field
        student.rollNumber = 102;
        // Modify the private CGPA field using the public setter method
        student.setCGPA(9.0);
        // Display the updated student details
        student.displayDetails();
        // Display the protected and public members accessed by the subclass
        student.displayProtectedMember();
    }
}

// Define PostgraduateStudent as a subclass of Student
class PostgraduateStudent extends Student {
    // Constructor passing parameters to the parent Student constructor
    public PostgraduateStudent(int rollNumber, String name, double CGPA) {
        // Call the superclass constructor to initialize inherited fields
        super(rollNumber, name, CGPA);
    }

    // Method to demonstrate access to protected and public superclass members
    public void displayProtectedMember() {
        // Access and print the inherited protected name field
        System.out.println("Protected Name: " + name);
        // Access and print the inherited public rollNumber field
        System.out.println("Public Roll Number: " + rollNumber);
    }
}
