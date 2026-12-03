package DateAndTime;

/*
9. Write a Java program to demonstrate TemporalAdjusters including firstDayOfMonth(), lastDayOfMonth(),
   next(DayOfWeek.MONDAY), firstInMonth(), and firstDayOfNextYear() to compute recurring calendar boundaries and
   weekday-based dates.

Hint =>
1. Import DayOfWeek, LocalDate, and TemporalAdjusters from java.time and java.time.temporal.
2. Start with a reference LocalDate and apply date.with(TemporalAdjusters.<adjuster>()).
3. Compute firstDayOfMonth(), lastDayOfMonth(), next(DayOfWeek.MONDAY), firstInMonth(DayOfWeek.FRIDAY), and firstDayOfNextYear().
4. Also demonstrate previousOrSame() and dayOfWeekInMonth() for richer calendar scheduling.
5. Print each adjusted date alongside its DayOfWeek to verify accuracy.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;

public class TemporalAdjustersDemo {
    public static void main(String[] args) {
        // Define a reference date for applying TemporalAdjusters
        LocalDate referenceDate = LocalDate.of(2026, 12, 3);
        System.out.println("Reference Date: " + referenceDate + " (" + referenceDate.getDayOfWeek() + ")");

        // Find the first day of the current month
        LocalDate firstDayOfMonth = referenceDate.with(TemporalAdjusters.firstDayOfMonth());
        // Find the last day of the current month
        LocalDate lastDayOfMonth = referenceDate.with(TemporalAdjusters.lastDayOfMonth());
        // Find the next strictly upcoming Monday after the reference date
        LocalDate nextMonday = referenceDate.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        // Find the first Friday in the reference date's month
        LocalDate firstFridayInMonth = referenceDate.with(TemporalAdjusters.firstInMonth(DayOfWeek.FRIDAY));
        // Find the first day of the next calendar year
        LocalDate firstDayOfNextYear = referenceDate.with(TemporalAdjusters.firstDayOfNextYear());

        // Print the five core TemporalAdjusters results
        System.out.println("\n=== Core TemporalAdjusters ===");
        System.out.println("First Day of Month:     " + firstDayOfMonth + " (" + firstDayOfMonth.getDayOfWeek() + ")");
        System.out.println("Last Day of Month:      " + lastDayOfMonth + " (" + lastDayOfMonth.getDayOfWeek() + ")");
        System.out.println("Next Monday:            " + nextMonday + " (" + nextMonday.getDayOfWeek() + ")");
        System.out.println("First Friday in Month:  " + firstFridayInMonth + " (" + firstFridayInMonth.getDayOfWeek() + ")");
        System.out.println("First Day of Next Year: " + firstDayOfNextYear + " (" + firstDayOfNextYear.getDayOfWeek() + ")");

        // Additional practical adjusters: third Wednesday of the month and last Sunday of the month
        LocalDate thirdWednesday = referenceDate.with(TemporalAdjusters.dayOfWeekInMonth(3, DayOfWeek.WEDNESDAY));
        LocalDate lastSunday = referenceDate.with(TemporalAdjusters.lastInMonth(DayOfWeek.SUNDAY));
        // Find the most recent Monday (or today if already Monday)
        LocalDate previousOrSameMonday = referenceDate.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));

        // Display the additional calendar scheduling dates
        System.out.println("\n=== Additional Calendar Adjusters ===");
        System.out.println("Third Wednesday of Month: " + thirdWednesday + " (" + thirdWednesday.getDayOfWeek() + ")");
        System.out.println("Last Sunday of Month:     " + lastSunday + " (" + lastSunday.getDayOfWeek() + ")");
        System.out.println("Previous or Same Monday:  " + previousOrSameMonday + " (" + previousOrSameMonday.getDayOfWeek() + ")");
    }
}
