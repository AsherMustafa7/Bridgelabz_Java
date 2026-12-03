package JavaConstructor.Extras;
/*
 * Question:
 * Online Course Management: Create Course with instance variables courseName, duration, fee, class variable instituteName, instance method displayCourseDetails(), and class method updateInstituteName().
 *
 * Hint:
 * Use static for instituteName because it is shared. Use a static method to update it for all Course objects.
 *
 * Author: Asher Mustafa
 * Date: 30 - 09 - 2026
 */

// Define the Course class to manage online course details
public class Course {
    // Declare an instance variable for the course name
    private String courseName;
    // Declare an instance variable for the course duration in months
    private int duration;
    // Declare an instance variable for the course fee
    private double fee;
    // Declare a shared static class variable for the institute name
    private static String instituteName = "Java Institute";

    // Parameterized constructor to initialize a Course object
    public Course(String courseName, int duration, double fee) {
        // Assign the course name to the instance variable
        this.courseName = courseName;
        // Assign the duration to the instance variable
        this.duration = duration;
        // Assign the fee to the instance variable
        this.fee = fee;
    }

    // Instance method to display course and institute details
    public void displayCourseDetails() {
        // Print the course name
        System.out.println("Course Name: " + courseName);
        // Print the course duration in months
        System.out.println("Duration: " + duration + " months");
        // Print the course fee
        System.out.println("Fee: " + fee);
        // Print the shared institute name
        System.out.println("Institute Name: " + instituteName);
    }

    // Static class method to update the shared institute name for all courses
    public static void updateInstituteName(String name) {
        // Assign the new name to the static instituteName variable
        instituteName = name;
    }

    // Main method to test Course objects and shared static updates
    public static void main(String[] args) {
        // Create the first Course object
        Course c1 = new Course("Java", 6, 25000.0);
        // Create the second Course object
        Course c2 = new Course("Python", 4, 20000.0);
        // Display details of the first course before updating the institute name
        c1.displayCourseDetails();
        // Update the shared institute name using the static class method
        Course.updateInstituteName("Tech Academy");
        // Display details of the second course with the updated institute name
        c2.displayCourseDetails();
        // Display details of the first course to confirm the shared update
        c1.displayCourseDetails();
    }
}
