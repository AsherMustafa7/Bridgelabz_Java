package JavaIOStreams.UnicodeExample;

/*
Program to demonstrate UTF-8 encoding and decoding of ASCII, BMP, and supplementary Unicode characters (including emojis) using raw bytes, UTF-16 code units, and full Unicode code points.

Hint =>
1. Write a Unicode string ("A₹😊") to a file using OutputStreamWriter with UTF-8 encoding.
2. Read the file with FileInputStream to display the raw UTF-8 bytes in hexadecimal.
3. Read the file with InputStreamReader (UTF-8) to inspect individual UTF-16 char code units.
4. Collect all characters into a String and iterate over text.codePoints() to accurately print full Unicode code points and characters.

* Author: Asher Mustafa
* Date: 24-10-2026
*/


// Import Java I/O stream classes
import java.io.*;
// Import StandardCharsets for UTF-8 encoding
import java.nio.charset.StandardCharsets;

// Define class demonstrating Unicode byte, code unit, and code point handling
public class UnicodeExample {
    // Main entry point declaring IOException for stream operations
    public static void main(String[] args) throws IOException {
        // Variable to hold the reconstructed Unicode string
        String text;
        // Write text using UTF-8
        // Open an OutputStreamWriter with UTF-8 encoding to write Unicode characters
        try (Writer writer = new OutputStreamWriter(new FileOutputStream("Outputfiles/UnicodeExample.txt"),StandardCharsets.UTF_8)) {

            // Write an ASCII letter, Rupee symbol (3-byte UTF-8), and emoji (4-byte UTF-8 / surrogate pair)
            writer.write("A₹😊");
        }

        // Read raw bytes
        // Open FileInputStream to inspect the raw UTF-8 bytes stored on disk
        try (FileInputStream input =
                new FileInputStream("Outputfiles/UnicodeExample.txt")) {

            // Variable to store each raw byte read
            int data;
            // Read bytes sequentially until end of stream (-1)
            while ((data = input.read()) != -1) {
                // Print each byte formatted as a two-digit uppercase hexadecimal value
                System.out.printf("%02X ", data);
            }
        }

        // Print a newline after the raw hexadecimal byte output
        System.out.println();

        // Decode UTF-8 bytes into characters
        // Open InputStreamReader with UTF-8 to read decoded UTF-16 code units
        try (Reader reader = new InputStreamReader(
                new FileInputStream("Outputfiles/UnicodeExample.txt"),
                StandardCharsets.UTF_8)) {

            // Variable to store each UTF-16 code unit returned by read()
            int data;
            // Read each code unit until end of stream (-1)
            while ((data = reader.read()) != -1) {
                // Convert the code unit into a String and display it
                System.out.println(
                    "Character: " + new String(Character.toChars(data))
                );
            }
        }
        // Reopen InputStreamReader to inspect numeric UTF-16 code unit values
        try (Reader reader = new InputStreamReader(
        new FileInputStream("Outputfiles/UnicodeExample.txt"),
        StandardCharsets.UTF_8)) 
        {

            // Variable to hold each UTF-16 code unit
            int data;

            // Iterate through all code units in the file
            while ((data = reader.read()) != -1) {
                // Print the UTF-16 code unit in U+XXXX hexadecimal notation
                System.out.printf("Code unit: U+%04X%n", data);
                // Print the raw decimal integer value of the code unit
                System.out.println("Just data: " + data);
            }
        }
        // Reopen InputStreamReader to build the complete Java String
        try (Reader reader = new InputStreamReader(
                new FileInputStream("Outputfiles/UnicodeExample.txt"),
                StandardCharsets.UTF_8)) {

            // Create a StringBuilder to accumulate all read characters
            StringBuilder sb = new StringBuilder();
            // Variable to store each char code unit read
            int data;

            // Read all code units and append them to the StringBuilder
            while ((data = reader.read()) != -1) {
                // Append the current UTF-16 code unit as a char
                sb.append((char) data);
            }

             // Convert the accumulated characters into the final String
             text = sb.toString();
        }

        // Stream full Unicode code points so surrogate pairs (like emojis) stay intact
        text.codePoints().forEach(codePoint -> {
            // Print the full Unicode code point in hexadecimal notation
            System.out.printf("Code point: U+%04X%n", codePoint);
            // Convert the code point to its proper String representation and display it
            System.out.println(
                "Character: " + new String(Character.toChars(codePoint))
            );
        });
    }
}