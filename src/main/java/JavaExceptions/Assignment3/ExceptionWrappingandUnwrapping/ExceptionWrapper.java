package JavaExceptions.Assignment3.ExceptionWrappingandUnwrapping;

/*
 * Problem Statement: Demonstrate wrapping a checked IOException inside a custom unchecked RuntimeException and unwrapping its original cause.
 * Hint => Pass the original exception as the Throwable cause to the custom runtime exception and retrieve it using getCause().
 * Author: Asher Mustafa
 * Date: 21-10-2026
 */

// Import IOException to simulate a checked I/O error
import java.io.IOException;
// Define a custom unchecked exception that wraps another Throwable cause
class CustomRuntimeException extends RuntimeException {
// Constructor accepting a message and the underlying cause
public CustomRuntimeException(String message, Throwable cause) {
// Pass message and cause to RuntimeException constructor
super(message, cause);
}
}
// Class demonstrating exception wrapping and unwrapping
public class ExceptionWrapper {
// Method that catches a checked IOException and wraps it in a CustomRuntimeException
public void throwWrappedException() {
// Start try block for an operation that may throw IOException
try {
// Simulate an operation that throws an IOException
throw new IOException("Original IOException");
// Catch the checked IOException
} catch (IOException e) {

// Wrap and rethrow the IOException inside CustomRuntimeException
throw new CustomRuntimeException("Wrapped exception", e);
}
}
// Method that catches the wrapped exception and inspects both its message and original cause
public void handleException() {
// Try invoking the method that throws a wrapped exception
try {
// Call method that wraps and throws CustomRuntimeException
throwWrappedException();
// Catch the CustomRuntimeException
} catch (CustomRuntimeException e) {
// Print the message of the wrapper exception
System.err.println("Caught CustomRuntimeException: " +

e.getMessage());

// Unwrap and print the message of the original underlying cause
System.err.println("Original cause: " +

e.getCause().getMessage());

}
}
// Main entry point of the program
public static void main(String[] args) {
// Create an instance of ExceptionWrapper
ExceptionWrapper wrapper = new ExceptionWrapper();
// Trigger the exception wrapping and unwrapping demonstration
wrapper.handleException();
}
}