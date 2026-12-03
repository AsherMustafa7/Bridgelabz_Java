package DateAndTime;

/*
10. Write a Java program to demonstrate ChronoUnit (DAYS, WEEKS, MONTHS, YEARS, HOURS, MINUTES) by calculating exact
    differences between dates and timestamps and generating recurring event schedules using ChronoUnit-based arithmetic.

Hint =>
1. Import LocalDate, LocalDateTime, DateTimeFormatter, and ChronoUnit.
2. Use ChronoUnit.DAYS.between(), WEEKS.between(), MONTHS.between(), and YEARS.between() on two LocalDate values.
3. Use ChronoUnit.HOURS.between() and MINUTES.between() on two LocalDateTime values.
4. Generate a recurring weekly sprint schedule and a monthly billing schedule using plus(amount, ChronoUnit.<UNIT>).
5. Print all exact unit differences and generated recurring schedules clearly.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class ChronoUnitAndDateArithmetic {
    public static void main(String[] args) {
        // Define two sample dates to measure differences across multiple calendar units
        LocalDate startDate = LocalDate.of(2024, 1, 1);
        LocalDate endDate = LocalDate.of(2026, 12, 3);

        // Calculate exact differences in DAYS, WEEKS, MONTHS, and YEARS using ChronoUnit.between()
        long daysBetween = ChronoUnit.DAYS.between(startDate, endDate);
        long weeksBetween = ChronoUnit.WEEKS.between(startDate, endDate);
        long monthsBetween = ChronoUnit.MONTHS.between(startDate, endDate);
        long yearsBetween = ChronoUnit.YEARS.between(startDate, endDate);

        // Print date-based ChronoUnit differences
        System.out.println("=== Date Differences (" + startDate + " to " + endDate + ") ===");
        System.out.println("Total Days:   " + daysBetween);
        System.out.println("Total Weeks:  " + weeksBetween);
        System.out.println("Total Months: " + monthsBetween);
        System.out.println("Total Years:  " + yearsBetween);

        // Define two LocalDateTime timestamps for measuring time-based units
        LocalDateTime flightDeparture = LocalDateTime.of(2026, 12, 3, 22, 15);
        LocalDateTime flightArrival = LocalDateTime.of(2026, 12, 4, 11, 45);

        // Calculate exact differences in HOURS and MINUTES
        long hoursBetween = ChronoUnit.HOURS.between(flightDeparture, flightArrival);
        long minutesBetween = ChronoUnit.MINUTES.between(flightDeparture, flightArrival);

        // Print time-based ChronoUnit differences
        System.out.println("\n=== Timestamp Differences ===");
        System.out.println("Departure:     " + flightDeparture);
        System.out.println("Arrival:       " + flightArrival);
        System.out.println("Total Hours:   " + hoursBetween + " hours");
        System.out.println("Total Minutes: " + minutesBetween + " minutes");

        // Generate a schedule of 5 bi-weekly sprint reviews using ChronoUnit.WEEKS
        LocalDate firstSprintReview = LocalDate.of(2026, 12, 4);
        System.out.println("\n=== Bi-Weekly Sprint Review Schedule (5 Sprints) ===");
        for (int sprint = 0; sprint < 5; sprint++) {
            // Advance by (sprint * 2) weeks from the first sprint review date
            LocalDate sprintDate = firstSprintReview.plus(sprint * 2L, ChronoUnit.WEEKS);
            System.out.println("Sprint " + (sprint + 1) + " Review: " + sprintDate + " (" + sprintDate.getDayOfWeek() + ")");
        }

        // Generate a schedule of 4 monthly maintenance windows using ChronoUnit.MONTHS
        LocalDateTime firstMaintenance = LocalDateTime.of(2026, 12, 15, 2, 0);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        System.out.println("\n=== Monthly Maintenance Windows (4 Months) ===");
        for (int monthOffset = 0; monthOffset < 4; monthOffset++) {
            // Add monthOffset months and also compute a 90-minute window end using ChronoUnit.MINUTES
            LocalDateTime windowStart = firstMaintenance.plus(monthOffset, ChronoUnit.MONTHS);
            LocalDateTime windowEnd = windowStart.plus(90, ChronoUnit.MINUTES);
            System.out.println("Window " + (monthOffset + 1) + ": " + windowStart.format(formatter)
                    + " -> " + windowEnd.format(formatter));
        }
    }
}
