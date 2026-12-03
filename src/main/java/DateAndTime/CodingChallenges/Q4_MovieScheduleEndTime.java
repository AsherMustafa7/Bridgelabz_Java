package DateAndTime.CodingChallenges;

/*
Problem 4 (Easy): Movie Ticket Booking & End-Time Calculator
Concepts: LocalDate, LocalTime, LocalDateTime, Duration, DateTimeFormatter

Problem Statement:
Build a Movie Ticket Booking & End-Time Calculator using the Java 8 Date & Time
API. Given a movie name, show date, show start time, and movie duration in hours
and minutes, validate all inputs (non-empty name, hours >= 0, minutes 0..59,
total duration 1..300 minutes), combine date and time into a LocalDateTime, add
the duration to calculate the end date and time, and determine whether the movie
ENDS SAME DAY or ENDS NEXT DAY. Also provide a reusable method to calculate the
gap between the end of one show and the start of the next show.

Hint =>
1. Validate movieName (non-empty), durationHours >= 0, durationMinutes in [0, 59],
   and totalMinutes = durationHours * 60 + durationMinutes in [1, 300].
2. Combine showDate and showTime using LocalDateTime.of(showDate, showTime).
3. Add Duration.ofMinutes(totalMinutes) to compute endDateTime.
4. Compare startDateTime.toLocalDate() and endDateTime.toLocalDate() to report
   ENDS SAME DAY or ENDS NEXT DAY.
5. Provide a method calculateGapBetweenShows(LocalDateTime, LocalDateTime) using
   Duration.between to compute turnaround time between consecutive shows.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Q4_MovieScheduleEndTime {

    // Minimum and maximum allowed movie duration in minutes
    private static final int MIN_DURATION_MINUTES = 1;
    private static final int MAX_DURATION_MINUTES = 300;

    // Date formatter for "02 December 2026" style output
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH);

    // 12-hour AM/PM time formatter for "10:30 PM" / "01:00 AM" style output
    private static final DateTimeFormatter TIME_FORMATTER =
            DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH);

    // Data class holding a validated movie schedule and computed end details
    public static class MovieSchedule {
        private final String movieName;
        private final LocalDateTime startDateTime;
        private final LocalDateTime endDateTime;
        private final Duration duration;
        private final String dayStatus;

        // Constructor initializing all schedule fields
        public MovieSchedule(
                String movieName,
                LocalDateTime startDateTime,
                LocalDateTime endDateTime,
                Duration duration,
                String dayStatus) {
            this.movieName = movieName;
            this.startDateTime = startDateTime;
            this.endDateTime = endDateTime;
            this.duration = duration;
            this.dayStatus = dayStatus;
        }

        // Getter for computed end LocalDateTime (useful for inter-show gap calculation)
        public LocalDateTime getEndDateTime() {
            return endDateTime;
        }

        // Format the movie schedule report
        public String formatReport() {
            StringBuilder sb = new StringBuilder();
            sb.append("========== MOVIE SCHEDULE ==========\n");
            sb.append("Movie Name      : ").append(movieName).append("\n");
            sb.append("Show Date       : ").append(startDateTime.toLocalDate().format(DATE_FORMATTER)).append("\n");
            sb.append("Start Time      : ").append(startDateTime.toLocalTime().format(TIME_FORMATTER)).append("\n");
            sb.append("Movie Duration  : ").append(formatDuration(duration)).append("\n");
            sb.append("End Date        : ").append(endDateTime.toLocalDate().format(DATE_FORMATTER)).append("\n");
            sb.append("End Time        : ").append(endDateTime.toLocalTime().format(TIME_FORMATTER)).append("\n");
            sb.append("Schedule Status : ").append(dayStatus).append("\n");
            sb.append("====================================");
            return sb.toString();
        }
    }

    // Validate inputs and compute the complete MovieSchedule
    public static MovieSchedule calculateMovieSchedule(
            String movieName,
            LocalDate showDate,
            LocalTime showTime,
            int durationHours,
            int durationMinutes) {

        // Validate that movie name is non-null and non-empty
        if (movieName == null || movieName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Movie Name: must not be empty.");
        }

        // Validate that show date and show time are provided
        if (showDate == null || showTime == null) {
            throw new IllegalArgumentException("Show date and show time must not be null.");
        }

        // Validate hours >= 0 and minutes within [0, 59]
        if (durationHours < 0) {
            throw new IllegalArgumentException("Invalid Hours (" + durationHours + "): must be >= 0.");
        }
        if (durationMinutes < 0 || durationMinutes > 59) {
            throw new IllegalArgumentException("Invalid Minutes (" + durationMinutes + "): must be between 0 and 59.");
        }

        // Compute total duration in minutes and enforce [1, 300] inclusive
        int totalMinutes = durationHours * 60 + durationMinutes;
        if (totalMinutes < MIN_DURATION_MINUTES || totalMinutes > MAX_DURATION_MINUTES) {
            throw new IllegalArgumentException(
                    "Invalid Total Duration (" + totalMinutes + " minutes): must be between "
                            + MIN_DURATION_MINUTES + " and " + MAX_DURATION_MINUTES + " minutes inclusive.");
        }

        // Combine showDate and showTime into a LocalDateTime
        LocalDateTime startDateTime = LocalDateTime.of(showDate, showTime);

        // Build Duration and add it to startDateTime to compute endDateTime
        Duration movieDuration = Duration.ofMinutes(totalMinutes);
        LocalDateTime endDateTime = startDateTime.plus(movieDuration);

        // Determine whether the show finishes on the same calendar date or rolls over to the next day
        String dayStatus = endDateTime.toLocalDate().equals(startDateTime.toLocalDate())
                ? "ENDS SAME DAY"
                : "ENDS NEXT DAY";

        // Return the populated MovieSchedule
        return new MovieSchedule(
                movieName.trim(),
                startDateTime,
                endDateTime,
                movieDuration,
                dayStatus);
    }

    // Optional reusable method to calculate the gap between the end of one show and the start of the next show
    public static String calculateGapBetweenShows(LocalDateTime firstShowEnd, LocalDateTime nextShowStart) {
        if (firstShowEnd == null || nextShowStart == null) {
            throw new IllegalArgumentException("Both show timestamps must be non-null.");
        }
        // Reject overlapping shows cleanly with an informative message
        if (nextShowStart.isBefore(firstShowEnd)) {
            Duration overlap = Duration.between(nextShowStart, firstShowEnd);
            return "SHOW OVERLAP DETECTED by " + formatDuration(overlap);
        }
        Duration gap = Duration.between(firstShowEnd, nextShowStart);
        return formatDuration(gap);
    }

    // Format a Duration into "<H> Hours <M> Minutes"
    public static String formatDuration(Duration duration) {
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        return hours + " Hours " + minutes + " Minutes";
    }

    // Helper method to run a test case with graceful error reporting
    private static void runTestCase(
            String label,
            String movieName,
            LocalDate showDate,
            LocalTime showTime,
            int hours,
            int minutes) {
        System.out.println("\n--- " + label + " ---");
        try {
            MovieSchedule schedule = calculateMovieSchedule(movieName, showDate, showTime, hours, minutes);
            System.out.println(schedule.formatReport());
        } catch (IllegalArgumentException ex) {
            System.out.println("Validation Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Demonstrate the exact Sample Input and Expected Output
        System.out.println(">>> SAMPLE INPUT & EXPECTED OUTPUT <<<");
        MovieSchedule sampleSchedule = calculateMovieSchedule(
                "Interstellar",
                LocalDate.of(2026, 12, 2),
                LocalTime.of(22, 30),
                2,
                30);
        System.out.println(sampleSchedule.formatReport());

        // Demonstrate optional gap between consecutive shows
        LocalDateTime nextShowStart = LocalDateTime.of(2026, 12, 3, 1, 45);
        System.out.println("Next Show Start : "
                + nextShowStart.toLocalDate().format(DATE_FORMATTER) + " "
                + nextShowStart.toLocalTime().format(TIME_FORMATTER));
        System.out.println("Gap Between Shows: "
                + calculateGapBetweenShows(sampleSchedule.getEndDateTime(), nextShowStart));

        // Execute all 6 test cases from the specification
        System.out.println("\n>>> EXECUTING ALL 6 TEST CASES <<<");

        // Test Case 1: Normal afternoon show ending on the same day
        runTestCase(
                "Test Case 1: Normal Same-Day Show (14:00 + 2h 15m)",
                "Inception",
                LocalDate.of(2026, 12, 2),
                LocalTime.of(14, 0),
                2,
                15);

        // Test Case 2: Late-night show crossing midnight into next day
        runTestCase(
                "Test Case 2: Midnight Crossover (22:30 + 2h 30m)",
                "Interstellar",
                LocalDate.of(2026, 12, 2),
                LocalTime.of(22, 30),
                2,
                30);

        // Test Case 3: Show ending right at 12:00 AM midnight (next day boundary)
        runTestCase(
                "Test Case 3: Exact Midnight End (22:00 + 2h 00m)",
                "Dune: Part Two",
                LocalDate.of(2026, 12, 2),
                LocalTime.of(22, 0),
                2,
                0);

        // Test Case 4: Year-end rollover (2026-12-31 23:00 + 120m -> 01 Jan 2027 01:00 AM)
        runTestCase(
                "Test Case 4: Year-End Rollover (2026-12-31 23:00 + 2h 00m)",
                "New Year Special",
                LocalDate.of(2026, 12, 31),
                LocalTime.of(23, 0),
                2,
                0);

        // Test Case 5: Invalid duration = 0 minutes
        runTestCase(
                "Test Case 5: Invalid 0-Minute Duration (0h 0m)",
                "Short Teaser",
                LocalDate.of(2026, 12, 2),
                LocalTime.of(18, 0),
                0,
                0);

        // Test Case 6: Invalid duration = 301 minutes (exceeds 300-minute max)
        runTestCase(
                "Test Case 6: Invalid 301-Minute Duration (5h 1m)",
                "Director's Marathon Cut",
                LocalDate.of(2026, 12, 2),
                LocalTime.of(12, 0),
                5,
                1);
    }
}
