package DateAndTime;

/*
1. Write a Java program to demonstrate core LocalDate operations including creating dates with now(), of(), and parse(),
   performing date arithmetic with plusDays() and minusMonths(), checking leap years with isLeapYear(), and retrieving
   the day of the week using getDayOfWeek().

Hint =>
1. Import LocalDate and DayOfWeek from the java.time package.
2. Create LocalDate instances using LocalDate.now(), LocalDate.of(year, month, day), and LocalDate.parse(isoDateString).
3. Perform immutable date manipulations using plusDays() and minusMonths().
4. Check leap year status with isLeapYear() and retrieve weekday details using getDayOfWeek().
5. Print all created, modified, and inspected LocalDate values clearly to the console.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.DayOfWeek;
import java.time.LocalDate;

public class LocalDateBasics {
    public static void main(String[] args) {
        // Obtain the current system date using LocalDate.now()
        LocalDate currentDate = LocalDate.now();
        // Print today's date in ISO-8601 format (yyyy-MM-dd)
        System.out.println("Current Date: " + currentDate);

        // Create a specific date using LocalDate.of(year, month, dayOfMonth)
        LocalDate independenceDay = LocalDate.of(1947, 8, 15);
        // Display the constructed date
        System.out.println("Specific Date (of): " + independenceDay);

        // Parse an ISO-8601 formatted date string into a LocalDate object
        LocalDate parsedDate = LocalDate.parse("2024-02-29");
        // Display the parsed date
        System.out.println("Parsed Date (parse): " + parsedDate);

        // Add 15 days to the current date (returns a new immutable LocalDate)
        LocalDate dateAfter15Days = currentDate.plusDays(15);
        // Display the future date after adding days
        System.out.println("Current Date + 15 Days: " + dateAfter15Days);

        // Subtract 3 months from the current date
        LocalDate dateBefore3Months = currentDate.minusMonths(3);
        // Display the past date after subtracting months
        System.out.println("Current Date - 3 Months: " + dateBefore3Months);

        // Check whether the parsed date's year (2024) is a leap year
        boolean isParsedLeapYear = parsedDate.isLeapYear();
        // Check whether the current date's year is a leap year
        boolean isCurrentLeapYear = currentDate.isLeapYear();
        // Print leap year check results
        System.out.println("Is " + parsedDate.getYear() + " a leap year? " + isParsedLeapYear);
        System.out.println("Is " + currentDate.getYear() + " a leap year? " + isCurrentLeapYear);

        // Retrieve the DayOfWeek enum constant for today's date
        DayOfWeek currentDayOfWeek = currentDate.getDayOfWeek();
        // Retrieve the DayOfWeek enum constant for the specific historical date
        DayOfWeek independenceDayOfWeek = independenceDay.getDayOfWeek();
        // Print the day of the week for both dates
        System.out.println("Day of Week for " + currentDate + ": " + currentDayOfWeek);
        System.out.println("Day of Week for " + independenceDay + ": " + independenceDayOfWeek);

        // Extract and display additional date components such as day of year and month length
        System.out.println("Day of Year for " + currentDate + ": " + currentDate.getDayOfYear());
        System.out.println("Length of Month (" + parsedDate.getMonth() + " " + parsedDate.getYear() + "): "
                + parsedDate.lengthOfMonth() + " days");
    }
}
