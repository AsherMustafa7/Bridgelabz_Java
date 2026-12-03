package JavaMultiThreadingFolder.StudentAndPerson;

/*
Write a Java program to demonstrate why implementing the Runnable interface is useful when a class already extends another base class (single inheritance in Java).

Hint =>
1. Create a base class Person with an introduce() method.
2. Create a Student class that extends Person and implements Runnable with a run() method.
3. In main(), instantiate Student, call introduce(), wrap it in a Thread, and start the thread.

* Author: Asher Mustafa
* Date: 25-10-2026
*/

// Define a base class representing a Person
class Person {
    // Print an introduction message for a person
    void introduce() {
        // Output the introduction statement
        System.out.println("I am a person.");
    }
}

// Define Student extending Person and implementing Runnable since Java does not support multiple class inheritance
class Student extends Person implements Runnable {
    // Override run() to define the task executed by a thread
    @Override
    public void run() {
        // Print what the student is doing in the thread
        System.out.println("Student is studying.");
    }
}

// Define the main class to run the Student instance as a thread
public class UsingRunnableInterfaceCauseWEcantuseExtendThread6 {
    // Entry point of the program
    public static void main(String[] args) {
        // Create a Student object that is both a Person and a Runnable
        Student student = new Student();

        // Call the inherited introduce() method from Person
        student.introduce();

        // Wrap the Student Runnable inside a Thread object
        Thread t = new Thread(student);
        // Start the thread to execute Student's run() method
        t.start();
    }

}
// I am a person.
// Student is studying.