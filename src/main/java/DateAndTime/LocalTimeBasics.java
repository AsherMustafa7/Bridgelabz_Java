package DateAndTime;

/*
2. Write a Java program to demonstrate core LocalTime operations including obtaining the current time with now(),
   constructing custom times with of(), adjusting times with plusHours() and minusMinutes(), comparing times with
   isBefore() and isAfter(), and truncating sub-unit precision with truncatedTo().

Hint =>
1. Import LocalTime and ChronoUnit from the java.time and java.time.temporal packages.
2. Create LocalTime instances using LocalTime.now() and LocalTime.of(hour, minute, second).
3. Perform time arithmetic using plusHours() and minusMinutes().
4. Compare two LocalTime instances using isBefore() and isAfter().
5. Use truncatedTo(ChronoUnit.MINUTES) and truncatedTo(ChronoUnit.SECONDS) to strip smaller time units.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class LocalTimeBasics {
    public static void main(String[] args) {
        // Capture the current system time including nanoseconds
        LocalTime currentTime = LocalTime.now();
        // Display the full current time
        System.out.println("Current Time (now): " + currentTime);

        // Create a specific morning time (09:30:00) using LocalTime.of()
        LocalTime workStartTime = LocalTime.of(9, 30, 0);
        // Create an evening time (18:15:45) using LocalTime.of()
        LocalTime workEndTime = LocalTime.of(18, 15, 45);
        // Print the constructed start and end times
        System.out.println("Work Start Time (of): " + workStartTime);
        System.out.println("Work End Time (of): " + workEndTime);

        // Add 3 hours to the work start time to find the lunch break start
        LocalTime lunchTime = workStartTime.plusHours(3);
        // Print the calculated lunch time
        System.out.println("Work Start + 3 Hours (Lunch): " + lunchTime);

        // Subtract 25 minutes from the work end time to set a wrap-up reminder
        LocalTime wrapUpReminder = workEndTime.minusMinutes(25);
        // Print the wrap-up reminder time
        System.out.println("Work End - 25 Minutes (Wrap-Up): " + wrapUpReminder);

        // Check if work start time occurs before lunch time
        boolean isStartBeforeLunch = workStartTime.isBefore(lunchTime);
        // Check if work end time occurs after lunch time
        boolean isEndAfterLunch = workEndTime.isAfter(lunchTime);
        // Check if lunch time occurs after work end time (expected false)
        boolean isLunchAfterEnd = lunchTime.isAfter(workEndTime);
        // Display comparison results
        System.out.println("Is " + workStartTime + " before " + lunchTime + "? " + isStartBeforeLunch);
        System.out.println("Is " + workEndTime + " after " + lunchTime + "? " + isEndAfterLunch);
        System.out.println("Is " + lunchTime + " after " + workEndTime + "? " + isLunchAfterEnd);

        // Truncate the current time to whole seconds, dropping nanoseconds
        LocalTime truncatedToSeconds = currentTime.truncatedTo(ChronoUnit.SECONDS);
        // Truncate the current time to whole minutes, dropping seconds and nanoseconds
        LocalTime truncatedToMinutes = currentTime.truncatedTo(ChronoUnit.MINUTES);
        // Truncate the work end time to whole hours, dropping minutes and seconds
        LocalTime truncatedToHours = workEndTime.truncatedTo(ChronoUnit.HOURS);

        // Print all truncated time values
        System.out.println("Current Time Truncated to Seconds: " + truncatedToSeconds);
        System.out.println("Current Time Truncated to Minutes: " + truncatedToMinutes);
        System.out.println("Work End Time Truncated to Hours: " + truncatedToHours);
    }
}
