package FunctionalInterfaces.CodingChallenges;

/*
Easy Question 1 (Banking): Smart Banking - Transaction Risk Classification

A retail banking platform monitors incoming customer transactions in real time
to classify transaction risk and flag suspicious activity.

Problem Statement:
Build a Java 8 transaction risk classification engine using built-in functional
interfaces (`Predicate`, `Function`, `Consumer`) and the Stream API.
- Validate that each transaction has a unique ID, positive amount (> 0), and
  non-negative account balance (>= 0).
- Flag a transaction as SUSPICIOUS if:
  1. amount > 50,000, OR
  2. amount > 80% of accountBalance, OR
  3. type == DEBIT AND amount > accountBalance
     (CREDIT transactions must never be flagged for insufficient balance).
- Classify risk level as:
  - amount < 10,000 -> LOW
  - 10,000 <= amount <= 50,000 -> MEDIUM
  - amount > 50,000 -> HIGH
- Print suspicious transactions using a Consumer and display a full summary
  report for all processed transactions.

Hint =>
1. Model `Transaction` with `TransactionType` enum (`CREDIT`, `DEBIT`) and
   constructor validation for positive amount and non-negative balance.
2. Enforce unique transaction IDs while registering transactions.
3. Define modular `Predicate<Transaction>` rules and combine them with `.or()`.
4. Define `Function<Transaction, String>` for risk classification.
5. Define `Consumer<Transaction>` to print suspicious transaction alerts and
   process the stream cleanly without manual imperative loops.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Q1_SmartBankingRiskClassification {

    // Enum representing supported banking transaction directions
    enum TransactionType {
        CREDIT,
        DEBIT
    }

    // Immutable data model representing a single bank transaction
    static class Transaction {
        // Unique identifier for the transaction
        private final String transactionId;
        // Name of the account holder initiating or receiving the transaction
        private final String accountHolder;
        // Monetary amount of the transaction (must be strictly positive)
        private final double amount;
        // Transaction direction: CREDIT or DEBIT
        private final TransactionType type;
        // Available balance in the account at the time of evaluation (>= 0)
        private final double accountBalance;

        // Constructor validating all domain invariants before object creation
        public Transaction(String transactionId, String accountHolder, double amount,
                           TransactionType type, double accountBalance) {
            // Ensure transaction ID is non-null and non-blank
            if (transactionId == null || transactionId.trim().isEmpty()) {
                throw new IllegalArgumentException("Transaction ID must not be null or empty.");
            }
            // Ensure account holder name is provided
            if (accountHolder == null || accountHolder.trim().isEmpty()) {
                throw new IllegalArgumentException("Account holder name must not be null or empty.");
            }
            // Ensure transaction amount is strictly greater than zero
            if (amount <= 0) {
                throw new IllegalArgumentException("Transaction amount must be greater than 0: " + amount);
            }
            // Ensure transaction type is specified
            if (type == null) {
                throw new IllegalArgumentException("Transaction type must not be null.");
            }
            // Ensure account balance is non-negative
            if (accountBalance < 0) {
                throw new IllegalArgumentException("Account balance cannot be negative: " + accountBalance);
            }

            // Assign validated fields
            this.transactionId = transactionId.trim();
            this.accountHolder = accountHolder.trim();
            this.amount = amount;
            this.type = type;
            this.accountBalance = accountBalance;
        }

        // Getter for transaction ID
        public String getTransactionId() {
            return transactionId;
        }

        // Getter for account holder name
        public String getAccountHolder() {
            return accountHolder;
        }

        // Getter for transaction amount
        public double getAmount() {
            return amount;
        }

        // Getter for transaction type
        public TransactionType getType() {
            return type;
        }

        // Getter for account balance
        public double getAccountBalance() {
            return accountBalance;
        }
    }

    // Helper method to register a transaction only if its ID has not been used yet
    private static void addUniqueTransaction(List<Transaction> transactions,
                                             Set<String> seenIds,
                                             Transaction tx) {
        // Reject duplicate transaction IDs to preserve uniqueness invariant
        if (!seenIds.add(tx.getTransactionId())) {
            throw new IllegalArgumentException("Duplicate transaction ID detected: " + tx.getTransactionId());
        }
        // Add the validated unique transaction to the list
        transactions.add(tx);
    }

    public static void main(String[] args) {
        // Predicate 1: Flags transactions exceeding the 50,000 high-value threshold
        Predicate<Transaction> isHighValue = tx -> tx.getAmount() > 50_000.0;

        // Predicate 2: Flags transactions exceeding 80% of the current account balance
        Predicate<Transaction> exceedsEightyPercentBalance =
                tx -> tx.getAmount() > 0.80 * tx.getAccountBalance();

        // Predicate 3: Flags DEBIT transactions exceeding the available balance (CREDIT excluded)
        Predicate<Transaction> isInsufficientBalanceDebit =
                tx -> tx.getType() == TransactionType.DEBIT && tx.getAmount() > tx.getAccountBalance();

        // Combined suspicious predicate using functional OR composition
        Predicate<Transaction> isSuspicious = isHighValue
                .or(exceedsEightyPercentBalance)
                .or(isInsufficientBalanceDebit);

        // Function classifying risk level based on transaction amount brackets
        Function<Transaction, String> classifyRiskLevel = tx -> {
            // High risk for amounts strictly greater than 50,000
            if (tx.getAmount() > 50_000.0) {
                return "HIGH";
            }
            // Medium risk for amounts between 10,000 and 50,000 inclusive
            if (tx.getAmount() >= 10_000.0) {
                return "MEDIUM";
            }
            // Low risk for amounts strictly below 10,000
            return "LOW";
        };

        // Function describing the exact reason(s) a transaction was flagged as suspicious
        Function<Transaction, String> explainSuspicion = tx -> {
            // Collect all triggered suspicious conditions for clear audit reporting
            List<String> reasons = new ArrayList<>();
            if (isHighValue.test(tx)) {
                reasons.add("Amount > 50,000");
            }
            if (exceedsEightyPercentBalance.test(tx)) {
                reasons.add("Amount > 80% of Balance");
            }
            if (isInsufficientBalanceDebit.test(tx)) {
                reasons.add("DEBIT Exceeds Balance");
            }
            return reasons.isEmpty() ? "None" : String.join(", ", reasons);
        };

        // Consumer printing formatted alert details for every suspicious transaction
        Consumer<Transaction> printSuspiciousAlert = tx -> System.out.printf(
                "[ALERT] %s | Holder: %-12s | Type: %-6s | Amount: %10.2f | Balance: %10.2f | Risk: %-6s | Reason: %s%n",
                tx.getTransactionId(),
                tx.getAccountHolder(),
                tx.getType(),
                tx.getAmount(),
                tx.getAccountBalance(),
                classifyRiskLevel.apply(tx),
                explainSuspicion.apply(tx)
        );

        // Consumer printing the status line for every processed transaction
        Consumer<Transaction> printTransactionSummary = tx -> System.out.printf(
                "%-5s | %-12s | %-6s | Amount: %10.2f | Balance: %10.2f | Risk: %-6s | Status: %s%n",
                tx.getTransactionId(),
                tx.getAccountHolder(),
                tx.getType(),
                tx.getAmount(),
                tx.getAccountBalance(),
                classifyRiskLevel.apply(tx),
                isSuspicious.test(tx) ? "SUSPICIOUS" : "NORMAL"
        );

        // Initialize storage for unique, validated transactions
        List<Transaction> transactions = new ArrayList<>();
        Set<String> seenIds = new HashSet<>();

        // Register 12 realistic banking transactions covering all risk and suspicion rules
        addUniqueTransaction(transactions, seenIds, new Transaction("T101", "Aarav", 4500.0, TransactionType.DEBIT, 25000.0));
        addUniqueTransaction(transactions, seenIds, new Transaction("T102", "Rahul", 65000.0, TransactionType.DEBIT, 120000.0));
        addUniqueTransaction(transactions, seenIds, new Transaction("T103", "Meera", 18000.0, TransactionType.DEBIT, 20000.0));
        addUniqueTransaction(transactions, seenIds, new Transaction("T104", "Vikram", 30000.0, TransactionType.DEBIT, 22000.0));
        addUniqueTransaction(transactions, seenIds, new Transaction("T105", "Priya", 12000.0, TransactionType.CREDIT, 45000.0));
        addUniqueTransaction(transactions, seenIds, new Transaction("T106", "Neha", 8500.0, TransactionType.CREDIT, 15000.0));
        addUniqueTransaction(transactions, seenIds, new Transaction("T107", "Rohan", 52000.0, TransactionType.CREDIT, 200000.0));
        addUniqueTransaction(transactions, seenIds, new Transaction("T108", "Ananya", 9500.0, TransactionType.DEBIT, 8000.0));
        addUniqueTransaction(transactions, seenIds, new Transaction("T109", "Kabir", 50000.0, TransactionType.DEBIT, 100000.0));
        addUniqueTransaction(transactions, seenIds, new Transaction("T110", "Diya", 10000.0, TransactionType.CREDIT, 30000.0));
        addUniqueTransaction(transactions, seenIds, new Transaction("T111", "Siddharth", 2500.0, TransactionType.CREDIT, 4000.0));
        addUniqueTransaction(transactions, seenIds, new Transaction("T112", "Ishita", 42000.0, TransactionType.DEBIT, 50000.0));

        // Demonstrate validation handling for duplicate transaction IDs and invalid inputs
        System.out.println("=== Validation Checks ===");
        try {
            // Attempt to add a duplicate ID to verify uniqueness enforcement
            addUniqueTransaction(transactions, seenIds, new Transaction("T102", "Duplicate", 1000.0, TransactionType.CREDIT, 5000.0));
        } catch (IllegalArgumentException ex) {
            // Report caught duplicate ID error cleanly
            System.out.println("Validation caught: " + ex.getMessage());
        }
        try {
            // Attempt to create a transaction with a non-positive amount
            new Transaction("T113", "InvalidAmt", -500.0, TransactionType.DEBIT, 5000.0);
        } catch (IllegalArgumentException ex) {
            // Report caught invalid amount error cleanly
            System.out.println("Validation caught: " + ex.getMessage());
        }
        try {
            // Attempt to create a transaction with a negative balance
            new Transaction("T114", "InvalidBal", 500.0, TransactionType.CREDIT, -100.0);
        } catch (IllegalArgumentException ex) {
            // Report caught negative balance error cleanly
            System.out.println("Validation caught: " + ex.getMessage());
        }

        // Print complete classification report for all valid processed transactions
        System.out.println("\n=== All Processed Transactions ===");
        transactions.stream().forEach(printTransactionSummary);

        // Filter and print only suspicious transactions using the suspicious Consumer
        System.out.println("\n=== Suspicious Transaction Alerts ===");
        transactions.stream()
                .filter(isSuspicious)
                .forEach(printSuspiciousAlert);

        // Compute and display summary counts using Stream API
        long suspiciousCount = transactions.stream().filter(isSuspicious).count();
        long normalCount = transactions.size() - suspiciousCount;
        System.out.printf("%nSummary: Total=%d | Normal=%d | Suspicious=%d%n",
                transactions.size(), normalCount, suspiciousCount);
    }
}
