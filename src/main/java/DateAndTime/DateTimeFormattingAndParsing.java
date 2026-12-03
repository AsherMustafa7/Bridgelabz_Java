package DateAndTime;

/*
4. Write a Java program to demonstrate DateTimeFormatter using both predefined ISO formatters and custom patterns
   ("dd-MM-yyyy", "yyyy-MM-dd HH:mm:ss", and "EEE, MMM dd yyyy") to format date-time objects into strings and parse
   formatted strings back into LocalDate and LocalDateTime objects.

Hint =>
1. Import LocalDate, LocalDateTime, DateTimeFormatter, and Locale.
2. Format LocalDate and LocalDateTime using predefined constants such as ISO_LOCAL_DATE and ISO_LOCAL_DATE_TIME.
3. Build custom formatters with DateTimeFormatter.ofPattern() for "dd-MM-yyyy", "yyyy-MM-dd HH:mm:ss", and "EEE, MMM dd yyyy".
4. Format sample dates and timestamps with each custom formatter and print the output.
5. Parse formatted strings back into LocalDate and LocalDateTime instances using the matching formatters.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateTimeFormattingAndParsing {
    public static void main(String[] args) {
        // Create sample LocalDate and LocalDateTime objects for formatting
        LocalDate sampleDate = LocalDate.of(2026, 12, 3);
        LocalDateTime sampleDateTime = LocalDateTime.of(2026, 12, 3, 14, 35, 20);

        // Format using predefined standard DateTimeFormatter constants
        String isoDate = sampleDate.format(DateTimeFormatter.ISO_LOCAL_DATE);
        String basicIsoDate = sampleDate.format(DateTimeFormatter.BASIC_ISO_DATE);
        String isoDateTime = sampleDateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);

        // Display predefined formatting results
        System.out.println("=== Predefined Formatters ===");
        System.out.println("ISO_LOCAL_DATE:      " + isoDate);
        System.out.println("BASIC_ISO_DATE:      " + basicIsoDate);
        System.out.println("ISO_LOCAL_DATE_TIME: " + isoDateTime);

        // Define custom DateTimeFormatter patterns using Locale.ENGLISH for consistent day/month names
        DateTimeFormatter dmyFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        DateTimeFormatter timestampFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        DateTimeFormatter readableDateFormatter = DateTimeFormatter.ofPattern("EEE, MMM dd yyyy", Locale.ENGLISH);

        // Format sampleDate and sampleDateTime using the custom patterns
        String formattedDmy = sampleDate.format(dmyFormatter);
        String formattedTimestamp = sampleDateTime.format(timestampFormatter);
        String formattedReadable = sampleDate.format(readableDateFormatter);

        // Display custom formatting results
        System.out.println("\n=== Custom Formatting ===");
        System.out.println("Pattern (dd-MM-yyyy):          " + formattedDmy);
        System.out.println("Pattern (yyyy-MM-dd HH:mm:ss): " + formattedTimestamp);
        System.out.println("Pattern (EEE, MMM dd yyyy):    " + formattedReadable);

        // Define formatted date and timestamp strings to parse back into java.time objects
        String dmyInput = "25-08-2025";
        String timestampInput = "2026-07-04 09:15:45";
        String readableInput = "Thu, Dec 03 2026";

        // Parse each string back into its corresponding LocalDate or LocalDateTime
        LocalDate parsedDmyDate = LocalDate.parse(dmyInput, dmyFormatter);
        LocalDateTime parsedTimestamp = LocalDateTime.parse(timestampInput, timestampFormatter);
        LocalDate parsedReadableDate = LocalDate.parse(readableInput, readableDateFormatter);

        // Display the parsed objects to verify round-trip conversion
        System.out.println("\n=== Parsing Back to Objects ===");
        System.out.println("Parsed '" + dmyInput + "' -> " + parsedDmyDate);
        System.out.println("Parsed '" + timestampInput + "' -> " + parsedTimestamp);
        System.out.println("Parsed '" + readableInput + "' -> " + parsedReadableDate);
    }
}
