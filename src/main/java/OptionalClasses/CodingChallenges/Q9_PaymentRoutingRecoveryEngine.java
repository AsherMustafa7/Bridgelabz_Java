package OptionalClasses.CodingChallenges;

/*
Question 9 (Hard) - Banking & FinTech: Intelligent Payment Routing and Recovery Engine
Problem Statement:
Build an immutable, fault-tolerant payment routing and recovery engine with five stages:
1. Lazily resolve a valid payment instrument in priority order (primary -> secondary -> wallet) using Optional.
2. Validate instruments with Optional.filter() for verification, non-expiration, sufficient balance, and optional transaction limits.
3. Select the best compatible ACTIVE payment provider within transaction limits, ranked by descending success rate.
4. Process payments with provider failover, duplicate transaction prevention, and zero mutation of original records.
5. Produce a comprehensive payment routing and recovery summary using Java Stream API and Collectors.

Hint =>
1. Make PaymentInstrument, Customer, PaymentProvider, PaymentRequest, and PaymentReceipt immutable classes.
2. Implement PaymentInstrumentResolver using flatMap/filter and Java 8 lazy orElseGet() fallback across primary, secondary, and wallet.
3. Implement findBestProvider() and sorted provider failover list filtering by active status, supported type, and transaction limit.
4. Track processed transaction IDs in PaymentProcessor so no transaction is processed twice, and never mutate original customer balances.
5. Aggregate totals, fallback usage, BigDecimal transaction volume, and provider-wise success stats using Stream Collectors.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.stream.Collectors;

public class Q9_PaymentRoutingRecoveryEngine {

    // Immutable PaymentInstrument representing a card or wallet
    public static final class PaymentInstrument {
        private final String id;
        private final String type;
        private final BigDecimal balance;
        private final LocalDate expiryDate;
        private final boolean verified;
        private final OptionalDouble transactionLimit;

        // Constructor validates fields and creates an immutable instrument
        public PaymentInstrument(String id, String type, BigDecimal balance, LocalDate expiryDate,
                                 boolean verified, OptionalDouble transactionLimit) {
            if (id == null || id.trim().isEmpty()) {
                throw new IllegalArgumentException("Instrument ID must not be empty.");
            }
            if (!"CARD".equalsIgnoreCase(type) && !"WALLET".equalsIgnoreCase(type)) {
                throw new IllegalArgumentException("Instrument type must be CARD or WALLET.");
            }
            this.id = id;
            this.type = type.toUpperCase();
            this.balance = Objects.requireNonNull(balance, "Balance must not be null.");
            if (this.balance.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Balance cannot be negative.");
            }
            this.expiryDate = Objects.requireNonNull(expiryDate, "Expiry date must not be null.");
            this.verified = verified;
            this.transactionLimit = Objects.requireNonNull(transactionLimit, "Transaction limit OptionalDouble must not be null.");
            if (this.transactionLimit.isPresent() && this.transactionLimit.getAsDouble() <= 0) {
                throw new IllegalArgumentException("Transaction limit must be positive when present.");
            }
        }

        // Getter for instrument ID
        public String getId() {
            return id;
        }

        // Getter for instrument type (CARD or WALLET)
        public String getType() {
            return type;
        }

        // Getter for available balance
        public BigDecimal getBalance() {
            return balance;
        }

        // Getter for expiry date
        public LocalDate getExpiryDate() {
            return expiryDate;
        }

        // Indicates whether instrument KYC/verification is complete
        public boolean isVerified() {
            return verified;
        }

        // Getter for optional per-transaction spending limit
        public OptionalDouble getTransactionLimit() {
            return transactionLimit;
        }
    }

    // Immutable Customer entity holding optional primary, secondary, and wallet instruments
    public static final class Customer {
        private final String id;
        private final String name;
        private final Optional<PaymentInstrument> primary;
        private final Optional<PaymentInstrument> secondary;
        private final Optional<PaymentInstrument> wallet;

        // Constructor stores immutable customer data and Optional payment instruments
        public Customer(String id, String name, Optional<PaymentInstrument> primary,
                        Optional<PaymentInstrument> secondary, Optional<PaymentInstrument> wallet) {
            this.id = Objects.requireNonNull(id, "Customer ID must not be null.");
            this.name = Objects.requireNonNull(name, "Customer name must not be null.");
            this.primary = Objects.requireNonNull(primary, "Primary Optional must not be null.");
            this.secondary = Objects.requireNonNull(secondary, "Secondary Optional must not be null.");
            this.wallet = Objects.requireNonNull(wallet, "Wallet Optional must not be null.");
        }

        // Getter for customer ID
        public String getId() {
            return id;
        }

        // Getter for customer name
        public String getName() {
            return name;
        }

        // Getter for optional primary instrument
        public Optional<PaymentInstrument> getPrimary() {
            return primary;
        }

        // Getter for optional secondary instrument
        public Optional<PaymentInstrument> getSecondary() {
            return secondary;
        }

        // Getter for optional wallet instrument
        public Optional<PaymentInstrument> getWallet() {
            return wallet;
        }
    }

    // Immutable PaymentProvider representing a payment gateway
    public static final class PaymentProvider {
        private final String id;
        private final String name;
        private final Set<String> supportedTypes;
        private final BigDecimal transactionLimit;
        private final boolean active;
        private final double successRate;

        // Constructor defensively copies supported types and validates success rate
        public PaymentProvider(String id, String name, Set<String> supportedTypes,
                               BigDecimal transactionLimit, boolean active, double successRate) {
            if (successRate < 0.0 || successRate > 100.0) {
                throw new IllegalArgumentException("Success rate must be between 0 and 100.");
            }
            this.id = Objects.requireNonNull(id, "Provider ID must not be null.");
            this.name = Objects.requireNonNull(name, "Provider name must not be null.");
            Set<String> normalized = new HashSet<>();
            for (String type : Objects.requireNonNull(supportedTypes, "Supported types must not be null.")) {
                normalized.add(type.toUpperCase());
            }
            this.supportedTypes = Collections.unmodifiableSet(normalized);
            this.transactionLimit = Objects.requireNonNull(transactionLimit, "Transaction limit must not be null.");
            this.active = active;
            this.successRate = successRate;
        }

        // Getter for provider ID
        public String getId() {
            return id;
        }

        // Getter for provider name
        public String getName() {
            return name;
        }

        // Getter for unmodifiable set of supported instrument types
        public Set<String> getSupportedTypes() {
            return supportedTypes;
        }

        // Getter for provider single-transaction limit
        public BigDecimal getTransactionLimit() {
            return transactionLimit;
        }

        // Indicates whether provider is currently operational
        public boolean isActive() {
            return active;
        }

        // Getter for historical provider success rate percentage
        public double getSuccessRate() {
            return successRate;
        }
    }

    // Immutable PaymentRequest representing an incoming payment transaction
    public static final class PaymentRequest {
        private final String txId;
        private final String customerId;
        private final BigDecimal amount;

        // Constructor initializes immutable transaction request
        public PaymentRequest(String txId, String customerId, BigDecimal amount) {
            this.txId = Objects.requireNonNull(txId, "Transaction ID must not be null.");
            this.customerId = Objects.requireNonNull(customerId, "Customer ID must not be null.");
            this.amount = Objects.requireNonNull(amount, "Amount must not be null.");
        }

        // Getter for transaction ID
        public String getTxId() {
            return txId;
        }

        // Getter for customer ID
        public String getCustomerId() {
            return customerId;
        }

        // Getter for requested payment amount
        public BigDecimal getAmount() {
            return amount;
        }
    }

    // Immutable PaymentReceipt recording the final routing result of a transaction
    public static final class PaymentReceipt {
        private final String txId;
        private final String customerName;
        private final String instrumentId;
        private final String recoveryType;
        private final String providerName;
        private final BigDecimal amount;
        private final String status;
        private final String failureReason;

        // Constructor initializes all receipt fields
        public PaymentReceipt(String txId, String customerName, String instrumentId, String recoveryType,
                              String providerName, BigDecimal amount, String status, String failureReason) {
            this.txId = txId;
            this.customerName = customerName;
            this.instrumentId = instrumentId;
            this.recoveryType = recoveryType;
            this.providerName = providerName;
            this.amount = amount;
            this.status = status;
            this.failureReason = failureReason;
        }

        // Getter for transaction ID
        public String getTxId() {
            return txId;
        }

        // Getter for customer name
        public String getCustomerName() {
            return customerName;
        }

        // Getter for chosen instrument ID (or NONE)
        public String getInstrumentId() {
            return instrumentId;
        }

        // Getter for recovery mode (PRIMARY, SECONDARY_FALLBACK, WALLET_FALLBACK, NONE)
        public String getRecoveryType() {
            return recoveryType;
        }

        // Getter for payment provider name (or NONE)
        public String getProviderName() {
            return providerName;
        }

        // Getter for transaction amount
        public BigDecimal getAmount() {
            return amount;
        }

        // Getter for final status (SUCCESS or FAILED)
        public String getStatus() {
            return status;
        }

        // Getter for failure reason (or NONE when successful)
        public String getFailureReason() {
            return failureReason;
        }
    }

    // Internal immutable pair associating a resolved instrument with its recovery tier
    private static final class ResolvedInstrument {
        private final PaymentInstrument instrument;
        private final String recoveryType;

        private ResolvedInstrument(PaymentInstrument instrument, String recoveryType) {
            this.instrument = instrument;
            this.recoveryType = recoveryType;
        }

        private PaymentInstrument getInstrument() {
            return instrument;
        }

        private String getRecoveryType() {
            return recoveryType;
        }
    }

    // Stage 1 & Stage 2: Resolves and validates instruments lazily (primary -> secondary -> wallet)
    public static class PaymentInstrumentResolver {
        private final LocalDate processingDate;

        // Constructor fixes the reference date for expiry checks
        public PaymentInstrumentResolver(LocalDate processingDate) {
            this.processingDate = Objects.requireNonNull(processingDate, "Processing date must not be null.");
        }

        // Stage 2: Validates an Optional<PaymentInstrument> via Optional.filter()
        private Optional<PaymentInstrument> validateInstrument(Optional<PaymentInstrument> candidate, BigDecimal amount) {
            return candidate
                    .filter(PaymentInstrument::isVerified)
                    .filter(inst -> !inst.getExpiryDate().isBefore(processingDate))
                    .filter(inst -> inst.getBalance().compareTo(amount) >= 0)
                    .filter(inst -> !inst.getTransactionLimit().isPresent()
                            || amount.compareTo(BigDecimal.valueOf(inst.getTransactionLimit().getAsDouble())) <= 0);
        }

        // Stage 1: Public API returning Optional<PaymentInstrument> via lazy fallback chain
        public Optional<PaymentInstrument> resolveInstrument(Customer customer, BigDecimal amount) {
            return resolveWithRecoveryTier(customer, amount).map(ResolvedInstrument::getInstrument);
        }

        // Resolves valid instrument along with whether primary, secondary, or wallet was selected
        private Optional<ResolvedInstrument> resolveWithRecoveryTier(Customer customer, BigDecimal amount) {
            // Try primary instrument first
            Optional<ResolvedInstrument> primaryMatch = Optional.ofNullable(customer)
                    .flatMap(c -> validateInstrument(c.getPrimary(), amount))
                    .map(inst -> new ResolvedInstrument(inst, "PRIMARY"));

            // Lazily fall back to secondary, and only then to wallet via Java 8 orElseGet()
            return primaryMatch
                    .map(Optional::of)
                    .orElseGet(() -> Optional.ofNullable(customer)
                            .flatMap(c -> validateInstrument(c.getSecondary(), amount))
                            .map(inst -> new ResolvedInstrument(inst, "SECONDARY_FALLBACK"))
                            .map(Optional::of)
                            .orElseGet(() -> Optional.ofNullable(customer)
                                    .flatMap(c -> validateInstrument(c.getWallet(), amount))
                                    .map(inst -> new ResolvedInstrument(inst, "WALLET_FALLBACK"))));
        }
    }

    // Stage 3 & Stage 4: Provider routing, failover execution, and duplicate protection
    public static class PaymentProcessor {
        private final Map<String, Customer> customerMap;
        private final List<PaymentProvider> providers;
        private final PaymentInstrumentResolver instrumentResolver;
        private final Set<String> processedTransactionIds = new HashSet<>();
        private final Set<String> simulatedFailingProviderIds;

        // Constructor initializes immutable customer and provider catalogs
        public PaymentProcessor(List<Customer> customers, List<PaymentProvider> providers,
                                LocalDate processingDate, Set<String> simulatedFailingProviderIds) {
            Map<String, Customer> map = new HashMap<>();
            for (Customer customer : customers) {
                map.put(customer.getId(), customer);
            }
            this.customerMap = Collections.unmodifiableMap(map);
            this.providers = Collections.unmodifiableList(new ArrayList<>(providers));
            this.instrumentResolver = new PaymentInstrumentResolver(processingDate);
            this.simulatedFailingProviderIds = simulatedFailingProviderIds == null
                    ? Collections.<String>emptySet()
                    : Collections.unmodifiableSet(new HashSet<>(simulatedFailingProviderIds));
        }

        // Stage 3: Finds all eligible ACTIVE providers supporting the instrument type and amount, sorted by successRate desc
        public List<PaymentProvider> findEligibleProviders(PaymentInstrument instrument, BigDecimal amount) {
            return providers.stream()
                    .filter(PaymentProvider::isActive)
                    .filter(p -> p.getSupportedTypes().contains(instrument.getType()))
                    .filter(p -> p.getTransactionLimit().compareTo(amount) >= 0)
                    .sorted(Comparator.comparingDouble(PaymentProvider::getSuccessRate).reversed())
                    .collect(Collectors.toList());
        }

        // Stage 3: Returns the single best payment provider wrapped in Optional
        public Optional<PaymentProvider> findBestProvider(PaymentInstrument instrument, BigDecimal amount) {
            return findEligibleProviders(instrument, amount).stream().findFirst();
        }

        // Simulates gateway authorization; returns false if provider is experiencing transient outage
        private boolean executeWithProvider(PaymentProvider provider, PaymentInstrument instrument, BigDecimal amount) {
            return !simulatedFailingProviderIds.contains(provider.getId())
                    && provider.isActive()
                    && instrument.isVerified()
                    && amount.compareTo(BigDecimal.ZERO) > 0;
        }

        // Stage 4: Processes a payment request without mutating original records and returns Optional<PaymentReceipt>
        public Optional<PaymentReceipt> processPayment(PaymentRequest request) {
            if (request == null) {
                return Optional.empty();
            }

            // Reject duplicate transaction IDs to enforce idempotency
            if (processedTransactionIds.contains(request.getTxId())) {
                return Optional.of(new PaymentReceipt(
                        request.getTxId(), "UNKNOWN", "NONE", "NONE", "NONE",
                        request.getAmount(), "FAILED", "Duplicate transaction ID rejected."
                ));
            }

            // Reject non-positive amounts
            if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
                processedTransactionIds.add(request.getTxId());
                return Optional.of(new PaymentReceipt(
                        request.getTxId(), "UNKNOWN", "NONE", "NONE", "NONE",
                        request.getAmount(), "FAILED", "Transaction amount must be positive."
                ));
            }

            // Look up customer safely using Optional
            Optional<Customer> customerOpt = Optional.ofNullable(customerMap.get(request.getCustomerId()));
            if (!customerOpt.isPresent()) {
                processedTransactionIds.add(request.getTxId());
                return Optional.of(new PaymentReceipt(
                        request.getTxId(), "UNKNOWN", "NONE", "NONE", "NONE",
                        request.getAmount(), "FAILED", "Customer ID not found: " + request.getCustomerId()
                ));
            }

            Customer customer = customerOpt.orElseThrow(IllegalStateException::new);
            processedTransactionIds.add(request.getTxId());

            // Stage 1 & 2: Lazily resolve a valid payment instrument
            Optional<ResolvedInstrument> resolvedOpt = instrumentResolver.resolveWithRecoveryTier(customer, request.getAmount());
            if (!resolvedOpt.isPresent()) {
                return Optional.of(new PaymentReceipt(
                        request.getTxId(), customer.getName(), "NONE", "NONE", "NONE",
                        request.getAmount(), "FAILED", "No valid, verified, unexpired instrument with sufficient balance."
                ));
            }

            ResolvedInstrument resolved = resolvedOpt.orElseThrow(IllegalStateException::new);
            PaymentInstrument instrument = resolved.getInstrument();

            // Stage 3: Retrieve eligible providers ranked by descending success rate
            List<PaymentProvider> eligibleProviders = findEligibleProviders(instrument, request.getAmount());
            if (eligibleProviders.isEmpty()) {
                return Optional.of(new PaymentReceipt(
                        request.getTxId(), customer.getName(), instrument.getId(), resolved.getRecoveryType(), "NONE",
                        request.getAmount(), "FAILED", "No active payment provider supports this instrument and amount."
                ));
            }

            // Stage 4: Attempt providers in priority order with automatic failover
            for (PaymentProvider provider : eligibleProviders) {
                if (executeWithProvider(provider, instrument, request.getAmount())) {
                    return Optional.of(new PaymentReceipt(
                            request.getTxId(),
                            customer.getName(),
                            instrument.getId(),
                            resolved.getRecoveryType(),
                            provider.getName(),
                            request.getAmount(),
                            "SUCCESS",
                            "NONE"
                    ));
                }
            }

            // All eligible providers failed during authorization
            return Optional.of(new PaymentReceipt(
                    request.getTxId(), customer.getName(), instrument.getId(), resolved.getRecoveryType(), "NONE",
                    request.getAmount(), "FAILED", "All eligible payment providers failed during processing."
            ));
        }
    }

    // Stage 5: Generates routing details and aggregated recovery analytics using Stream API & Collectors
    private static void printReportAndSummary(List<PaymentReceipt> receipts) {
        System.out.println("========== PAYMENT ROUTING REPORT ==========");
        for (PaymentReceipt receipt : receipts) {
            System.out.printf(
                    "TxID: %s | Customer: %-6s | Amount: %8s | Instrument: %-9s | Recovery: %-18s | Provider: %-10s | Status: %-7s%s%n",
                    receipt.getTxId(),
                    receipt.getCustomerName(),
                    receipt.getAmount().toPlainString(),
                    receipt.getInstrumentId(),
                    receipt.getRecoveryType(),
                    receipt.getProviderName(),
                    receipt.getStatus(),
                    "FAILED".equals(receipt.getStatus()) ? " | Reason: " + receipt.getFailureReason() : ""
            );
        }

        // Compute aggregate counts via Stream API
        long totalTransactions = receipts.size();
        long successfulTransactions = receipts.stream()
                .filter(r -> "SUCCESS".equals(r.getStatus()))
                .count();
        long failedTransactions = receipts.stream()
                .filter(r -> "FAILED".equals(r.getStatus()))
                .count();
        long fallbackUsageCount = receipts.stream()
                .filter(r -> "SUCCESS".equals(r.getStatus()))
                .filter(r -> !"PRIMARY".equals(r.getRecoveryType()) && !"NONE".equals(r.getRecoveryType()))
                .count();

        // Compute total successful transaction value using BigDecimal reduction
        BigDecimal totalSuccessfulValue = receipts.stream()
                .filter(r -> "SUCCESS".equals(r.getStatus()))
                .map(PaymentReceipt::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Compute provider-wise success counts and share among routed transactions
        Map<String, Long> providerSuccessCounts = receipts.stream()
                .filter(r -> "SUCCESS".equals(r.getStatus()))
                .collect(Collectors.groupingBy(PaymentReceipt::getProviderName, Collectors.counting()));

        System.out.println();
        System.out.println("========== SUMMARY ==========");
        System.out.println("Total Transactions        : " + totalTransactions);
        System.out.println("Successful Transactions   : " + successfulTransactions);
        System.out.println("Failed Transactions       : " + failedTransactions);
        System.out.println("Fallback Instrument Usage : " + fallbackUsageCount);
        System.out.println("Total Transaction Value   : " + totalSuccessfulValue.toPlainString());
        System.out.println("Provider-Wise Performance :");
        if (providerSuccessCounts.isEmpty()) {
            System.out.println("  No successful provider transactions recorded.");
        } else {
            providerSuccessCounts.forEach((provider, count) -> {
                double sharePercent = successfulTransactions == 0
                        ? 0.0
                        : (count * 100.0) / successfulTransactions;
                System.out.printf("  - %-12s : %d successful (%.1f%% of successful volume)%n",
                        provider, count, sharePercent);
            });
        }
        System.out.println("=============================");
    }

    // Entry point executing all sample transactions and printing routing & recovery summary
    public static void main(String[] args) {
        LocalDate processingDate = LocalDate.of(2026, 10, 19);

        // Build sample payment instruments for C101 (Rahul)
        PaymentInstrument card101 = new PaymentInstrument(
                "Card101", "CARD", new BigDecimal("50000"), LocalDate.of(2025, 1, 31),
                true, OptionalDouble.of(50000.0));
        PaymentInstrument card102 = new PaymentInstrument(
                "Card102", "CARD", new BigDecimal("50000"), LocalDate.of(2028, 12, 31),
                true, OptionalDouble.of(40000.0));
        PaymentInstrument wallet101 = new PaymentInstrument(
                "Wallet101", "WALLET", new BigDecimal("10000"), LocalDate.of(2030, 12, 31),
                true, OptionalDouble.empty());

        // Build sample payment instruments for C102 (Priya)
        PaymentInstrument card201 = new PaymentInstrument(
                "Card201", "CARD", new BigDecimal("2000"), LocalDate.of(2028, 6, 30),
                true, OptionalDouble.of(25000.0));
        PaymentInstrument wallet201 = new PaymentInstrument(
                "Wallet201", "WALLET", new BigDecimal("10000"), LocalDate.of(2030, 12, 31),
                true, OptionalDouble.of(10000.0));

        // Build immutable customer records
        List<Customer> customers = Arrays.asList(
                new Customer("C101", "Rahul", Optional.of(card101), Optional.of(card102), Optional.of(wallet101)),
                new Customer("C102", "Priya", Optional.of(card201), Optional.empty(), Optional.of(wallet201)),
                new Customer("C103", "Arjun", Optional.empty(), Optional.empty(), Optional.empty())
        );

        // Build payment providers
        Set<String> allTypes = new HashSet<>(Arrays.asList("CARD", "WALLET"));
        List<PaymentProvider> providers = Arrays.asList(
                new PaymentProvider("PG101", "PayFast", allTypes, new BigDecimal("20000"), true, 95.0),
                new PaymentProvider("PG102", "SecurePay", allTypes, new BigDecimal("10000"), true, 98.0),
                new PaymentProvider("PG103", "QuickMoney", allTypes, new BigDecimal("50000"), false, 99.0)
        );

        // Build sample payment requests
        List<PaymentRequest> requests = Arrays.asList(
                new PaymentRequest("T101", "C101", new BigDecimal("15000")),
                new PaymentRequest("T102", "C102", new BigDecimal("5000")),
                new PaymentRequest("T103", "C103", new BigDecimal("2000"))
        );

        // Process requests through PaymentProcessor
        PaymentProcessor processor = new PaymentProcessor(customers, providers, processingDate, Collections.<String>emptySet());
        List<PaymentReceipt> receipts = new ArrayList<>();
        for (PaymentRequest request : requests) {
            processor.processPayment(request).ifPresent(receipts::add);
        }

        // Print routing details and aggregated recovery analytics
        printReportAndSummary(receipts);
    }
}
