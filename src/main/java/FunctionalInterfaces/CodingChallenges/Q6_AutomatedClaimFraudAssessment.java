package FunctionalInterfaces.CodingChallenges;

/*
Q6 (Medium - Insurance): Automated Claim Fraud Assessment
Build a modular fraud risk assessment engine for insurance claims using Java 8 functional interfaces.
Each risk factor is an independently replaceable Function<Claim, Integer> stored in a list:
- Claim amount > 500,000 -> +30
- Policy age < 3 months -> +25
- Previous claims > 3 -> +20
- Unverified documents -> +35
- Claim amount > 80% of insured value -> +25
Combine individual scores using a BinaryOperator<Integer> that caps the total risk score at 100.
Classify claims using an andThen() pipeline (0-30 LOW RISK, 31-60 MEDIUM RISK, > 60 HIGH RISK),
reject duplicate claim IDs, and report each HIGH RISK claim once using the Stream API.

Hint =>
1. Define an immutable Claim model with validation and a custom @FunctionalInterface ClaimEvaluator.
2. Represent each fraud risk rule as an independent Function<Claim, Integer> in a configurable list.
3. Combine risk scores via BinaryOperator<Integer> capping total risk at 100 using Math.min.
4. Compose scoring and classification with Function.andThen() to map Claim -> score -> risk level.
5. Reject duplicate claim IDs during ingestion and use Stream API to report distinct HIGH RISK claims.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Q6_AutomatedClaimFraudAssessment {

    // Custom functional interface for evaluating total fraud risk score of a claim
    @FunctionalInterface
    interface ClaimEvaluator {
        int evaluate(Claim claim);
    }

    // Immutable data model representing an insurance claim
    static final class Claim {
        private final String claimId;
        private final String policyId;
        private final double claimAmount;
        private final int policyAgeMonths;
        private final int previousClaims;
        private final boolean documentsVerified;
        private final String category;
        private final double insuredValue;

        public Claim(String claimId, String policyId, double claimAmount, int policyAgeMonths,
                     int previousClaims, boolean documentsVerified, String category, double insuredValue) {
            // Validate required string identifiers and category
            if (claimId == null || claimId.trim().isEmpty()) {
                throw new IllegalArgumentException("Claim ID must not be null or blank");
            }
            if (policyId == null || policyId.trim().isEmpty()) {
                throw new IllegalArgumentException("Policy ID must not be null or blank");
            }
            if (category == null || category.trim().isEmpty()) {
                throw new IllegalArgumentException("Category must not be null or blank");
            }
            // Validate numeric bounds to prevent invalid claim records
            if (claimAmount < 0 || policyAgeMonths < 0 || previousClaims < 0 || insuredValue <= 0) {
                throw new IllegalArgumentException("Numeric claim fields must be valid non-negative values (insuredValue > 0)");
            }
            this.claimId = claimId.trim();
            this.policyId = policyId.trim();
            this.claimAmount = claimAmount;
            this.policyAgeMonths = policyAgeMonths;
            this.previousClaims = previousClaims;
            this.documentsVerified = documentsVerified;
            this.category = category.trim();
            this.insuredValue = insuredValue;
        }

        public String getClaimId() {
            return claimId;
        }

        public String getPolicyId() {
            return policyId;
        }

        public double getClaimAmount() {
            return claimAmount;
        }

        public int getPolicyAgeMonths() {
            return policyAgeMonths;
        }

        public int getPreviousClaims() {
            return previousClaims;
        }

        public boolean isDocumentsVerified() {
            return documentsVerified;
        }

        public String getCategory() {
            return category;
        }

        public double getInsuredValue() {
            return insuredValue;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof Claim)) {
                return false;
            }
            Claim other = (Claim) o;
            return claimId.equals(other.claimId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(claimId);
        }
    }

    // Immutable result holder for displaying evaluated claim details cleanly
    static final class ClaimAssessment {
        private final Claim claim;
        private final int riskScore;
        private final String riskLevel;

        public ClaimAssessment(Claim claim, int riskScore, String riskLevel) {
            this.claim = claim;
            this.riskScore = riskScore;
            this.riskLevel = riskLevel;
        }

        public Claim getClaim() {
            return claim;
        }

        public int getRiskScore() {
            return riskScore;
        }

        public String getRiskLevel() {
            return riskLevel;
        }
    }

    public static void main(String[] args) {
        // Define each fraud risk factor independently so any single rule can be replaced without changing others
        Function<Claim, Integer> highClaimAmountRule =
                claim -> claim.getClaimAmount() > 500_000.0 ? 30 : 0;

        Function<Claim, Integer> newPolicyAgeRule =
                claim -> claim.getPolicyAgeMonths() < 3 ? 25 : 0;

        Function<Claim, Integer> frequentClaimantRule =
                claim -> claim.getPreviousClaims() > 3 ? 20 : 0;

        Function<Claim, Integer> unverifiedDocumentsRule =
                claim -> !claim.isDocumentsVerified() ? 35 : 0;

        Function<Claim, Integer> highInsuredRatioRule =
                claim -> claim.getClaimAmount() > (0.80 * claim.getInsuredValue()) ? 25 : 0;

        // Store all independent risk factors in an ordered list
        List<Function<Claim, Integer>> riskFactors = Collections.unmodifiableList(Arrays.asList(
                highClaimAmountRule,
                newPolicyAgeRule,
                frequentClaimantRule,
                unverifiedDocumentsRule,
                highInsuredRatioRule
        ));

        // Combine risk scores using BinaryOperator while capping the cumulative score at 100
        BinaryOperator<Integer> cappedScoreCombiner =
                (scoreA, scoreB) -> Math.min(100, scoreA + scoreB);

        // Implement custom ClaimEvaluator by applying every risk factor and reducing with the capped combiner
        ClaimEvaluator claimEvaluator = claim -> riskFactors.stream()
                .map(factor -> factor.apply(claim))
                .reduce(0, cappedScoreCombiner);

        // Wrap ClaimEvaluator as a Function<Claim, Integer> so it participates in an andThen() pipeline
        Function<Claim, Integer> scoreExtractor = claimEvaluator::evaluate;

        // Define risk classification function mapping numeric score to risk band
        Function<Integer, String> riskClassifier = score -> {
            if (score <= 30) {
                return "LOW RISK";
            } else if (score <= 60) {
                return "MEDIUM RISK";
            } else {
                return "HIGH RISK";
            }
        };

        // Compose the scoring and classification functions into a single pipeline using andThen()
        Function<Claim, String> fraudAssessmentPipeline = scoreExtractor.andThen(riskClassifier);

        // Prepare sample insurance claims including low, medium, high, capped-at-100, and duplicate IDs
        List<Claim> incomingClaims = Arrays.asList(
                new Claim("CLM-101", "POL-5001", 120_000.0, 24, 1, true, "Health", 500_000.0),
                new Claim("CLM-102", "POL-5002", 550_000.0, 12, 1, true, "Auto", 600_000.0),
                new Claim("CLM-103", "POL-5003", 750_000.0, 2, 4, false, "Property", 800_000.0),
                new Claim("CLM-104", "POL-5004", 420_000.0, 1, 2, false, "Health", 450_000.0),
                new Claim("CLM-105", "POL-5005", 300_000.0, 18, 5, true, "Auto", 700_000.0),
                new Claim("CLM-103", "POL-5003", 750_000.0, 2, 4, false, "Property", 800_000.0), // Duplicate ID
                new Claim("CLM-106", "POL-5006", 620_000.0, 2, 0, false, "Fire", 1_000_000.0),
                new Claim("CLM-104", "POL-5004", 420_000.0, 1, 2, false, "Health", 450_000.0)  // Duplicate ID
        );

        // Filter out duplicate claim IDs while recording rejected duplicates for audit logging
        Set<String> seenClaimIds = new HashSet<>();
        List<String> rejectedDuplicateIds = new ArrayList<>();
        List<Claim> uniqueClaims = incomingClaims.stream()
                .filter(claim -> {
                    boolean isNew = seenClaimIds.add(claim.getClaimId());
                    if (!isNew) {
                        rejectedDuplicateIds.add(claim.getClaimId());
                    }
                    return isNew;
                })
                .collect(Collectors.toList());

        // Evaluate all unique claims through the scoring and classification pipeline
        List<ClaimAssessment> assessments = uniqueClaims.stream()
                .map(claim -> new ClaimAssessment(
                        claim,
                        scoreExtractor.apply(claim),
                        fraudAssessmentPipeline.apply(claim)
                ))
                .collect(Collectors.toList());

        // Print duplicate rejection notices
        System.out.println("========== DUPLICATE CLAIM REJECTION LOG ==========");
        rejectedDuplicateIds.forEach(id ->
                System.out.println("REJECTED DUPLICATE CLAIM ID: " + id));

        // Print full fraud assessment table for all accepted unique claims
        System.out.println("\n========== AUTOMATED CLAIM FRAUD ASSESSMENT ==========");
        System.out.printf("%-10s %-10s %-10s %12s %6s %7s %-9s %10s %-12s%n",
                "ClaimID", "PolicyID", "Category", "Amount", "Age(m)", "PrevClm", "Verified", "RiskScore", "RiskLevel");
        System.out.println("-----------------------------------------------------------------------------------------------");
        assessments.forEach(a -> {
            Claim c = a.getClaim();
            System.out.printf("%-10s %-10s %-10s %12.2f %6d %7d %-9s %10d %-12s%n",
                    c.getClaimId(), c.getPolicyId(), c.getCategory(), c.getClaimAmount(),
                    c.getPolicyAgeMonths(), c.getPreviousClaims(), c.isDocumentsVerified() ? "YES" : "NO",
                    a.getRiskScore(), a.getRiskLevel());
        });

        // Report each HIGH RISK claim once via Stream API
        System.out.println("\n========== HIGH RISK CLAIMS REPORT (UNIQUE) ==========");
        List<ClaimAssessment> highRiskClaims = assessments.stream()
                .filter(a -> "HIGH RISK".equals(a.getRiskLevel()))
                .distinct()
                .collect(Collectors.toList());

        highRiskClaims.forEach(a -> System.out.printf(
                "ALERT -> Claim %s (Policy %s, Category: %s) | Score: %d/100 | Status: %s%n",
                a.getClaim().getClaimId(),
                a.getClaim().getPolicyId(),
                a.getClaim().getCategory(),
                a.getRiskScore(),
                a.getRiskLevel()
        ));

        System.out.println("Total Unique Claims Processed : " + uniqueClaims.size());
        System.out.println("Total Duplicates Rejected     : " + rejectedDuplicateIds.size());
        System.out.println("Total HIGH RISK Claims        : " + highRiskClaims.size());
    }
}
