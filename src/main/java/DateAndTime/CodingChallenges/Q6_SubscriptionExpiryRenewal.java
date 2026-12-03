package DateAndTime.CodingChallenges;

/*
Problem 6 (Medium): Subscription Expiry, Renewal & Billing System
Concepts: LocalDate, Period, ChronoUnit, DateTimeFormatter, Enum

Write a Java program using the Java 8 Date & Time API to manage customer subscriptions,
calculate calendar-accurate expiry dates, track remaining days, classify subscription status,
and compute renewal billing periods.
- Support subscription plans: MONTHLY (1 month), QUARTERLY (3 months), and YEARLY (1 year)
  using calendar-based Period addition rather than fixed day counts.
- Validate that startDate is not after currentDate and that the plan type is valid.
- Compute remaining days with ChronoUnit.DAYS.between(currentDate, expiryDate).
  A subscription remains valid through its expiry date (remainingDays >= 0).
- Determine status:
  * EXPIRED       : currentDate is after expiryDate (remainingDays < 0)
  * EXPIRING SOON : remainingDays is between 0 and 7 inclusive
  * ACTIVE        : remainingDays is greater than 7
- Apply renewal rule:
  * If still valid on renewalDate (!renewalDate.isAfter(expiryDate)), next term starts on expiryDate.plusDays(1).
  * If expired on renewalDate (renewalDate.isAfter(expiryDate)), next term starts on renewalDate.

Hint =>
1. Define a SubscriptionPlan enum holding each plan's calendar Period (ofMonths(1), ofMonths(3), ofYears(1)).
2. Create an immutable Subscription record/model storing customer ID, customer name, startDate, plan, and expiryDate.
3. Validate inputs before calculation so startDate <= currentDate and plan names map to valid enum constants.
4. Compute expiryDate via startDate.plus(plan.getPeriod()) to handle varying month lengths and leap years accurately.
5. Use ChronoUnit.DAYS.between(currentDate, expiryDate) to derive remaining days and classify status.
6. Implement renewal calculation and run the sample scenario plus normal, boundary, leap-year, and invalid test cases.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class Q6_SubscriptionExpiryRenewal {

    // Formatter to display dates in readable "dd MMMM yyyy" format (e.g., 28 December 2026)
    private static final DateTimeFormatter DISPLAY_DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH);

    // Threshold in days at or below which an active subscription is flagged as EXPIRING SOON
    private static final long EXPIRING_SOON_THRESHOLD_DAYS = 7L;

    // Enum defining supported subscription plans with calendar-based Period durations
    public enum SubscriptionPlan {
        MONTHLY(Period.ofMonths(1)),
        QUARTERLY(Period.ofMonths(3)),
        YEARLY(Period.ofYears(1));

        // Calendar period associated with the plan
        private final Period period;

        // Constructor binding each enum constant to its calendar Period
        SubscriptionPlan(Period period) {
            this.period = period;
        }

        // Returns the calendar Period for this plan
        public Period getPeriod() {
            return period;
        }

        // Parses and validates a plan name string (case-insensitive)
        public static SubscriptionPlan fromString(String planName) {
            // Reject null or blank plan strings immediately
            if (planName == null || planName.trim().isEmpty()) {
                throw new IllegalArgumentException("Plan type cannot be null or empty.");
            }
            try {
                // Convert trimmed uppercase text into the matching SubscriptionPlan constant
                return SubscriptionPlan.valueOf(planName.trim().toUpperCase(Locale.ENGLISH));
            } catch (IllegalArgumentException ex) {
                // Provide a clear error message listing all allowed plan values
                throw new IllegalArgumentException(
                        "Invalid subscription plan '" + planName + "'. Allowed plans: MONTHLY, QUARTERLY, YEARLY.");
            }
        }
    }

    // Enum representing the lifecycle status of a subscription
    public enum SubscriptionStatus {
        ACTIVE("ACTIVE"),
        EXPIRING_SOON("EXPIRING SOON"),
        EXPIRED("EXPIRED");

        // Human-readable label printed in reports
        private final String label;

        // Constructor storing the display label
        SubscriptionStatus(String label) {
            this.label = label;
        }

        // Returns the formatted status label
        public String getLabel() {
            return label;
        }
    }

    // Immutable model representing a customer's subscription term
    public static final class Subscription {
        private final String customerId;
        private final String customerName;
        private final LocalDate startDate;
        private final SubscriptionPlan plan;
        private final LocalDate expiryDate;

        // Constructs a validated Subscription and calculates its calendar-based expiry date
        public Subscription(String customerId, String customerName, LocalDate startDate, SubscriptionPlan plan) {
            // Ensure customer ID is provided
            if (customerId == null || customerId.trim().isEmpty()) {
                throw new IllegalArgumentException("Customer ID cannot be null or empty.");
            }
            // Ensure customer name is provided
            if (customerName == null || customerName.trim().isEmpty()) {
                throw new IllegalArgumentException("Customer name cannot be null or empty.");
            }
            // Ensure start date is provided
            if (startDate == null) {
                throw new IllegalArgumentException("Start date cannot be null.");
            }
            // Ensure subscription plan is provided
            if (plan == null) {
                throw new IllegalArgumentException("Subscription plan cannot be null.");
            }

            // Assign validated fields
            this.customerId = customerId.trim();
            this.customerName = customerName.trim();
            this.startDate = startDate;
            this.plan = plan;
            // Compute expiry date using calendar-based Period addition (not fixed days)
            this.expiryDate = startDate.plus(plan.getPeriod());
        }

        public String getCustomerId() {
            return customerId;
        }

        public String getCustomerName() {
            return customerName;
        }

        public LocalDate getStartDate() {
            return startDate;
        }

        public SubscriptionPlan getPlan() {
            return plan;
        }

        public LocalDate getExpiryDate() {
            return expiryDate;
        }
    }

    // Immutable model capturing an evaluation snapshot of a subscription on a given currentDate
    public static final class SubscriptionReport {
        private final Subscription subscription;
        private final LocalDate currentDate;
        private final long remainingDays;
        private final SubscriptionStatus status;
        private final LocalDate nextRenewalStartDate;

        public SubscriptionReport(
                Subscription subscription,
                LocalDate currentDate,
                long remainingDays,
                SubscriptionStatus status,
                LocalDate nextRenewalStartDate) {
            this.subscription = subscription;
            this.currentDate = currentDate;
            this.remainingDays = remainingDays;
            this.status = status;
            this.nextRenewalStartDate = nextRenewalStartDate;
        }

        public Subscription getSubscription() {
            return subscription;
        }

        public LocalDate getCurrentDate() {
            return currentDate;
        }

        public long getRemainingDays() {
            return remainingDays;
        }

        public SubscriptionStatus getStatus() {
            return status;
        }

        public LocalDate getNextRenewalStartDate() {
            return nextRenewalStartDate;
        }
    }

    // Evaluates a subscription against currentDate after validating startDate <= currentDate
    public static SubscriptionReport evaluateSubscription(Subscription subscription, LocalDate currentDate) {
        // Reject missing subscription or reference date
        if (subscription == null || currentDate == null) {
            throw new IllegalArgumentException("Subscription and current date must not be null.");
        }
        // Validate that startDate is on or before currentDate
        if (subscription.getStartDate().isAfter(currentDate)) {
            throw new IllegalArgumentException(
                    "Invalid dates: Start date (" + subscription.getStartDate()
                            + ") cannot be after current date (" + currentDate + ").");
        }

        // Compute remaining days between currentDate and expiryDate
        long remainingDays = ChronoUnit.DAYS.between(currentDate, subscription.getExpiryDate());

        // Classify status according to expiry and 7-day warning rules
        SubscriptionStatus status = determineStatus(currentDate, subscription.getExpiryDate(), remainingDays);

        // Compute when the next billing term would begin if renewed on currentDate
        LocalDate nextRenewalStart = calculateNextRenewalStartDate(subscription.getExpiryDate(), currentDate);

        // Return structured evaluation report
        return new SubscriptionReport(subscription, currentDate, remainingDays, status, nextRenewalStart);
    }

    // Determines subscription status: EXPIRED, EXPIRING SOON (0..7 days), or ACTIVE (>7 days)
    public static SubscriptionStatus determineStatus(LocalDate currentDate, LocalDate expiryDate, long remainingDays) {
        // Subscription is expired only when currentDate is strictly after expiryDate
        if (currentDate.isAfter(expiryDate)) {
            return SubscriptionStatus.EXPIRED;
        }
        // Remaining days from 0 through 7 inclusive are classified as EXPIRING SOON
        if (remainingDays <= EXPIRING_SOON_THRESHOLD_DAYS) {
            return SubscriptionStatus.EXPIRING_SOON;
        }
        // More than 7 days remaining means the subscription is ACTIVE
        return SubscriptionStatus.ACTIVE;
    }

    // Calculates the start date of the renewed term based on whether the subscription is still valid
    public static LocalDate calculateNextRenewalStartDate(LocalDate expiryDate, LocalDate renewalDate) {
        // Validate non-null dates
        if (expiryDate == null || renewalDate == null) {
            throw new IllegalArgumentException("Expiry date and renewal date must not be null.");
        }
        // If still valid through expiryDate, next term seamlessly begins the day after expiry
        if (!renewalDate.isAfter(expiryDate)) {
            return expiryDate.plusDays(1);
        }
        // If already expired, the renewed term begins immediately on the renewal date
        return renewalDate;
    }

    // Creates a renewed Subscription term from an existing subscription on a given renewalDate
    public static Subscription renewSubscription(
            Subscription existingSubscription,
            SubscriptionPlan newPlan,
            LocalDate renewalDate) {
        // Validate all inputs
        if (existingSubscription == null || newPlan == null || renewalDate == null) {
            throw new IllegalArgumentException("Existing subscription, new plan, and renewal date must not be null.");
        }
        // Renewal date cannot precede the original subscription's start date
        if (renewalDate.isBefore(existingSubscription.getStartDate())) {
            throw new IllegalArgumentException(
                    "Renewal date (" + renewalDate + ") cannot be before original start date ("
                            + existingSubscription.getStartDate() + ").");
        }

        // Apply the renewal start-date rule (active vs expired)
        LocalDate renewedStartDate = calculateNextRenewalStartDate(existingSubscription.getExpiryDate(), renewalDate);

        // Build and return the renewed Subscription with calendar-based expiry calculation
        return new Subscription(
                existingSubscription.getCustomerId(),
                existingSubscription.getCustomerName(),
                renewedStartDate,
                newPlan);
    }

    // Prints a formatted subscription report matching the required output template
    public static void printReport(SubscriptionReport report) {
        Subscription sub = report.getSubscription();
        System.out.println("========== SUBSCRIPTION REPORT ==========");
        System.out.println("Customer ID       : " + sub.getCustomerId());
        System.out.println("Customer Name     : " + sub.getCustomerName());
        System.out.println("Plan Type         : " + sub.getPlan());
        System.out.println("Start Date        : " + sub.getStartDate().format(DISPLAY_DATE_FORMAT));
        System.out.println("Current Date      : " + report.getCurrentDate().format(DISPLAY_DATE_FORMAT));
        System.out.println("Expiry Date       : " + sub.getExpiryDate().format(DISPLAY_DATE_FORMAT));
        // Show 0 remaining days with overdue info if expired, otherwise exact remaining days
        if (report.getRemainingDays() < 0) {
            System.out.println("Remaining Days    : 0 (Expired " + Math.abs(report.getRemainingDays()) + " days ago)");
        } else {
            System.out.println("Remaining Days    : " + report.getRemainingDays());
        }
        System.out.println("Status            : " + report.getStatus().getLabel());
        System.out.println("Next Renewal Date : " + report.getNextRenewalStartDate().format(DISPLAY_DATE_FORMAT));
        System.out.println("=========================================");
    }

    // Helper method to execute a test case safely and catch expected validation exceptions
    private static void runTestCase(
            String caseTitle,
            String customerId,
            String customerName,
            LocalDate startDate,
            String planInput,
            LocalDate currentDate,
            boolean demonstrateRenewal,
            String renewalPlanInput) {
        System.out.println("\n--- " + caseTitle + " ---");
        try {
            // Parse and validate plan name
            SubscriptionPlan plan = SubscriptionPlan.fromString(planInput);
            // Create subscription and evaluate against currentDate
            Subscription subscription = new Subscription(customerId, customerName, startDate, plan);
            SubscriptionReport report = evaluateSubscription(subscription, currentDate);
            // Print structured report
            printReport(report);

            // Optionally demonstrate renewal billing period calculation
            if (demonstrateRenewal) {
                SubscriptionPlan renewalPlan = SubscriptionPlan.fromString(renewalPlanInput);
                Subscription renewed = renewSubscription(subscription, renewalPlan, currentDate);
                System.out.println("-> Renewal Processed on " + currentDate.format(DISPLAY_DATE_FORMAT)
                        + " (" + renewalPlan + ")");
                System.out.println("   New Term Start : " + renewed.getStartDate().format(DISPLAY_DATE_FORMAT));
                System.out.println("   New Term Expiry: " + renewed.getExpiryDate().format(DISPLAY_DATE_FORMAT));
            }
        } catch (IllegalArgumentException ex) {
            // Gracefully report invalid inputs
            System.out.println("[VALIDATION ERROR] " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Sample Input from Problem Specification:
        // CUST101, Aman Verma, Start: 2026-11-28, Plan: MONTHLY, Current: 2026-12-02
        System.out.println(">>> SAMPLE INPUT DEMONSTRATION <<<");
        runTestCase(
                "Sample Case: Active Monthly Subscription + Early Renewal",
                "CUST101",
                "Aman Verma",
                LocalDate.of(2026, 11, 28),
                "MONTHLY",
                LocalDate.of(2026, 12, 2),
                true,
                "MONTHLY");

        System.out.println("\n>>> TEST SUITE (ALL 6 TEST CASES) <<<");

        // Test Case 1: Normal Active Subscription (Quarterly plan with plenty of remaining days)
        runTestCase(
                "Test Case 1: Active Quarterly Subscription",
                "CUST201",
                "Priya Nair",
                LocalDate.of(2026, 10, 15),
                "QUARTERLY",
                LocalDate.of(2026, 12, 2),
                false,
                null);

        // Test Case 2: Expiring Soon (within 7 days remaining, e.g., 5 days left)
        runTestCase(
                "Test Case 2: Expiring Soon (5 Days Remaining)",
                "CUST202",
                "Rohan Mehta",
                LocalDate.of(2026, 11, 7),
                "MONTHLY",
                LocalDate.of(2026, 12, 2),
                true,
                "MONTHLY");

        // Test Case 3: Boundary - Expires Today (0 days remaining, still valid & EXPIRING SOON)
        runTestCase(
                "Test Case 3: Boundary - Expires Today (0 Days Remaining)",
                "CUST203",
                "Neha Kapoor",
                LocalDate.of(2026, 11, 2),
                "MONTHLY",
                LocalDate.of(2026, 12, 2),
                true,
                "QUARTERLY");

        // Test Case 4: Expired Subscription + Renewal starts on renewalDate
        runTestCase(
                "Test Case 4: Expired Subscription & Late Renewal",
                "CUST204",
                "Vikram Singh",
                LocalDate.of(2026, 8, 1),
                "QUARTERLY",
                LocalDate.of(2026, 12, 2),
                true,
                "YEARLY");

        // Test Case 5: Calendar Month-End & Leap Year Handling (Jan 31 + 1 month -> Feb 28; Leap Day + 1 year -> Feb 28)
        runTestCase(
                "Test Case 5a: Month-End Calendar Addition (Jan 31 + 1 Month)",
                "CUST205",
                "Ananya Sharma",
                LocalDate.of(2026, 1, 31),
                "MONTHLY",
                LocalDate.of(2026, 2, 25),
                false,
                null);
        runTestCase(
                "Test Case 5b: Leap Year Yearly Plan (29 Feb 2024 + 1 Year)",
                "CUST206",
                "Kabir Das",
                LocalDate.of(2024, 2, 29),
                "YEARLY",
                LocalDate.of(2025, 2, 20),
                false,
                null);

        // Test Case 6: Invalid Inputs (Future start date and unknown plan type)
        runTestCase(
                "Test Case 6a: Invalid Future Start Date (Start > Current)",
                "CUST207",
                "Sonia Gill",
                LocalDate.of(2026, 12, 15),
                "MONTHLY",
                LocalDate.of(2026, 12, 2),
                false,
                null);
        runTestCase(
                "Test Case 6b: Invalid Subscription Plan Name",
                "CUST208",
                "Arjun Rao",
                LocalDate.of(2026, 11, 1),
                "WEEKLY",
                LocalDate.of(2026, 12, 2),
                false,
                null);
    }
}
