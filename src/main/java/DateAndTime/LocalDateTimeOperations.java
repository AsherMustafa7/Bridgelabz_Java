package DateAndTime;

/*
3. Write a Java program to demonstrate LocalDateTime operations including combining LocalDate and LocalTime instances,
   extracting individual date and time components, and modifying specific fields immutably using withYear(),
   withMonth(), and withHour().

Hint =>
1. Create separate LocalDate and LocalTime objects and combine them with LocalDateTime.of(), atTime(), and atDate().
2. Extract date and time sub-objects using toLocalDate() and toLocalTime().
3. Read granular components such as year, month, day, hour, minute, and second.
4. Create updated copies of LocalDateTime using withYear(), withMonth(), and withHour().
5. Verify that the original LocalDateTime remains unchanged due to immutability.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class LocalDateTimeOperations {
    public static void main(String[] args) {
        // Create a LocalDate representing a conference date
        LocalDate conferenceDate = LocalDate.of(2026, 6, 18);
        // Create a LocalTime representing the opening keynote start time
        LocalTime keynoteTime = LocalTime.of(10, 45, 30);

        // Combine LocalDate and LocalTime using LocalDateTime.of()
        LocalDateTime keynoteDateTime = LocalDateTime.of(conferenceDate, keynoteTime);
        // Combine LocalDate and LocalTime using date.atTime()
        LocalDateTime viaAtTime = conferenceDate.atTime(keynoteTime);
        // Combine LocalTime and LocalDate using time.atDate()
        LocalDateTime viaAtDate = keynoteTime.atDate(conferenceDate);

        // Display all three combined LocalDateTime instances
        System.out.println("Combined via LocalDateTime.of(): " + keynoteDateTime);
        System.out.println("Combined via date.atTime():      " + viaAtTime);
        System.out.println("Combined via time.atDate():      " + viaAtDate);

        // Extract LocalDate and LocalTime parts back from the LocalDateTime
        LocalDate extractedDate = keynoteDateTime.toLocalDate();
        LocalTime extractedTime = keynoteDateTime.toLocalTime();
        // Print the extracted date and time objects
        System.out.println("\nExtracted LocalDate: " + extractedDate);
        System.out.println("Extracted LocalTime: " + extractedTime);

        // Extract individual numerical and enum fields from LocalDateTime
        System.out.println("\nExtracted Components:");
        System.out.println("Year:        " + keynoteDateTime.getYear());
        System.out.println("Month:       " + keynoteDateTime.getMonth() + " (" + keynoteDateTime.getMonthValue() + ")");
        System.out.println("Day:         " + keynoteDateTime.getDayOfMonth());
        System.out.println("Day of Week: " + keynoteDateTime.getDayOfWeek());
        System.out.println("Hour:        " + keynoteDateTime.getHour());
        System.out.println("Minute:      " + keynoteDateTime.getMinute());
        System.out.println("Second:      " + keynoteDateTime.getSecond());

        // Modify only the year field to 2028 using withYear()
        LocalDateTime updatedYear = keynoteDateTime.withYear(2028);
        // Modify only the month field to December (12) using withMonth()
        LocalDateTime updatedMonth = keynoteDateTime.withMonth(12);
        // Modify only the hour field to 15 (3 PM) using withHour()
        LocalDateTime updatedHour = keynoteDateTime.withHour(15);
        // Chain multiple wither methods to reschedule year, month, and hour together
        LocalDateTime rescheduled = keynoteDateTime.withYear(2027).withMonth(9).withHour(14);

        // Display modified instances alongside the unchanged original instance
        System.out.println("\nModified LocalDateTime Values:");
        System.out.println("Original DateTime:         " + keynoteDateTime);
        System.out.println("After withYear(2028):      " + updatedYear);
        System.out.println("After withMonth(12):       " + updatedMonth);
        System.out.println("After withHour(15):        " + updatedHour);
        System.out.println("Chained Rescheduled Event: " + rescheduled);
    }
}
