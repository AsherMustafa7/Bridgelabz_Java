package DateAndTime.CodingChallenges;

/*
Problem 9 (Hard): Global Banking Transaction Audit & Time Zone Management
Concepts: Instant, ZonedDateTime, ZoneId, ZoneOffset, Duration, Comparator, Collections

Write a Java program using the Java 8 Date & Time API to audit global banking transactions
recorded across multiple international time zones.
- Model each BankTransaction with a unique transactionId, customerId, positive amount (> 0),
  original LocalDateTime, original IANA ZoneId, and normalized UTC Instant.
- Enforce a maximum of 100 transactions per audit batch, unique transaction IDs, positive
  amounts, and valid IANA time zone IDs.
- Sort all transactions chronologically by Instant (tie-breaking by transactionId).
- Display each transaction's original local time and normalized UTC time.
- Detect and report every transaction pair occurring within 5 minutes (<= 300 seconds) of
  each other, and separately highlight pairs occurring at the exact same Instant.
- Convert all transactions to a user-selected target display time zone (e.g., America/New_York).

Hint =>
1. Convert each transaction's (LocalDateTime, ZoneId) into a canonical Instant via ZonedDateTime.toInstant().
2. Track seen transaction IDs in a Set to reject duplicates and enforce the 100-transaction limit.
3. Sort with Collections.sort using Comparator.comparing(BankTransaction::getInstant).thenComparing(BankTransaction::getTransactionId).
4. Compare all pairs (i < j) using Math.abs(Duration.between(a.instant, b.instant).getSeconds()) <= 300.
5. Separately flag pairs where a.instant.equals(b.instant) as exact same-instant collisions.
6. Project every Instant into ZoneOffset.UTC and the selected display ZoneId for the audit report.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.DateTimeException;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class Q9_GlobalBankingTransactionAudit {

    // Maximum allowed transactions in one audit session
    private static final int MAX_TRANSACTIONS = 100;

    // Proximity threshold in seconds (5 minutes = 300 seconds exact)
    private static final long PROXIMITY_THRESHOLD_SECONDS = 5L * 60L;

    // Formatter for displaying date-time with zone abbreviation/offset
    private static final DateTimeFormatter ZONED_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z (xxx)", Locale.ENGLISH);

    // Formatter for displaying canonical UTC timestamps
    private static final DateTimeFormatter UTC_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss 'UTC'", Locale.ENGLISH);

    // Immutable model for an audited global banking transaction
    public static final class BankTransaction {
        private final String transactionId;
        private final String customerId;
        private final double amount;
        private final LocalDateTime localDateTime;
        private final ZoneId originalZone;
        private final Instant instant;

        public BankTransaction(
                String transactionId,
                String customerId,
                double amount,
                LocalDateTime localDateTime,
                ZoneId originalZone) {
            if (transactionId == null || transactionId.trim().isEmpty()) {
                throw new IllegalArgumentException("Transaction ID cannot be null or empty.");
            }
            if (customerId == null || customerId.trim().isEmpty()) {
                throw new IllegalArgumentException("Customer ID cannot be null or empty.");
            }
            // Amount must be strictly positive
            if (amount <= 0.0 || Double.isNaN(amount) || Double.isInfinite(amount)) {
                throw new IllegalArgumentException(
                        "Invalid amount (" + amount + ") for " + transactionId + ": Amount must be > 0.");
            }
            if (localDateTime == null || originalZone == null) {
                throw new IllegalArgumentException("Local date-time and original time zone must not be null.");
            }

            this.transactionId = transactionId.trim();
            this.customerId = customerId.trim();
            this.amount = amount;
            this.localDateTime = localDateTime;
            this.originalZone = originalZone;
            // Convert local timestamp in its origin zone into an exact UTC timeline Instant
            this.instant = ZonedDateTime.of(localDateTime, originalZone).toInstant();
        }

        public String getTransactionId() {
            return transactionId;
        }

        public String getCustomerId() {
            return customerId;
        }

        public double getAmount() {
            return amount;
        }

        public LocalDateTime getLocalDateTime() {
            return localDateTime;
        }

        public ZoneId getOriginalZone() {
            return originalZone;
        }

        public Instant getInstant() {
            return instant;
        }

        // Returns ZonedDateTime in the transaction's original time zone
        public ZonedDateTime getOriginalZonedDateTime() {
            return ZonedDateTime.of(localDateTime, originalZone);
        }

        // Returns ZonedDateTime normalized to UTC
        public ZonedDateTime getUtcDateTime() {
            return instant.atZone(ZoneOffset.UTC);
        }

        // Converts this transaction's Instant into any requested display ZoneId
        public ZonedDateTime toDisplayZone(ZoneId displayZone) {
            return instant.atZone(displayZone);
        }
    }

    // Immutable pair representing two transactions flagged during proximity/same-instant audit
    public static final class TransactionPair {
        private final BankTransaction first;
        private final BankTransaction second;
        private final Duration timeDifference;

        public TransactionPair(BankTransaction first, BankTransaction second, Duration timeDifference) {
            this.first = first;
            this.second = second;
            this.timeDifference = timeDifference;
        }

        public BankTransaction getFirst() {
            return first;
        }

        public BankTransaction getSecond() {
            return second;
        }

        public Duration getTimeDifference() {
            return timeDifference;
        }
    }

    // Audit engine managing transaction ingestion, validation, sorting, and temporal analysis
    public static final class BankAuditEngine {
        private final List<BankTransaction> transactions = new ArrayList<>();
        private final Set<String> seenTransactionIds = new HashSet<>();

        // Parses and validates an IANA ZoneId string
        public static ZoneId parseZone(String zoneStr) {
            if (zoneStr == null || zoneStr.trim().isEmpty()) {
                throw new IllegalArgumentException("Time zone cannot be null or empty.");
            }
            try {
                return ZoneId.of(zoneStr.trim());
            } catch (DateTimeException ex) {
                throw new IllegalArgumentException("Invalid IANA ZoneId: '" + zoneStr + "'.", ex);
            }
        }

        // Validates and adds a transaction to the audit ledger
        public void addTransaction(
                String transactionId,
                String customerId,
                double amount,
                LocalDateTime localDateTime,
                String zoneIdStr) {
            // Enforce maximum 100 transactions limit
            if (transactions.size() >= MAX_TRANSACTIONS) {
                throw new IllegalArgumentException(
                        "Maximum audit capacity reached (" + MAX_TRANSACTIONS + " transactions).");
            }
            // Validate ID format before checking uniqueness
            if (transactionId == null || transactionId.trim().isEmpty()) {
                throw new IllegalArgumentException("Transaction ID cannot be null or empty.");
            }
            String normalizedId = transactionId.trim();
            // Reject duplicate transaction IDs
            if (seenTransactionIds.contains(normalizedId)) {
                throw new IllegalArgumentException("Duplicate transaction ID rejected: '" + normalizedId + "'.");
            }

            // Parse and validate IANA zone
            ZoneId zone = parseZone(zoneIdStr);

            // Construct validated BankTransaction and store it
            BankTransaction txn = new BankTransaction(normalizedId, customerId, amount, localDateTime, zone);
            seenTransactionIds.add(normalizedId);
            transactions.add(txn);
        }

        // Returns a chronologically sorted copy of transactions (by Instant, tie-break by transactionId)
        public List<BankTransaction> getChronologicalTransactions() {
            List<BankTransaction> sorted = new ArrayList<>(transactions);
            Collections.sort(
                    sorted,
                    Comparator.comparing(BankTransaction::getInstant)
                            .thenComparing(BankTransaction::getTransactionId));
            return sorted;
        }

        // Finds all pairs occurring within 5 minutes (<= 300 exact seconds) of each other
        public List<TransactionPair> findPairsWithinFiveMinutes(List<BankTransaction> sortedTxns) {
            List<TransactionPair> closePairs = new ArrayList<>();
            for (int i = 0; i < sortedTxns.size(); i++) {
                BankTransaction a = sortedTxns.get(i);
                for (int j = i + 1; j < sortedTxns.size(); j++) {
                    BankTransaction b = sortedTxns.get(j);
                    // Calculate exact absolute duration between the two UTC Instants
                    Duration diff = Duration.between(a.getInstant(), b.getInstant()).abs();
                    // Use exact seconds <= 300 so 5m 01s is NOT falsely treated as <= 5 minutes
                    if (diff.getSeconds() <= PROXIMITY_THRESHOLD_SECONDS) {
                        closePairs.add(new TransactionPair(a, b, diff));
                    } else {
                        // Since the list is sorted by Instant, further j values will only have larger gaps
                        break;
                    }
                }
            }
            return closePairs;
        }

        // Finds all pairs occurring at the exact same Instant (a.instant.equals(b.instant))
        public List<TransactionPair> findExactSameInstantPairs(List<BankTransaction> sortedTxns) {
            List<TransactionPair> exactPairs = new ArrayList<>();
            for (int i = 0; i < sortedTxns.size(); i++) {
                BankTransaction a = sortedTxns.get(i);
                for (int j = i + 1; j < sortedTxns.size(); j++) {
                    BankTransaction b = sortedTxns.get(j);
                    if (a.getInstant().equals(b.getInstant())) {
                        exactPairs.add(new TransactionPair(a, b, Duration.ZERO));
                    } else {
                        // Sorted order guarantees no subsequent transaction matches a's Instant
                        break;
                    }
                }
            }
            return exactPairs;
        }

        // Formats duration cleanly as "X min Y sec"
        private String formatGap(Duration duration) {
            long minutes = duration.toMinutes();
            long seconds = duration.getSeconds() % 60;
            return minutes + " min " + seconds + " sec";
        }

        // Generates and prints the full Bank Audit Report for the selected display zone
        public void printAuditReport(String displayZoneStr) {
            ZoneId displayZone = parseZone(displayZoneStr);
            List<BankTransaction> sorted = getChronologicalTransactions();
            List<TransactionPair> closePairs = findPairsWithinFiveMinutes(sorted);
            List<TransactionPair> exactPairs = findExactSameInstantPairs(sorted);

            System.out.println("========== BANK AUDIT REPORT ==========");
            System.out.println("Total Transactions Audited : " + sorted.size());
            System.out.println("Selected Display Time Zone : " + displayZone);

            // Section 1: Chronologically sorted transactions with Original Local Time & UTC Time
            System.out.println("\n1. Chronological Transaction Log (Original Local Time & UTC):");
            for (int i = 0; i < sorted.size(); i++) {
                BankTransaction txn = sorted.get(i);
                System.out.printf(
                        Locale.ENGLISH,
                        "  %d. %s | %s | Amount: %.2f%n"
                                + "     Original : %s [%s]%n"
                                + "     UTC Time : %s%n",
                        i + 1,
                        txn.getTransactionId(),
                        txn.getCustomerId(),
                        txn.getAmount(),
                        txn.getOriginalZonedDateTime().format(ZONED_FORMATTER),
                        txn.getOriginalZone(),
                        txn.getUtcDateTime().format(UTC_FORMATTER));
            }

            // Section 2: Transactions occurring within 5 minutes (<= 300 seconds)
            System.out.println("\n2. Transactions Occurring Within 5 Minutes (<= 300 seconds):");
            if (closePairs.isEmpty()) {
                System.out.println("  None detected.");
            } else {
                for (TransactionPair pair : closePairs) {
                    System.out.println("  - " + pair.getFirst().getTransactionId()
                            + " & " + pair.getSecond().getTransactionId()
                            + " | Gap: " + formatGap(pair.getTimeDifference()));
                }
            }

            // Section 3: Exact same-instant transaction collisions
            System.out.println("\n3. Exact Same-Instant Transactions (Simultaneous UTC Timestamp):");
            if (exactPairs.isEmpty()) {
                System.out.println("  None detected.");
            } else {
                for (TransactionPair pair : exactPairs) {
                    System.out.println("  - " + pair.getFirst().getTransactionId()
                            + " & " + pair.getSecond().getTransactionId()
                            + " | Exact UTC Instant: " + pair.getFirst().getUtcDateTime().format(UTC_FORMATTER));
                }
            }

            // Section 4: All transactions converted to the user-selected display time zone
            System.out.println("\n4. Transactions Converted to Display Zone (" + displayZone + "):");
            for (BankTransaction txn : sorted) {
                System.out.printf(
                        Locale.ENGLISH,
                        "  - %s (%s, %.2f) -> %s%n",
                        txn.getTransactionId(),
                        txn.getCustomerId(),
                        txn.getAmount(),
                        txn.toDisplayZone(displayZone).format(ZONED_FORMATTER));
            }
            System.out.println("=======================================");
        }
    }

    public static void main(String[] args) {
        // Sample Input from Problem Specification:
        // TXN101 CUST01 5000 2026-12-02T10:00:00 Asia/Kolkata
        // TXN102 CUST02 7000 2026-12-02T04:35:00 Europe/London
        // TXN103 CUST03 9000 2026-12-02T10:08:00 Asia/Kolkata
        // TXN104 CUST04 3000 2026-12-02T10:05:00 Asia/Kolkata
        // Display Zone: America/New_York
        System.out.println(">>> SAMPLE INPUT AUDIT REPORT <<<");
        BankAuditEngine sampleEngine = new BankAuditEngine();
        sampleEngine.addTransaction("TXN101", "CUST01", 5000.00, LocalDateTime.parse("2026-12-02T10:00:00"), "Asia/Kolkata");
        sampleEngine.addTransaction("TXN102", "CUST02", 7000.00, LocalDateTime.parse("2026-12-02T04:35:00"), "Europe/London");
        sampleEngine.addTransaction("TXN103", "CUST03", 9000.00, LocalDateTime.parse("2026-12-02T10:08:00"), "Asia/Kolkata");
        sampleEngine.addTransaction("TXN104", "CUST04", 3000.00, LocalDateTime.parse("2026-12-02T10:05:00"), "Asia/Kolkata");
        sampleEngine.printAuditReport("America/New_York");

        // Additional Test Cases: Boundary precision & validation rejections
        System.out.println("\n>>> VALIDATION & BOUNDARY TEST CASES <<<");

        // Test Case A: Duplicate Transaction ID rejection
        System.out.println("\n--- Test Case A: Duplicate Transaction ID Rejection ---");
        try {
            sampleEngine.addTransaction("TXN101", "CUST99", 1500.00, LocalDateTime.parse("2026-12-02T11:00:00"), "Asia/Kolkata");
        } catch (IllegalArgumentException ex) {
            System.out.println("[VALIDATION ERROR] " + ex.getMessage());
        }

        // Test Case B: Invalid IANA Time Zone rejection
        System.out.println("\n--- Test Case B: Invalid Time Zone Rejection ---");
        try {
            sampleEngine.addTransaction("TXN105", "CUST05", 2500.00, LocalDateTime.parse("2026-12-02T11:00:00"), "Mars/Olympus");
        } catch (IllegalArgumentException ex) {
            System.out.println("[VALIDATION ERROR] " + ex.getMessage());
        }

        // Test Case C: Non-positive amount rejection
        System.out.println("\n--- Test Case C: Non-Positive Amount Rejection ---");
        try {
            sampleEngine.addTransaction("TXN106", "CUST06", -250.00, LocalDateTime.parse("2026-12-02T11:00:00"), "UTC");
        } catch (IllegalArgumentException ex) {
            System.out.println("[VALIDATION ERROR] " + ex.getMessage());
        }

        // Test Case D: Exact 5-minute (300s) vs 5-minute-1-second (301s) boundary verification
        System.out.println("\n--- Test Case D: Exact 300s vs 301s Proximity Boundary ---");
        BankAuditEngine boundaryEngine = new BankAuditEngine();
        boundaryEngine.addTransaction("B001", "C01", 1000.00, LocalDateTime.parse("2026-12-02T12:00:00"), "UTC");
        boundaryEngine.addTransaction("B002", "C02", 2000.00, LocalDateTime.parse("2026-12-02T12:05:00"), "UTC");
        boundaryEngine.addTransaction("B003", "C03", 3000.00, LocalDateTime.parse("2026-12-02T12:05:01"), "UTC");
        List<BankTransaction> sortedBoundary = boundaryEngine.getChronologicalTransactions();
        List<TransactionPair> boundaryClose = boundaryEngine.findPairsWithinFiveMinutes(sortedBoundary);
        System.out.println("Close pairs (B001-B002 is 300s [IN], B001-B003 is 301s [OUT], B002-B003 is 1s [IN]):");
        for (TransactionPair pair : boundaryClose) {
            System.out.println("  - " + pair.getFirst().getTransactionId() + " & " + pair.getSecond().getTransactionId()
                    + " (" + pair.getTimeDifference().getSeconds() + " sec)");
        }

        // Test Case E: Maximum 100 transactions capacity enforcement
        System.out.println("\n--- Test Case E: Maximum 100 Transactions Limit ---");
        BankAuditEngine capacityEngine = new BankAuditEngine();
        LocalDateTime baseTime = LocalDateTime.of(2026, 12, 2, 0, 0);
        for (int i = 1; i <= MAX_TRANSACTIONS; i++) {
            capacityEngine.addTransaction("CAP" + i, "CUST" + i, 100.0 + i, baseTime.plusMinutes(i * 10L), "UTC");
        }
        System.out.println("Ingested " + capacityEngine.getChronologicalTransactions().size() + " transactions successfully.");
        try {
            capacityEngine.addTransaction("CAP101", "CUST101", 999.0, baseTime.plusHours(20), "UTC");
        } catch (IllegalArgumentException ex) {
            System.out.println("[VALIDATION ERROR] " + ex.getMessage());
        }
    }
}
