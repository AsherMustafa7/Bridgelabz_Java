package DateAndTime.CodingChallenges;

/*
Problem 2 (Easy): Event Management & Countdown Calculator
Concepts: LocalDate, ChronoUnit, DayOfWeek, DateTimeFormatter

Problem Statement:
Build an Event Management & Countdown Calculator using the Java 8 Date & Time API
that accepts an event name, a registration date, and the number of days until the
event. Validate inputs (non-empty name, valid date, days between 1 and 365
inclusive), compute the event date, weekday, exact day difference using
ChronoUnit.DAYS.between, and whether the event year is a leap year. Also provide
an optional method to compute remaining days relative to any reference date.

Hint =>
1. Validate that eventName is non-empty, registrationDate is non-null, and
   daysUntilEvent is between 1 and 365 (inclusive).
2. Calculate eventDate using registrationDate.plusDays(daysUntilEvent).
3. Format dates as "dd MMMM yyyy" and obtain the weekday via DayOfWeek.
4. Use ChronoUnit.DAYS.between(registrationDate, eventDate) to verify countdown days.
5. Check eventDate.isLeapYear() to report YES or NO, and expose a reusable method
   accepting a referenceDate for live countdown calculations.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class Q2_EventCountdownCalculator {

    // Minimum and maximum allowed countdown days
    private static final int MIN_DAYS = 1;
    private static final int MAX_DAYS = 365;

    // Formatter for "16 January 2027" style dates
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH);

    // Data class encapsulating validated event details and computed results
    public static class EventDetails {
        private final String eventName;
        private final LocalDate registrationDate;
        private final LocalDate eventDate;
        private final String eventDay;
        private final long daysUntilEvent;
        private final int eventYear;
        private final boolean leapYear;

        // Constructor initializing all computed event details
        public EventDetails(
                String eventName,
                LocalDate registrationDate,
                LocalDate eventDate,
                String eventDay,
                long daysUntilEvent,
                int eventYear,
                boolean leapYear) {
            this.eventName = eventName;
            this.registrationDate = registrationDate;
            this.eventDate = eventDate;
            this.eventDay = eventDay;
            this.daysUntilEvent = daysUntilEvent;
            this.eventYear = eventYear;
            this.leapYear = leapYear;
        }

        // Getter for the computed event date
        public LocalDate getEventDate() {
            return eventDate;
        }

        // Format the event details report
        public String formatReport() {
            StringBuilder sb = new StringBuilder();
            sb.append("========== EVENT DETAILS ==========\n");
            sb.append("Event Name        : ").append(eventName).append("\n");
            sb.append("Registration Date : ").append(registrationDate.format(DATE_FORMATTER)).append("\n");
            sb.append("Event Date        : ").append(eventDate.format(DATE_FORMATTER)).append("\n");
            sb.append("Event Day         : ").append(eventDay).append("\n");
            sb.append("Days Until Event  : ").append(daysUntilEvent).append("\n");
            sb.append("Event Year        : ").append(eventYear).append("\n");
            sb.append("Leap Year         : ").append(leapYear ? "YES" : "NO").append("\n");
            sb.append("===================================");
            return sb.toString();
        }
    }

    // Validate inputs and compute full EventDetails
    public static EventDetails calculateEventDetails(
            String eventName,
            LocalDate registrationDate,
            int daysUntilEvent) {

        // Validate that the event name is non-null and non-empty
        if (eventName == null || eventName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Event Name: must not be empty.");
        }

        // Validate that the registration date is provided
        if (registrationDate == null) {
            throw new IllegalArgumentException("Invalid Registration Date: must not be null.");
        }

        // Validate that daysUntilEvent lies within [1, 365]
        if (daysUntilEvent < MIN_DAYS || daysUntilEvent > MAX_DAYS) {
            throw new IllegalArgumentException(
                    "Invalid Days Until Event (" + daysUntilEvent + "): must be between "
                            + MIN_DAYS + " and " + MAX_DAYS + " inclusive.");
        }

        // Compute the event date by adding the specified number of days
        LocalDate eventDate = registrationDate.plusDays(daysUntilEvent);

        // Get the full English day-of-week name (e.g., Saturday)
        String eventDay = eventDate.getDayOfWeek()
                .getDisplayName(TextStyle.FULL, Locale.ENGLISH);

        // Compute day difference explicitly using ChronoUnit.DAYS.between
        long verifiedDays = ChronoUnit.DAYS.between(registrationDate, eventDate);

        // Extract event year and check leap year status
        int eventYear = eventDate.getYear();
        boolean isLeapYear = eventDate.isLeapYear();

        // Return the populated EventDetails object
        return new EventDetails(
                eventName.trim(),
                registrationDate,
                eventDate,
                eventDay,
                verifiedDays,
                eventYear,
                isLeapYear);
    }

    // Optional reusable method to calculate remaining days relative to an injectable reference date
    public static long calculateRemainingDays(LocalDate eventDate, LocalDate referenceDate) {
        if (eventDate == null || referenceDate == null) {
            throw new IllegalArgumentException("Event date and reference date must not be null.");
        }
        // Positive if event is in the future, 0 if today, negative if already passed
        return ChronoUnit.DAYS.between(referenceDate, eventDate);
    }

    // Format remaining days relative to a reference date as a readable status message
    public static String describeCountdown(LocalDate eventDate, LocalDate referenceDate) {
        long remaining = calculateRemainingDays(eventDate, referenceDate);
        if (remaining > 0) {
            return remaining + " day(s) remaining from " + referenceDate.format(DATE_FORMATTER);
        } else if (remaining == 0) {
            return "Event is TODAY (" + referenceDate.format(DATE_FORMATTER) + ")!";
        } else {
            return "Event occurred " + Math.abs(remaining) + " day(s) ago relative to "
                    + referenceDate.format(DATE_FORMATTER);
        }
    }

    // Helper method to execute a test case and gracefully report validation errors
    private static void runTestCase(
            String label,
            String eventName,
            LocalDate registrationDate,
            int days) {
        System.out.println("\n--- " + label + " ---");
        try {
            EventDetails details = calculateEventDetails(eventName, registrationDate, days);
            System.out.println(details.formatReport());
        } catch (IllegalArgumentException ex) {
            System.out.println("Validation Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Demonstrate the exact Sample Input and Expected Output
        System.out.println(">>> SAMPLE INPUT & EXPECTED OUTPUT <<<");
        EventDetails sampleEvent = calculateEventDetails(
                "Annual Tech Fest",
                LocalDate.of(2026, 12, 2),
                45);
        System.out.println(sampleEvent.formatReport());

        // Demonstrate optional countdown relative to an injectable reference date
        LocalDate referenceDate = LocalDate.of(2027, 1, 1);
        System.out.println("Live Countdown Check : "
                + describeCountdown(sampleEvent.getEventDate(), referenceDate));

        // Execute all 7 test cases from the specification
        System.out.println("\n>>> EXECUTING ALL 7 TEST CASES <<<");

        // Test Case 1: Normal same-month countdown
        runTestCase(
                "Test Case 1: Same Month (2026-12-02 + 10 days)",
                "Developer Meetup",
                LocalDate.of(2026, 12, 2),
                10);

        // Test Case 2: Start of year + 30 days
        runTestCase(
                "Test Case 2: Start of Year (2026-01-01 + 30 days)",
                "New Year Hackathon",
                LocalDate.of(2026, 1, 1),
                30);

        // Test Case 3: Crossing February in a leap year (2024)
        runTestCase(
                "Test Case 3: Leap Year Crossing Feb (2024-02-20 + 10 days)",
                "Spring Summit",
                LocalDate.of(2024, 2, 20),
                10);

        // Test Case 4: Crossing year boundary (Dec 2026 -> Jan 2027)
        runTestCase(
                "Test Case 4: Year Rollover (2026-12-25 + 10 days)",
                "Winter Expo",
                LocalDate.of(2026, 12, 25),
                10);

        // Test Case 5: Landing directly on Leap Day (29 February 2024)
        runTestCase(
                "Test Case 5: Leap Day Boundary (2024-02-28 + 1 day)",
                "Leap Day Gala",
                LocalDate.of(2024, 2, 28),
                1);

        // Test Case 6: Invalid days = 0 (below minimum)
        runTestCase(
                "Test Case 6: Invalid Days = 0",
                "Instant Event",
                LocalDate.of(2026, 12, 2),
                0);

        // Test Case 7: Invalid days = 366 (above maximum 365)
        runTestCase(
                "Test Case 7: Invalid Days = 366",
                "Far Future Conference",
                LocalDate.of(2026, 12, 2),
                366);
    }
}
