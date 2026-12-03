package DateAndTime.CodingChallenges;

/*
Problem 5 (Medium): Employee Leave Management & Holiday Calculator
Concepts: LocalDate, DayOfWeek, ChronoUnit, Set, List, DateTimeFormatter

Problem Statement:
Build an Employee Leave Management & Holiday Calculator using the Java 8 Date &
Time API. Given an employee ID, name, leave type, start and end dates, available
leave balance, and a list of company holidays, validate all inputs (startDate <=
endDate, inclusive calendar days <= 60, leaveBalance >= 0, unique holidays <= 20),
iterate over each inclusive day in [startDate, endDate], exclude weekends
(Saturday/Sunday) and company holidays (ensuring a holiday falling on a weekend
is excluded only once with a clear combined reason), and approve the request only
when working leave days <= leaveBalance (leaving balance untouched if rejected).

Hint =>
1. Validate employeeId, employeeName, leaveType, startDate <= endDate,
   inclusive calendar days <= 60, leaveBalance >= 0, and deduplicated holidays <= 20.
2. Deduplicate company holidays using a Set<LocalDate>.
3. Iterate from startDate to endDate inclusive; check both isWeekend and isHoliday
   so overlapping weekend+holiday dates are excluded once with a combined reason.
4. Approve the leave if workingDays <= leaveBalance and deduct workingDays;
   otherwise mark REJECTED with 0 days deducted.
5. Format the leave report clearly listing calendar days, working days, excluded
   dates with reasons, balance before/deducted/after, and final status.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class Q5_EmployeeLeaveHolidayCalculator {

    // Maximum allowed inclusive calendar days for a single leave request
    private static final long MAX_CALENDAR_DAYS = 60;

    // Maximum allowed unique company holidays in the holiday list
    private static final int MAX_UNIQUE_HOLIDAYS = 20;

    // Date formatter for "21 December 2026" style dates
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH);

    // Small value class representing an excluded date and why it was excluded
    public static class ExcludedDate {
        private final LocalDate date;
        private final String reason;

        public ExcludedDate(LocalDate date, String reason) {
            this.date = date;
            this.reason = reason;
        }

        public LocalDate getDate() {
            return date;
        }

        public String getReason() {
            return reason;
        }

        @Override
        public String toString() {
            return date.format(DATE_FORMATTER) + " (" + reason + ")";
        }
    }

    // Data class holding the full computed leave evaluation report
    public static class LeaveReport {
        private final String employeeId;
        private final String employeeName;
        private final String leaveType;
        private final LocalDate startDate;
        private final LocalDate endDate;
        private final long totalCalendarDays;
        private final List<LocalDate> workingLeaveDays;
        private final List<ExcludedDate> excludedDates;
        private final int balanceBefore;
        private final int daysDeducted;
        private final int balanceAfter;
        private final String approvalStatus;

        // Constructor initializing all computed leave report fields
        public LeaveReport(
                String employeeId,
                String employeeName,
                String leaveType,
                LocalDate startDate,
                LocalDate endDate,
                long totalCalendarDays,
                List<LocalDate> workingLeaveDays,
                List<ExcludedDate> excludedDates,
                int balanceBefore,
                int daysDeducted,
                int balanceAfter,
                String approvalStatus) {
            this.employeeId = employeeId;
            this.employeeName = employeeName;
            this.leaveType = leaveType;
            this.startDate = startDate;
            this.endDate = endDate;
            this.totalCalendarDays = totalCalendarDays;
            this.workingLeaveDays = workingLeaveDays;
            this.excludedDates = excludedDates;
            this.balanceBefore = balanceBefore;
            this.daysDeducted = daysDeducted;
            this.balanceAfter = balanceAfter;
            this.approvalStatus = approvalStatus;
        }

        // Format and return the structured leave report
        public String formatReport() {
            StringBuilder sb = new StringBuilder();
            sb.append("========== LEAVE REPORT ==========\n");
            sb.append("Employee ID     : ").append(employeeId).append("\n");
            sb.append("Employee Name   : ").append(employeeName).append("\n");
            sb.append("Leave Type      : ").append(leaveType).append("\n");
            sb.append("Leave Period    : ")
                    .append(startDate.format(DATE_FORMATTER))
                    .append(" to ")
                    .append(endDate.format(DATE_FORMATTER)).append("\n");
            sb.append("Calendar Days   : ").append(totalCalendarDays).append("\n");
            sb.append("Working Days    : ").append(workingLeaveDays.size()).append("\n");
            sb.append("Excluded Dates  : ").append(excludedDates.size()).append("\n");

            // Print each excluded date with its specific reason
            if (excludedDates.isEmpty()) {
                sb.append("  - None\n");
            } else {
                for (ExcludedDate excluded : excludedDates) {
                    sb.append("  - ").append(excluded).append("\n");
                }
            }

            sb.append("Balance Before  : ").append(balanceBefore).append(" Days\n");
            sb.append("Days Deducted   : ").append(daysDeducted).append(" Days\n");
            sb.append("Balance After   : ").append(balanceAfter).append(" Days\n");
            sb.append("Leave Status    : ").append(approvalStatus).append("\n");
            sb.append("==================================");
            return sb.toString();
        }
    }

    // Validate inputs, classify all dates in [startDate, endDate], and generate LeaveReport
    public static LeaveReport processLeaveRequest(
            String employeeId,
            String employeeName,
            String leaveType,
            LocalDate startDate,
            LocalDate endDate,
            int leaveBalance,
            List<LocalDate> holidays) {

        // Validate basic employee and leave metadata
        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Employee ID: must not be empty.");
        }
        if (employeeName == null || employeeName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Employee Name: must not be empty.");
        }
        if (leaveType == null || leaveType.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Leave Type: must not be empty.");
        }

        // Validate start and end dates
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and end date must not be null.");
        }
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException(
                    "Invalid Date Range: Start date (" + startDate + ") cannot be after end date (" + endDate + ").");
        }

        // Compute inclusive calendar day count and ensure it does not exceed 60 days
        long totalCalendarDays = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        if (totalCalendarDays > MAX_CALENDAR_DAYS) {
            throw new IllegalArgumentException(
                    "Invalid Leave Duration (" + totalCalendarDays + " calendar days): cannot exceed "
                            + MAX_CALENDAR_DAYS + " days.");
        }

        // Validate that leave balance is non-negative
        if (leaveBalance < 0) {
            throw new IllegalArgumentException("Invalid Leave Balance (" + leaveBalance + "): cannot be negative.");
        }

        // Deduplicate holidays via a Set while ignoring any null entries
        Set<LocalDate> uniqueHolidays = new LinkedHashSet<>();
        if (holidays != null) {
            for (LocalDate holiday : holidays) {
                if (holiday != null) {
                    uniqueHolidays.add(holiday);
                }
            }
        }

        // Validate that unique holiday count does not exceed 20
        if (uniqueHolidays.size() > MAX_UNIQUE_HOLIDAYS) {
            throw new IllegalArgumentException(
                    "Too Many Holidays (" + uniqueHolidays.size() + "): maximum allowed is "
                            + MAX_UNIQUE_HOLIDAYS + " unique holidays.");
        }

        // Lists to collect billable working days and excluded non-working days
        List<LocalDate> workingLeaveDays = new ArrayList<>();
        List<ExcludedDate> excludedDates = new ArrayList<>();

        // Iterate over every date in [startDate, endDate] inclusive
        for (LocalDate current = startDate; !current.isAfter(endDate); current = current.plusDays(1)) {
            DayOfWeek dayOfWeek = current.getDayOfWeek();
            boolean isWeekend = (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY);
            boolean isHoliday = uniqueHolidays.contains(current);
            String dayName = dayOfWeek.getDisplayName(TextStyle.FULL, Locale.ENGLISH);

            // Ensure a date that is both weekend and company holiday is excluded ONLY ONCE
            if (isWeekend && isHoliday) {
                excludedDates.add(new ExcludedDate(current, "Weekend - " + dayName + " & Company Holiday"));
            } else if (isHoliday) {
                excludedDates.add(new ExcludedDate(current, "Company Holiday"));
            } else if (isWeekend) {
                excludedDates.add(new ExcludedDate(current, "Weekend - " + dayName));
            } else {
                workingLeaveDays.add(current);
            }
        }

        // Determine approval status and balance deduction
        int requiredWorkingDays = workingLeaveDays.size();
        boolean approved = requiredWorkingDays <= leaveBalance;
        int daysDeducted = approved ? requiredWorkingDays : 0;
        int balanceAfter = leaveBalance - daysDeducted;
        String approvalStatus = approved ? "APPROVED" : "REJECTED";

        // Return the populated LeaveReport
        return new LeaveReport(
                employeeId.trim(),
                employeeName.trim(),
                leaveType.trim().toUpperCase(Locale.ENGLISH),
                startDate,
                endDate,
                totalCalendarDays,
                workingLeaveDays,
                excludedDates,
                leaveBalance,
                daysDeducted,
                balanceAfter,
                approvalStatus);
    }

    // Helper method to execute a test case with graceful validation error handling
    private static void runTestCase(
            String label,
            String employeeId,
            String employeeName,
            String leaveType,
            LocalDate startDate,
            LocalDate endDate,
            int balance,
            List<LocalDate> holidays) {
        System.out.println("\n--- " + label + " ---");
        try {
            LeaveReport report = processLeaveRequest(
                    employeeId, employeeName, leaveType, startDate, endDate, balance, holidays);
            System.out.println(report.formatReport());
        } catch (IllegalArgumentException ex) {
            System.out.println("Validation Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Demonstrate the exact Sample Input and Expected Output
        System.out.println(">>> SAMPLE INPUT & EXPECTED OUTPUT <<<");
        runTestCase(
                "Sample Case: EMP102 - Rahul Sharma (2026-12-21 to 2026-12-27, Holiday 25 Dec)",
                "EMP102",
                "Rahul Sharma",
                "CASUAL",
                LocalDate.of(2026, 12, 21),
                LocalDate.of(2026, 12, 27),
                10,
                Collections.singletonList(LocalDate.of(2026, 12, 25)));

        // Execute all 6 test cases from the specification
        System.out.println("\n>>> EXECUTING ALL 6 TEST CASES <<<");

        // Test Case 1: Normal weekday leave with no holidays or weekends
        runTestCase(
                "Test Case 1: Pure Weekday Leave (2026-12-07 to 2026-12-10, Balance 8)",
                "EMP301",
                "Aditi Rao",
                "EARNED",
                LocalDate.of(2026, 12, 7),
                LocalDate.of(2026, 12, 10),
                8,
                Collections.emptyList());

        // Test Case 2: Leave spanning only weekend days (0 working days deducted)
        runTestCase(
                "Test Case 2: Weekend-Only Leave (2026-12-26 to 2026-12-27, Balance 5)",
                "EMP302",
                "Rohan Verma",
                "CASUAL",
                LocalDate.of(2026, 12, 26),
                LocalDate.of(2026, 12, 27),
                5,
                Collections.emptyList());

        // Test Case 3: Company holiday falling on a weekend + duplicate holiday input
        runTestCase(
                "Test Case 3: Holiday on Weekend & Duplicate Holiday (2026-12-24 to 2026-12-28)",
                "EMP303",
                "Divya Menon",
                "SICK",
                LocalDate.of(2026, 12, 24),
                LocalDate.of(2026, 12, 28),
                5,
                Arrays.asList(
                        LocalDate.of(2026, 12, 25),
                        LocalDate.of(2026, 12, 26),
                        LocalDate.of(2026, 12, 26)));

        // Test Case 4: Insufficient leave balance (REJECTED, balance remains unchanged)
        runTestCase(
                "Test Case 4: Insufficient Leave Balance (5 working days, Balance 3)",
                "EMP304",
                "Suresh Nair",
                "CASUAL",
                LocalDate.of(2026, 12, 7),
                LocalDate.of(2026, 12, 11),
                3,
                Collections.emptyList());

        // Test Case 5: Invalid date range (startDate > endDate)
        runTestCase(
                "Test Case 5: Invalid Date Range (2026-12-15 to 2026-12-10)",
                "EMP305",
                "Meenakshi Iyer",
                "CASUAL",
                LocalDate.of(2026, 12, 15),
                LocalDate.of(2026, 12, 10),
                10,
                Collections.emptyList());

        // Test Case 6: Invalid duration exceeding 60 inclusive calendar days
        runTestCase(
                "Test Case 6: Exceeds 60 Calendar Days (2026-01-01 to 2026-03-10)",
                "EMP306",
                "Arjun Kapoor",
                "EARNED",
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 3, 10),
                50,
                Collections.emptyList());
    }
}
