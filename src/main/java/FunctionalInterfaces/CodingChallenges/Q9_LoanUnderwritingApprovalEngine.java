package FunctionalInterfaces.CodingChallenges;

/*
Q9 (Hard - FinTech): Multi-Stage Loan Underwriting and Approval Engine
Build a 6-stage composable loan underwriting pipeline using Java 8 functional interfaces and BigDecimal precision:
- Stage 1 (@FunctionalInterface LoanEligibility): Eligible if monthlyIncome >= 25,000, creditScore >= 650,
  employmentDurationMonths >= 12, and previousDefaultCount <= 1. Rejected apps must NOT enter sanctioning.
- Stage 2 (ToDoubleFunction + Predicate): Compute DTI = (existingMonthlyEmi / monthlyIncome) * 100 and flag DTI > 40%.
- Stage 3 (BiFunction<LoanApplication, Double, BigDecimal>): Max sanction multiplier by credit score
  (750+ -> 5x, 700-749 -> 4x, 650-699 -> 3x monthlyIncome), subtract (existingMonthlyEmi * requestedTenureMonths),
  cap at requestedLoanAmount, and floor at 0.00 (BigDecimal, scale 2, HALF_UP).
- Stage 4 (Function<LoanApplication, Double>): Base interest rate (800+ -> 8%, 750-799 -> 9%, 700-749 -> 11%,
  650-699 -> 13%) plus +2% surcharge if DTI > 40%.
- Stage 5 (UnaryOperator<LoanDecision>): Final decision policy (APPROVED, MANUAL REVIEW, or REJECTED).
- Stage 6 (Stream API + Collector): Aggregate 100+ applications into a single-pass Portfolio Summary.

Hint =>
1. Create immutable LoanApplication and LoanDecision models using BigDecimal rounded to 2 decimal places (HALF_UP).
2. Reject duplicate application IDs before processing and prevent Stage 1 failures from entering Stage 3.
3. Implement all 6 underwriting stages with the exact functional interfaces specified.
4. Use a custom single-pass Collector to compute total, approved, rejected, manual review, average sanctioned, and highest-risk applicant.
5. Print individual decisions for sample applicants (L101, L102, L103) and the Portfolio Summary across 100+ applications.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.UnaryOperator;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Q9_LoanUnderwritingApprovalEngine {

    // Monetary precision constants for consistent BigDecimal rounding
    private static final int MONEY_SCALE = 2;
    private static final RoundingMode ROUNDING = RoundingMode.HALF_UP;
    private static final BigDecimal ZERO_MONEY = BigDecimal.ZERO.setScale(MONEY_SCALE, ROUNDING);
    private static final BigDecimal MIN_ELIGIBLE_INCOME = new BigDecimal("25000.00");

    // Stage 1 custom functional interface for baseline loan eligibility
    @FunctionalInterface
    interface LoanEligibility {
        boolean isEligible(LoanApplication application);
    }

    // Enum representing final underwriting outcomes
    enum DecisionStatus {
        APPROVED,
        MANUAL_REVIEW,
        REJECTED
    }

    // Immutable loan application record
    static final class LoanApplication {
        private final String appId;
        private final String customerId;
        private final BigDecimal monthlyIncome;
        private final BigDecimal existingMonthlyEmi;
        private final BigDecimal requestedLoanAmount;
        private final int creditScore;
        private final String employmentType;
        private final int employmentDurationMonths;
        private final int previousDefaultCount;
        private final int requestedTenureMonths;

        public LoanApplication(String appId, String customerId, BigDecimal monthlyIncome,
                               BigDecimal existingMonthlyEmi, BigDecimal requestedLoanAmount,
                               int creditScore, String employmentType, int employmentDurationMonths,
                               int previousDefaultCount, int requestedTenureMonths) {
            if (appId == null || appId.trim().isEmpty()) {
                throw new IllegalArgumentException("Application ID must not be blank");
            }
            if (customerId == null || customerId.trim().isEmpty()) {
                throw new IllegalArgumentException("Customer ID must not be blank");
            }
            if (monthlyIncome == null || monthlyIncome.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Monthly income must be > 0");
            }
            if (existingMonthlyEmi == null || existingMonthlyEmi.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Existing EMI must be >= 0");
            }
            if (requestedLoanAmount == null || requestedLoanAmount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Requested loan amount must be > 0");
            }
            if (creditScore < 300 || creditScore > 900) {
                throw new IllegalArgumentException("Credit score must be between 300 and 900");
            }
            if (employmentDurationMonths < 0 || previousDefaultCount < 0 || requestedTenureMonths <= 0) {
                throw new IllegalArgumentException("Duration/defaults must be >= 0 and tenure > 0");
            }
            this.appId = appId.trim();
            this.customerId = customerId.trim();
            this.monthlyIncome = monthlyIncome.setScale(MONEY_SCALE, ROUNDING);
            this.existingMonthlyEmi = existingMonthlyEmi.setScale(MONEY_SCALE, ROUNDING);
            this.requestedLoanAmount = requestedLoanAmount.setScale(MONEY_SCALE, ROUNDING);
            this.creditScore = creditScore;
            this.employmentType = employmentType == null ? "UNKNOWN" : employmentType.trim();
            this.employmentDurationMonths = employmentDurationMonths;
            this.previousDefaultCount = previousDefaultCount;
            this.requestedTenureMonths = requestedTenureMonths;
        }

        public String getAppId() {
            return appId;
        }

        public String getCustomerId() {
            return customerId;
        }

        public BigDecimal getMonthlyIncome() {
            return monthlyIncome;
        }

        public BigDecimal getExistingMonthlyEmi() {
            return existingMonthlyEmi;
        }

        public BigDecimal getRequestedLoanAmount() {
            return requestedLoanAmount;
        }

        public int getCreditScore() {
            return creditScore;
        }

        public String getEmploymentType() {
            return employmentType;
        }

        public int getEmploymentDurationMonths() {
            return employmentDurationMonths;
        }

        public int getPreviousDefaultCount() {
            return previousDefaultCount;
        }

        public int getRequestedTenureMonths() {
            return requestedTenureMonths;
        }
    }

    // Immutable underwriting decision produced by the multi-stage pipeline
    static final class LoanDecision {
        private final LoanApplication application;
        private final boolean eligible;
        private final double dtiPercent;
        private final BigDecimal sanctionedAmount;
        private final double interestRate;
        private final DecisionStatus status;
        private final String remarks;

        public LoanDecision(LoanApplication application, boolean eligible, double dtiPercent,
                            BigDecimal sanctionedAmount, double interestRate,
                            DecisionStatus status, String remarks) {
            this.application = application;
            this.eligible = eligible;
            this.dtiPercent = dtiPercent;
            this.sanctionedAmount = sanctionedAmount.setScale(MONEY_SCALE, ROUNDING);
            this.interestRate = interestRate;
            this.status = status;
            this.remarks = remarks;
        }

        public LoanApplication getApplication() {
            return application;
        }

        public boolean isEligible() {
            return eligible;
        }

        public double getDtiPercent() {
            return dtiPercent;
        }

        public BigDecimal getSanctionedAmount() {
            return sanctionedAmount;
        }

        public double getInterestRate() {
            return interestRate;
        }

        public DecisionStatus getStatus() {
            return status;
        }

        public String getRemarks() {
            return remarks;
        }

        // Compute composite risk index to identify the highest-risk applicant in the portfolio
        public double riskIndex() {
            double creditPenalty = (900 - application.getCreditScore()) * 0.25;
            double defaultPenalty = application.getPreviousDefaultCount() * 35.0;
            return dtiPercent + creditPenalty + defaultPenalty;
        }
    }

    // Mutable accumulator used internally by the single-pass Stage 6 Collector
    static final class PortfolioAccumulator {
        private long totalApplications;
        private long approvedCount;
        private long rejectedCount;
        private long manualReviewCount;
        private BigDecimal totalSanctionedApproved = ZERO_MONEY;
        private BigDecimal totalSanctionedAllPositive = ZERO_MONEY;
        private long positiveSanctionCount;
        private LoanDecision highestRiskDecision;

        // Incorporate a single decision into the portfolio statistics
        void accumulate(LoanDecision decision) {
            totalApplications++;
            if (decision.getStatus() == DecisionStatus.APPROVED) {
                approvedCount++;
                totalSanctionedApproved = totalSanctionedApproved.add(decision.getSanctionedAmount());
            } else if (decision.getStatus() == DecisionStatus.MANUAL_REVIEW) {
                manualReviewCount++;
            } else {
                rejectedCount++;
            }
            if (decision.getSanctionedAmount().compareTo(BigDecimal.ZERO) > 0) {
                positiveSanctionCount++;
                totalSanctionedAllPositive = totalSanctionedAllPositive.add(decision.getSanctionedAmount());
            }
            if (highestRiskDecision == null || decision.riskIndex() > highestRiskDecision.riskIndex()) {
                highestRiskDecision = decision;
            }
        }

        // Combine two accumulators cleanly if executed in parallel streams
        PortfolioAccumulator combine(PortfolioAccumulator other) {
            totalApplications += other.totalApplications;
            approvedCount += other.approvedCount;
            rejectedCount += other.rejectedCount;
            manualReviewCount += other.manualReviewCount;
            totalSanctionedApproved = totalSanctionedApproved.add(other.totalSanctionedApproved);
            totalSanctionedAllPositive = totalSanctionedAllPositive.add(other.totalSanctionedAllPositive);
            positiveSanctionCount += other.positiveSanctionCount;
            if (other.highestRiskDecision != null && (highestRiskDecision == null
                    || other.highestRiskDecision.riskIndex() > highestRiskDecision.riskIndex())) {
                highestRiskDecision = other.highestRiskDecision;
            }
            return this;
        }

        // Finalize accumulator into an immutable PortfolioSummary
        PortfolioSummary finish() {
            BigDecimal avgApproved = approvedCount == 0
                    ? ZERO_MONEY
                    : totalSanctionedApproved.divide(BigDecimal.valueOf(approvedCount), MONEY_SCALE, ROUNDING);
            BigDecimal avgSanctioned = positiveSanctionCount == 0
                    ? ZERO_MONEY
                    : totalSanctionedAllPositive.divide(BigDecimal.valueOf(positiveSanctionCount), MONEY_SCALE, ROUNDING);
            return new PortfolioSummary(totalApplications, approvedCount, rejectedCount, manualReviewCount,
                    avgApproved, avgSanctioned, highestRiskDecision);
        }
    }

    // Immutable Stage 6 portfolio summary record
    static final class PortfolioSummary {
        private final long totalApplications;
        private final long approvedCount;
        private final long rejectedCount;
        private final long manualReviewCount;
        private final BigDecimal averageApprovedSanctioned;
        private final BigDecimal averageAllSanctioned;
        private final LoanDecision highestRiskDecision;

        public PortfolioSummary(long totalApplications, long approvedCount, long rejectedCount,
                                long manualReviewCount, BigDecimal averageApprovedSanctioned,
                                BigDecimal averageAllSanctioned, LoanDecision highestRiskDecision) {
            this.totalApplications = totalApplications;
            this.approvedCount = approvedCount;
            this.rejectedCount = rejectedCount;
            this.manualReviewCount = manualReviewCount;
            this.averageApprovedSanctioned = averageApprovedSanctioned;
            this.averageAllSanctioned = averageAllSanctioned;
            this.highestRiskDecision = highestRiskDecision;
        }
    }

    // Helper to build a deterministic batch of 100+ realistic loan applications including sample IDs and duplicates
    private static List<LoanApplication> buildSampleApplications() {
        List<LoanApplication> apps = new ArrayList<>();

        // Named illustrative applications L101 (APPROVED), L102 (MANUAL REVIEW), L103 (REJECTED)
        apps.add(new LoanApplication("L101", "CUST-001", new BigDecimal("100000.00"), new BigDecimal("15000.00"),
                new BigDecimal("300000.00"), 780, "SALARIED", 48, 0, 12));
        apps.add(new LoanApplication("L102", "CUST-002", new BigDecimal("80000.00"), new BigDecimal("36000.00"),
                new BigDecimal("200000.00"), 715, "SELF_EMPLOYED", 30, 1, 6));
        apps.add(new LoanApplication("L103", "CUST-003", new BigDecimal("22000.00"), new BigDecimal("9000.00"),
                new BigDecimal("150000.00"), 610, "CONTRACT", 8, 2, 12));

        // Add intentional duplicate IDs to verify duplicate rejection
        apps.add(new LoanApplication("L101", "CUST-001", new BigDecimal("100000.00"), new BigDecimal("15000.00"),
                new BigDecimal("300000.00"), 780, "SALARIED", 48, 0, 12));
        apps.add(new LoanApplication("L102", "CUST-002", new BigDecimal("80000.00"), new BigDecimal("36000.00"),
                new BigDecimal("200000.00"), 715, "SELF_EMPLOYED", 30, 1, 6));

        // Generate 100 additional diverse applications (L104..L203) covering all underwriting branches
        String[] empTypes = {"SALARIED", "SELF_EMPLOYED", "GOVERNMENT", "CONTRACT"};
        for (int i = 4; i <= 103; i++) {
            String appId = "L" + (100 + i);
            String custId = String.format("CUST-%03d", i);
            int pattern = i % 10;

            BigDecimal income;
            BigDecimal emi;
            BigDecimal requested;
            int score;
            int duration;
            int defaults;
            int tenure;

            if (pattern == 0 || pattern == 1) {
                // High credit score, low DTI -> APPROVED
                income = BigDecimal.valueOf(90_000 + (i * 500L));
                emi = BigDecimal.valueOf(12_000 + (i * 40L));
                requested = BigDecimal.valueOf(350_000 + (i * 1000L));
                score = 805 + (i % 50);
                duration = 36 + (i % 24);
                defaults = 0;
                tenure = 12;
            } else if (pattern == 2 || pattern == 3 || pattern == 4) {
                // Mid-high credit score, moderate DTI -> APPROVED
                income = BigDecimal.valueOf(60_000 + (i * 300L));
                emi = BigDecimal.valueOf(14_000 + (i * 50L));
                requested = BigDecimal.valueOf(220_000 + (i * 500L));
                score = 720 + (i % 65);
                duration = 24 + (i % 18);
                defaults = (i % 4 == 0) ? 1 : 0;
                tenure = 10;
            } else if (pattern == 5 || pattern == 6) {
                // Eligible but DTI > 40% with positive sanction -> MANUAL REVIEW
                income = BigDecimal.valueOf(70_000 + (i * 250L));
                emi = income.multiply(new BigDecimal("0.46")).setScale(MONEY_SCALE, ROUNDING);
                requested = BigDecimal.valueOf(250_000);
                score = 700 + (i % 80);
                duration = 28 + (i % 12);
                defaults = (i % 3 == 0) ? 1 : 0;
                tenure = 6;
            } else if (pattern == 7) {
                // Eligible in Stage 1, but high existing obligation drives Stage 3 sanction to 0 -> REJECTED
                income = BigDecimal.valueOf(45_000);
                emi = BigDecimal.valueOf(16_000);
                requested = BigDecimal.valueOf(180_000);
                score = 665;
                duration = 18;
                defaults = 0;
                tenure = 12; // 3 * 45000 = 135000 < 16000 * 12 = 192000 -> floor at 0
            } else {
                // Fails Stage 1 eligibility (low score, low income, short tenure, or >1 defaults) -> REJECTED
                income = (pattern == 8) ? BigDecimal.valueOf(21_000) : BigDecimal.valueOf(50_000);
                emi = BigDecimal.valueOf(26_000);
                requested = BigDecimal.valueOf(200_000);
                score = 540 + (i % 90);
                duration = (pattern == 8) ? 9 : 20;
                defaults = (pattern == 9) ? 3 : 1;
                tenure = 12;
            }

            apps.add(new LoanApplication(
                    appId, custId, income, emi, requested, score,
                    empTypes[i % empTypes.length], duration, defaults, tenure
            ));
        }
        return apps;
    }

    public static void main(String[] args) {
        // Track how many applications enter Stage 3 to verify Stage 1 rejections never enter sanctioning
        AtomicInteger sanctionStageCounter = new AtomicInteger(0);

        // Stage 1: Baseline eligibility rules (income >= 25000, score >= 650, employment >= 12m, defaults <= 1)
        LoanEligibility eligibilityRule = app ->
                app.getMonthlyIncome().compareTo(MIN_ELIGIBLE_INCOME) >= 0
                        && app.getCreditScore() >= 650
                        && app.getEmploymentDurationMonths() >= 12
                        && app.getPreviousDefaultCount() <= 1;

        // Stage 2: Calculate DTI percentage = (existingMonthlyEmi / monthlyIncome) * 100 using BigDecimal precision
        ToDoubleFunction<LoanApplication> dtiCalculator = app -> app.getExistingMonthlyEmi()
                .multiply(BigDecimal.valueOf(100))
                .divide(app.getMonthlyIncome(), MONEY_SCALE, ROUNDING)
                .doubleValue();

        // Stage 2 Predicate: Flag high debt-to-income ratio (DTI > 40%)
        Predicate<LoanApplication> highDtiPredicate = app -> dtiCalculator.applyAsDouble(app) > 40.0;

        // Stage 3: Compute sanctioned amount using score multiplier, subtracting existing EMI * tenure, capped & floored
        BiFunction<LoanApplication, Double, BigDecimal> sanctionCalculator = (app, dti) -> {
            sanctionStageCounter.incrementAndGet();
            int score = app.getCreditScore();
            BigDecimal multiplier;
            if (score >= 750) {
                multiplier = BigDecimal.valueOf(5);
            } else if (score >= 700) {
                multiplier = BigDecimal.valueOf(4);
            } else {
                multiplier = BigDecimal.valueOf(3);
            }

            BigDecimal grossCapacity = app.getMonthlyIncome().multiply(multiplier);
            BigDecimal existingObligation = app.getExistingMonthlyEmi()
                    .multiply(BigDecimal.valueOf(app.getRequestedTenureMonths()));
            BigDecimal netSanction = grossCapacity.subtract(existingObligation);

            // Floor at 0.00 and cap at requestedLoanAmount
            if (netSanction.compareTo(BigDecimal.ZERO) <= 0) {
                return ZERO_MONEY;
            }
            BigDecimal capped = netSanction.min(app.getRequestedLoanAmount());
            return capped.setScale(MONEY_SCALE, ROUNDING);
        };

        // Stage 4: Determine risk-adjusted interest rate from credit score band + 2% surcharge for DTI > 40%
        Function<LoanApplication, Double> interestRateCalculator = app -> {
            int score = app.getCreditScore();
            double baseRate;
            if (score >= 800) {
                baseRate = 8.0;
            } else if (score >= 750) {
                baseRate = 9.0;
            } else if (score >= 700) {
                baseRate = 11.0;
            } else {
                baseRate = 13.0;
            }
            return highDtiPredicate.test(app) ? baseRate + 2.0 : baseRate;
        };

        // Stage 5: Apply final approval policy using UnaryOperator<LoanDecision>
        UnaryOperator<LoanDecision> finalPolicyOperator = draft -> {
            boolean eligible = draft.isEligible();
            double dti = draft.getDtiPercent();
            BigDecimal sanctioned = draft.getSanctionedAmount();
            boolean positiveSanction = sanctioned.compareTo(BigDecimal.ZERO) > 0;

            if (eligible && dti <= 40.0 && positiveSanction) {
                return new LoanDecision(draft.getApplication(), true, dti, sanctioned,
                        draft.getInterestRate(), DecisionStatus.APPROVED, "Auto-approved under policy");
            } else if (eligible && dti > 40.0 && positiveSanction) {
                return new LoanDecision(draft.getApplication(), true, dti, sanctioned,
                        draft.getInterestRate(), DecisionStatus.MANUAL_REVIEW, "High DTI (>40%); escalated for review");
            } else {
                String reason = !eligible
                        ? "Failed Stage 1 eligibility criteria"
                        : "Insufficient net sanction capacity after existing obligations";
                return new LoanDecision(draft.getApplication(), eligible, dti, ZERO_MONEY,
                        0.0, DecisionStatus.REJECTED, reason);
            }
        };

        // Compose Stages 1-5 into a unified underwriting function; Stage 1 failures skip Stages 3 & 4 entirely
        Function<LoanApplication, LoanDecision> underwritingPipeline = app -> {
            boolean eligible = eligibilityRule.isEligible(app);
            double dti = dtiCalculator.applyAsDouble(app);

            // Guard: Rejected applications MUST NOT enter the sanctioning or pricing stage
            if (!eligible) {
                LoanDecision rejectedDraft = new LoanDecision(
                        app, false, dti, ZERO_MONEY, 0.0, DecisionStatus.REJECTED, "Failed Stage 1");
                return finalPolicyOperator.apply(rejectedDraft);
            }

            BigDecimal sanctioned = sanctionCalculator.apply(app, dti);
            double rate = sanctioned.compareTo(BigDecimal.ZERO) > 0 ? interestRateCalculator.apply(app) : 0.0;
            LoanDecision provisional = new LoanDecision(
                    app, true, dti, sanctioned, rate, DecisionStatus.REJECTED, "Provisional");
            return finalPolicyOperator.apply(provisional);
        };

        // Load sample + 100 generated applications and reject duplicate application IDs
        List<LoanApplication> rawApplications = buildSampleApplications();
        Set<String> seenAppIds = new HashSet<>();
        List<String> duplicateIds = new ArrayList<>();

        List<LoanApplication> uniqueApplications = rawApplications.stream()
                .filter(app -> {
                    boolean added = seenAppIds.add(app.getAppId());
                    if (!added) {
                        duplicateIds.add(app.getAppId());
                    }
                    return added;
                })
                .collect(Collectors.toList());

        // Execute underwriting pipeline on all unique applications
        List<LoanDecision> decisions = uniqueApplications.stream()
                .map(underwritingPipeline)
                .collect(Collectors.toList());

        // Print duplicate rejection summary
        System.out.println("========== DUPLICATE APPLICATION REJECTION ==========");
        System.out.println("Rejected Duplicate App IDs: " + duplicateIds);

        // Print detailed individual decisions for sample applications L101, L102, and L103
        Set<String> sampleIds = new HashSet<>(Arrays.asList("L101", "L102", "L103"));
        System.out.println("\n========== SAMPLE INDIVIDUAL DECISIONS (L101, L102, L103) ==========");
        System.out.printf("%-6s %-9s %6s %7s %13s %13s %7s %-15s %s%n",
                "AppID", "CustID", "Score", "DTI%", "Requested", "Sanctioned", "Rate%", "Decision", "Remarks");
        System.out.println("-------------------------------------------------------------------------------------------------------------");
        decisions.stream()
                .filter(d -> sampleIds.contains(d.getApplication().getAppId()))
                .forEach(d -> {
                    LoanApplication a = d.getApplication();
                    System.out.printf("%-6s %-9s %6d %6.2f%% %13s %13s %6.2f%% %-15s %s%n",
                            a.getAppId(), a.getCustomerId(), a.getCreditScore(), d.getDtiPercent(),
                            a.getRequestedLoanAmount().toPlainString(), d.getSanctionedAmount().toPlainString(),
                            d.getInterestRate(), d.getStatus(), d.getRemarks());
                });

        // Stage 6: Single-pass Collector aggregating all portfolio KPIs efficiently
        Collector<LoanDecision, PortfolioAccumulator, PortfolioSummary> portfolioCollector = Collector.of(
                PortfolioAccumulator::new,
                PortfolioAccumulator::accumulate,
                PortfolioAccumulator::combine,
                PortfolioAccumulator::finish
        );

        PortfolioSummary summary = decisions.stream().collect(portfolioCollector);

        // Verify that ineligible Stage 1 applications did not enter Stage 3 sanctioning
        long stage1EligibleCount = decisions.stream().filter(LoanDecision::isEligible).count();

        System.out.println("\n========== PORTFOLIO SUMMARY ==========");
        System.out.println("Total Unique Applications Processed : " + summary.totalApplications);
        System.out.println("Approved Applications               : " + summary.approvedCount);
        System.out.println("Manual Review Applications          : " + summary.manualReviewCount);
        System.out.println("Rejected Applications               : " + summary.rejectedCount);
        System.out.println("Avg Sanctioned (Approved Loans)     : " + summary.averageApprovedSanctioned.toPlainString());
        System.out.println("Avg Sanctioned (All Positive Loans) : " + summary.averageAllSanctioned.toPlainString());
        System.out.println("Stage 1 Eligible / Stage 3 Entered  : " + stage1EligibleCount + " / " + sanctionStageCounter.get()
                + " (Stage 1 rejects bypassed sanctioning)");
        if (summary.highestRiskDecision != null) {
            LoanApplication riskApp = summary.highestRiskDecision.getApplication();
            System.out.printf("Highest-Risk Applicant              : %s (%s) | Score: %d | DTI: %.2f%% | Defaults: %d | Status: %s%n",
                    riskApp.getAppId(), riskApp.getCustomerId(), riskApp.getCreditScore(),
                    summary.highestRiskDecision.getDtiPercent(), riskApp.getPreviousDefaultCount(),
                    summary.highestRiskDecision.getStatus());
        }
    }
}
