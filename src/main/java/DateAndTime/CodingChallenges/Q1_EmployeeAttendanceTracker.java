package DateAndTime.CodingChallenges;

/*
Problem 1 (Easy): Employee Attendance & Working Hours Management
Concepts: LocalDate, LocalTime, Duration, DateTimeFormatter

Problem Statement:
Build an Employee Attendance & Working Hours Management program that records an
employee's attendance date, check-in time, and check-out time using the Java 8
Date & Time API. The system must validate inputs, classify arrival status against
the 09:00 AM office start time (ON TIME vs LATE), compute total working duration,
check whether the required 8-hour workday is met (COMPLETED vs INSUFFICIENT with
remaining duration), and display a formatted attendance report.

Hint =>
1. Validate employee ID (non-empty), employee name (at least 3 characters),
   check-out strictly after check-in, and total working duration <= 16 hours.
2. Compare check-in time against LocalTime.of(9, 0) to determine ON TIME or LATE.
3. Use Duration.between(checkInTime, checkOutTime) to compute hours and minutes.
4. Compare working duration against Duration.ofHours(8); if insufficient, subtract
   working duration from 8 hours to compute the remaining duration.
5. Format date as "dd MMMM yyyy", weekday using DayOfWeek full display name, and
   times in 12-hour AM/PM format ("hh:mm a") with DateTimeFormatter.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;

public class Q1_EmployeeAttendanceTracker {

    // Define the official office start time (09:00 AM)
    private static final LocalTime OFFICE_START_TIME = LocalTime.of(9, 0);

    // Define the minimum required daily working duration (8 hours)
    private static final Duration REQUIRED_WORK_DURATION = Duration.ofHours(8);

    // Define the maximum allowed daily working duration (16 hours)
    private static final Duration MAX_WORK_DURATION = Duration.ofHours(16);

    // Define date formatter for "02 December 2026" style output
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH);

    // Define 12-hour time formatter for "09:15 AM" / "06:00 PM" style output
    private static final DateTimeFormatter TIME_FORMATTER =
            DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH);

    // Immutable record-style class to hold validated attendance details and results
    public static class AttendanceReport {
        private final String employeeId;
        private final String employeeName;
        private final LocalDate attendanceDate;
        private final LocalTime checkInTime;
        private final LocalTime checkOutTime;
        private final String arrivalStatus;
        private final Duration workingDuration;
        private final String workStatus;
        private final Duration remainingDuration;

        // Constructor initializing all computed attendance report fields
        public AttendanceReport(
                String employeeId,
                String employeeName,
                LocalDate attendanceDate,
                LocalTime checkInTime,
                LocalTime checkOutTime,
                String arrivalStatus,
                Duration workingDuration,
                String workStatus,
                Duration remainingDuration) {
            this.employeeId = employeeId;
            this.employeeName = employeeName;
            this.attendanceDate = attendanceDate;
            this.checkInTime = checkInTime;
            this.checkOutTime = checkOutTime;
            this.arrivalStatus = arrivalStatus;
            this.workingDuration = workingDuration;
            this.workStatus = workStatus;
            this.remainingDuration = remainingDuration;
        }

        // Format and return the complete attendance report string
        public String formatReport() {
            // Resolve the full weekday name in English (e.g., Wednesday)
            String dayOfWeek = attendanceDate.getDayOfWeek()
                    .getDisplayName(TextStyle.FULL, Locale.ENGLISH);

            // Build the structured report line by line
            StringBuilder report = new StringBuilder();
            report.append("========== ATTENDANCE REPORT ==========\n");
            report.append("Employee ID     : ").append(employeeId).append("\n");
            report.append("Employee Name   : ").append(employeeName).append("\n");
            report.append("Date            : ").append(attendanceDate.format(DATE_FORMATTER)).append("\n");
            report.append("Day             : ").append(dayOfWeek).append("\n");
            report.append("Check-In Time   : ").append(checkInTime.format(TIME_FORMATTER)).append("\n");
            report.append("Check-Out Time  : ").append(checkOutTime.format(TIME_FORMATTER)).append("\n");
            report.append("Arrival Status  : ").append(arrivalStatus).append("\n");
            report.append("Working Hours   : ").append(formatDuration(workingDuration)).append("\n");
            report.append("Work Status     : ").append(workStatus).append("\n");

            // Display remaining required duration only when work hours are insufficient
            if ("INSUFFICIENT".equals(workStatus)) {
                report.append("Remaining Hours : ").append(formatDuration(remainingDuration)).append("\n");
            }
            report.append("=======================================");
            return report.toString();
        }
    }

    // Validate all attendance inputs and generate an AttendanceReport
    public static AttendanceReport generateAttendanceReport(
            String employeeId,
            String employeeName,
            LocalDate attendanceDate,
            LocalTime checkInTime,
            LocalTime checkOutTime) {

        // Validate that employee ID is provided and non-blank
        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Employee ID: must not be empty.");
        }

        // Validate that employee name has at least 3 non-whitespace characters
        if (employeeName == null || employeeName.trim().length() < 3) {
            throw new IllegalArgumentException("Invalid Employee Name: must be at least 3 characters.");
        }

        // Validate that date and time parameters are not null
        if (attendanceDate == null || checkInTime == null || checkOutTime == null) {
            throw new IllegalArgumentException("Attendance date, check-in, and check-out times are required.");
        }

        // Ensure check-out time is strictly after check-in time
        if (!checkOutTime.isAfter(checkInTime)) {
            throw new IllegalArgumentException(
                    "Invalid Timing: Check-out time (" + checkOutTime + ") must be strictly after check-in time (" + checkInTime + ").");
        }

        // Calculate total working duration between check-in and check-out
        Duration workingDuration = Duration.between(checkInTime, checkOutTime);

        // Ensure total working duration does not exceed the 16-hour maximum limit
        if (workingDuration.compareTo(MAX_WORK_DURATION) > 0) {
            throw new IllegalArgumentException(
                    "Invalid Duration: Working duration (" + formatDuration(workingDuration) + ") cannot exceed 16 hours.");
        }

        // Classify arrival as ON TIME if check-in <= 09:00, otherwise LATE
        String arrivalStatus = checkInTime.isAfter(OFFICE_START_TIME) ? "LATE" : "ON TIME";

        // Determine if the required 8-hour workday has been completed
        boolean isCompleted = workingDuration.compareTo(REQUIRED_WORK_DURATION) >= 0;
        String workStatus = isCompleted ? "COMPLETED" : "INSUFFICIENT";

        // Compute remaining duration if working hours are below 8 hours
        Duration remainingDuration = isCompleted
                ? Duration.ZERO
                : REQUIRED_WORK_DURATION.minus(workingDuration);

        // Return the populated AttendanceReport object
        return new AttendanceReport(
                employeeId.trim(),
                employeeName.trim(),
                attendanceDate,
                checkInTime,
                checkOutTime,
                arrivalStatus,
                workingDuration,
                workStatus,
                remainingDuration);
    }

    // Format a Duration into "<H> Hours <M> Minutes"
    public static String formatDuration(Duration duration) {
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        return hours + " Hours " + minutes + " Minutes";
    }

    // Helper method to execute and display a single test case with graceful error handling
    private static void runTestCase(
            String label,
            String employeeId,
            String employeeName,
            LocalDate date,
            LocalTime checkIn,
            LocalTime checkOut) {
        System.out.println("\n--- " + label + " ---");
        try {
            AttendanceReport report = generateAttendanceReport(employeeId, employeeName, date, checkIn, checkOut);
            System.out.println(report.formatReport());
        } catch (IllegalArgumentException ex) {
            System.out.println("Validation Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Demonstrate the exact Sample Input and Expected Output
        System.out.println(">>> SAMPLE INPUT & EXPECTED OUTPUT <<<");
        runTestCase(
                "Sample Case: EMP101 - Rahul Sharma (09:15 to 18:00)",
                "EMP101",
                "Rahul Sharma",
                LocalDate.of(2026, 12, 2),
                LocalTime.of(9, 15),
                LocalTime.of(18, 0));

        // Execute all 6 test cases from the specification
        System.out.println("\n>>> EXECUTING ALL TEST CASES <<<");

        // Test Case 1: Exact office start time and exact 8 hours worked
        runTestCase(
                "Test Case 1: Exact On-Time & Exact 8 Hours (09:00 - 17:00)",
                "EMP201",
                "Priya Nair",
                LocalDate.of(2026, 12, 2),
                LocalTime.of(9, 0),
                LocalTime.of(17, 0));

        // Test Case 2: Late arrival but completed required hours
        runTestCase(
                "Test Case 2: Late Arrival & Completed (09:15 - 18:00)",
                "EMP202",
                "Rahul Sharma",
                LocalDate.of(2026, 12, 2),
                LocalTime.of(9, 15),
                LocalTime.of(18, 0));

        // Test Case 3: Early arrival but insufficient working hours (7h 30m)
        runTestCase(
                "Test Case 3: Early Arrival & Insufficient (08:30 - 16:00)",
                "EMP203",
                "Sneha Patel",
                LocalDate.of(2026, 12, 2),
                LocalTime.of(8, 30),
                LocalTime.of(16, 0));

        // Test Case 4: Late arrival and insufficient working hours (5h 0m)
        runTestCase(
                "Test Case 4: Late Arrival & Insufficient (10:00 - 15:00)",
                "EMP204",
                "Vikram Mehta",
                LocalDate.of(2026, 12, 2),
                LocalTime.of(10, 0),
                LocalTime.of(15, 0));

        // Test Case 5: Invalid case where check-in equals check-out
        runTestCase(
                "Test Case 5: Invalid Equal Times (09:00 - 09:00)",
                "EMP205",
                "Ananya Verma",
                LocalDate.of(2026, 12, 2),
                LocalTime.of(9, 0),
                LocalTime.of(9, 0));

        // Test Case 6: Invalid case where check-out is before check-in
        runTestCase(
                "Test Case 6: Invalid Reversed Times (18:00 - 09:00)",
                "EMP206",
                "Karan Singh",
                LocalDate.of(2026, 12, 2),
                LocalTime.of(18, 0),
                LocalTime.of(9, 0));

        // Additional boundary check: Working duration exceeding 16 hours
        runTestCase(
                "Boundary Check: Exceeds 16-Hour Limit (06:00 - 22:30)",
                "EMP207",
                "Rohan Das",
                LocalDate.of(2026, 12, 2),
                LocalTime.of(6, 0),
                LocalTime.of(22, 30));
    }
}
