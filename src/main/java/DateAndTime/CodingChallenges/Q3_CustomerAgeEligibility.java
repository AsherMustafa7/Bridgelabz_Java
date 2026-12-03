package DateAndTime.CodingChallenges;

/*
Problem 3 (Easy): Customer Age & Eligibility Verification System
Concepts: LocalDate, Period, ChronoUnit, Month, Year

Problem Statement:
Build a Customer Age & Eligibility Verification System using the Java 8 Date &
Time API. Given a customer name, date of birth (DOB), and a reference date, the
system must validate the inputs (non-empty name, DOB not after reference date,
age <= 120 years), calculate exact age in years, months, and days via Period,
verify adult eligibility (>= 18 years), compute the next birthday date and
remaining days (treating Feb 29 DOB as Feb 28 in non-leap years), and report
whether the birth year was a leap year.

Hint =>
1. Validate customerName (non-empty), dob <= referenceDate, and age <= 120 years.
2. Compute exact age using Period.between(dob, referenceDate).
3. Check adult eligibility with age.getYears() >= 18.
4. For the next birthday, map Feb 29 to Feb 28 in non-leap years; if the birthday
   in referenceDate's year is on or before referenceDate, advance to the next year
   (while explicitly noting when today is the customer's exact birthday).
5. Compute remaining days until next birthday using ChronoUnit.DAYS.between and
   check birth year leap status with dob.isLeapYear().

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.LocalDate;
import java.time.Month;
import java.time.Period;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class Q3_CustomerAgeEligibility {

    // Minimum adult eligibility age in years
    private static final int ADULT_AGE_THRESHOLD = 18;

    // Maximum valid customer age in years
    private static final int MAX_VALID_AGE = 120;

    // Date formatter for "15 August 2005" style dates
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH);

    // Data class encapsulating validated customer age and eligibility results
    public static class CustomerReport {
        private final String customerName;
        private final LocalDate dob;
        private final LocalDate referenceDate;
        private final Period exactAge;
        private final boolean eligible;
        private final boolean birthdayToday;
        private final LocalDate nextBirthday;
        private final long daysUntilNextBirthday;
        private final boolean birthYearLeap;

        // Constructor initializing all customer report fields
        public CustomerReport(
                String customerName,
                LocalDate dob,
                LocalDate referenceDate,
                Period exactAge,
                boolean eligible,
                boolean birthdayToday,
                LocalDate nextBirthday,
                long daysUntilNextBirthday,
                boolean birthYearLeap) {
            this.customerName = customerName;
            this.dob = dob;
            this.referenceDate = referenceDate;
            this.exactAge = exactAge;
            this.eligible = eligible;
            this.birthdayToday = birthdayToday;
            this.nextBirthday = nextBirthday;
            this.daysUntilNextBirthday = daysUntilNextBirthday;
            this.birthYearLeap = birthYearLeap;
        }

        // Format and return the structured customer eligibility report
        public String formatReport() {
            String ageText = exactAge.getYears() + " Years, "
                    + exactAge.getMonths() + " Months, "
                    + exactAge.getDays() + " Days";

            StringBuilder sb = new StringBuilder();
            sb.append("========== CUSTOMER REPORT ==========\n");
            sb.append("Customer Name       : ").append(customerName).append("\n");
            sb.append("Date of Birth       : ").append(dob.format(DATE_FORMATTER)).append("\n");
            sb.append("Reference Date      : ").append(referenceDate.format(DATE_FORMATTER)).append("\n");
            sb.append("Exact Age           : ").append(ageText).append("\n");
            sb.append("Eligibility Status  : ").append(eligible ? "ELIGIBLE" : "NOT ELIGIBLE").append("\n");
            if (birthdayToday) {
                sb.append("Birthday Note       : Happy Birthday! Today is the customer's birthday.\n");
            }
            sb.append("Next Birthday       : ").append(nextBirthday.format(DATE_FORMATTER)).append("\n");
            sb.append("Days Until Birthday : ").append(daysUntilNextBirthday).append(" Days\n");
            sb.append("Birth Year Leap     : ").append(birthYearLeap ? "YES" : "NO").append("\n");
            sb.append("=====================================");
            return sb.toString();
        }
    }

    // Resolve the observed birthday date for a given target year (Feb 29 -> Feb 28 in non-leap years)
    public static LocalDate resolveBirthdayInYear(LocalDate dob, int targetYear) {
        if (dob.getMonth() == Month.FEBRUARY && dob.getDayOfMonth() == 29 && !Year.isLeap(targetYear)) {
            return LocalDate.of(targetYear, Month.FEBRUARY, 28);
        }
        return LocalDate.of(targetYear, dob.getMonth(), dob.getDayOfMonth());
    }

    // Validate customer details and generate the CustomerReport
    public static CustomerReport verifyCustomer(
            String customerName,
            LocalDate dob,
            LocalDate referenceDate) {

        // Validate that customer name is non-null and non-empty
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Customer Name: must not be empty.");
        }

        // Validate that DOB and reference date are provided
        if (dob == null || referenceDate == null) {
            throw new IllegalArgumentException("Date of birth and reference date must not be null.");
        }

        // Ensure DOB is not in the future relative to the reference date
        if (dob.isAfter(referenceDate)) {
            throw new IllegalArgumentException(
                    "Invalid DOB (" + dob + "): cannot be after reference date (" + referenceDate + ").");
        }

        // Compute exact age using Period.between
        Period exactAge = Period.between(dob, referenceDate);

        // Validate that age does not exceed 120 years
        if (exactAge.getYears() > MAX_VALID_AGE) {
            throw new IllegalArgumentException(
                    "Invalid Age (" + exactAge.getYears() + " years): cannot exceed " + MAX_VALID_AGE + " years.");
        }

        // Determine adult eligibility (age >= 18 years)
        boolean isEligible = exactAge.getYears() >= ADULT_AGE_THRESHOLD;

        // Compute this year's observed birthday and check if today is the birthday
        LocalDate birthdayThisYear = resolveBirthdayInYear(dob, referenceDate.getYear());
        boolean isBirthdayToday = birthdayThisYear.isEqual(referenceDate);

        // If the birthday in the reference year is on or before referenceDate, move to the next year
        LocalDate nextBirthday = birthdayThisYear.isAfter(referenceDate)
                ? birthdayThisYear
                : resolveBirthdayInYear(dob, referenceDate.getYear() + 1);

        // Compute remaining days until the next birthday
        long daysUntilNextBirthday = ChronoUnit.DAYS.between(referenceDate, nextBirthday);

        // Check whether the customer's birth year was a leap year
        boolean isBirthYearLeap = dob.isLeapYear();

        // Return the populated CustomerReport
        return new CustomerReport(
                customerName.trim(),
                dob,
                referenceDate,
                exactAge,
                isEligible,
                isBirthdayToday,
                nextBirthday,
                daysUntilNextBirthday,
                isBirthYearLeap);
    }

    // Helper method to run and display a single test case with exception handling
    private static void runTestCase(
            String label,
            String customerName,
            LocalDate dob,
            LocalDate referenceDate) {
        System.out.println("\n--- " + label + " ---");
        try {
            CustomerReport report = verifyCustomer(customerName, dob, referenceDate);
            System.out.println(report.formatReport());
        } catch (IllegalArgumentException ex) {
            System.out.println("Validation Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Common reference date used across the sample and test cases
        LocalDate referenceDate = LocalDate.of(2026, 12, 2);

        // Demonstrate the exact Sample Input and Expected Output
        System.out.println(">>> SAMPLE INPUT & EXPECTED OUTPUT <<<");
        runTestCase(
                "Sample Case: Aman Verma (DOB 2005-08-15, Ref 2026-12-02)",
                "Aman Verma",
                LocalDate.of(2005, 8, 15),
                referenceDate);

        // Execute all 6 test cases from the specification using reference date 2026-12-02
        System.out.println("\n>>> EXECUTING ALL 6 TEST CASES (Ref: 2026-12-02) <<<");

        // Test Case 1: Adult customer whose birthday already passed this year
        runTestCase(
                "Test Case 1: Adult Customer (DOB 2000-05-15)",
                "Neha Kapoor",
                LocalDate.of(2000, 5, 15),
                referenceDate);

        // Test Case 2: Minor customer whose birthday is tomorrow
        runTestCase(
                "Test Case 2: Minor Customer, Birthday Tomorrow (DOB 2010-12-03)",
                "Aarav Joshi",
                LocalDate.of(2010, 12, 3),
                referenceDate);

        // Test Case 3: Exact 18th birthday today (boundary: ELIGIBLE)
        runTestCase(
                "Test Case 3: Turns 18 Today (DOB 2008-12-02)",
                "Riya Sharma",
                LocalDate.of(2008, 12, 2),
                referenceDate);

        // Test Case 4: One day short of 18 (boundary: NOT ELIGIBLE)
        runTestCase(
                "Test Case 4: One Day Shy of 18 (DOB 2008-12-03)",
                "Kabir Rao",
                LocalDate.of(2008, 12, 3),
                referenceDate);

        // Test Case 5: Invalid future DOB
        runTestCase(
                "Test Case 5: Invalid Future DOB (DOB 2028-01-01)",
                "Future User",
                LocalDate.of(2028, 1, 1),
                referenceDate);

        // Test Case 6: Leap-day birthday (29 Feb 2000 -> observed 28 Feb 2027)
        runTestCase(
                "Test Case 6: Leap-Day Birthday (DOB 2000-02-29)",
                "Meera Iyer",
                LocalDate.of(2000, 2, 29),
                referenceDate);
    }
}
