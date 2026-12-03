package DateAndTime;

/*
8. Write a Java program to demonstrate date comparison and validation using isBefore(), isAfter(), and isEqual() to
   compare dates, evaluate submission deadlines, and validate whether candidate dates fall within an allowed date range.

Hint =>
1. Import LocalDate from the java.time package.
2. Compare sample dates with isBefore(), isAfter(), and isEqual() and print the boolean results.
3. Implement a helper method that checks whether a submission date is on time, on the exact deadline, or overdue.
4. Implement a helper method that validates whether a target date falls inclusively within [startDate, endDate].
5. Test multiple edge cases (before start, on start, inside range, on end, after end) and print clear verdicts.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.LocalDate;

public class DateComparisonAndValidation {
    public static void main(String[] args) {
        // Define three dates to demonstrate basic chronological comparison methods
        LocalDate dateA = LocalDate.of(2026, 12, 1);
        LocalDate dateB = LocalDate.of(2026, 12, 10);
        LocalDate dateC = LocalDate.of(2026, 12, 1);

        // Compare dates using isBefore(), isAfter(), and isEqual()
        System.out.println("=== Basic Date Comparisons ===");
        System.out.println(dateA + " isBefore " + dateB + ": " + dateA.isBefore(dateB));
        System.out.println(dateB + " isAfter  " + dateA + ": " + dateB.isAfter(dateA));
        System.out.println(dateA + " isEqual  " + dateC + ": " + dateA.isEqual(dateC));
        System.out.println(dateA + " isEqual  " + dateB + ": " + dateA.isEqual(dateB));

        // Define a project submission deadline and test three submission dates against it
        LocalDate deadline = LocalDate.of(2026, 12, 15);
        LocalDate earlySubmission = LocalDate.of(2026, 12, 12);
        LocalDate exactDeadlineSubmission = LocalDate.of(2026, 12, 15);
        LocalDate lateSubmission = LocalDate.of(2026, 12, 18);

        // Evaluate and print the status of each submission relative to the deadline
        System.out.println("\n=== Deadline Checks (Deadline: " + deadline + ") ===");
        System.out.println("Submission " + earlySubmission + "         -> " + checkDeadline(earlySubmission, deadline));
        System.out.println("Submission " + exactDeadlineSubmission + "         -> " + checkDeadline(exactDeadlineSubmission, deadline));
        System.out.println("Submission " + lateSubmission + "         -> " + checkDeadline(lateSubmission, deadline));

        // Define a promotional window from 2026-12-01 to 2026-12-31 (inclusive)
        LocalDate rangeStart = LocalDate.of(2026, 12, 1);
        LocalDate rangeEnd = LocalDate.of(2026, 12, 31);

        // Prepare candidate dates covering boundaries and out-of-range cases
        LocalDate[] testDates = {
                LocalDate.of(2026, 11, 30), // One day before start
                LocalDate.of(2026, 12, 1),  // Exact start boundary
                LocalDate.of(2026, 12, 15), // Inside range
                LocalDate.of(2026, 12, 31), // Exact end boundary
                LocalDate.of(2027, 1, 1)    // One day after end
        };

        // Validate each candidate date against the inclusive date range
        System.out.println("\n=== Date Range Validation [" + rangeStart + " to " + rangeEnd + "] ===");
        for (LocalDate candidate : testDates) {
            boolean withinRange = isWithinInclusiveRange(candidate, rangeStart, rangeEnd);
            System.out.println("Date " + candidate + " valid? " + withinRange);
        }
    }

    // Check whether a submission date is early, on the deadline, or late
    private static String checkDeadline(LocalDate submissionDate, LocalDate deadline) {
        if (submissionDate.isBefore(deadline)) {
            return "ON TIME (submitted before deadline)";
        } else if (submissionDate.isEqual(deadline)) {
            return "ON TIME (submitted on exact deadline)";
        } else {
            return "OVERDUE (submitted after deadline)";
        }
    }

    // Validate that targetDate is neither before startDate nor after endDate (inclusive bounds)
    private static boolean isWithinInclusiveRange(LocalDate targetDate, LocalDate startDate, LocalDate endDate) {
        return !targetDate.isBefore(startDate) && !targetDate.isAfter(endDate);
    }
}
