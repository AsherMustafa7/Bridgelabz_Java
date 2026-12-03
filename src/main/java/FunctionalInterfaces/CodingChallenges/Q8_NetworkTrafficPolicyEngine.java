package FunctionalInterfaces.CodingChallenges;

/*
Q8 (Medium - Telecommunications): Dynamic Network Traffic Policy Engine
Build an immutable dynamic bandwidth allocation and compliance engine using Java 8 functional interfaces.
Plan maximum limits: BASIC = 20 Mbps, PREMIUM = 100 Mbps, ENTERPRISE = 500 Mbps.
Use BiFunction<Double, Double, Double> to calculate available bandwidth under congestion:
- Congestion < 30% -> 100% available (no reduction)
- Congestion 30% to 60% -> 80% available (20% reduction)
- Congestion > 60% -> 50% available (50% reduction)
Enterprise subscribers receive priority under severe congestion (> 60% -> only 20% reduction instead of 50%).
Use BinaryOperator<Double> (Math::min) to pick the minimum of requested bandwidth, plan limit, and available bandwidth
(clamped at >= 0), and use composed Predicate<Subscriber> rules to detect limit violations without mutating records.

Hint =>
1. Create an immutable Subscriber class and PlanType enum holding each plan's maximum bandwidth limit.
2. Define @FunctionalInterface BandwidthPolicy and BiFunction<Double, Double, Double> congestion calculators.
3. Combine requested bandwidth, plan cap, and congestion-adjusted availability via BinaryOperator<Double> (Math::min).
4. Use functional Predicate<Subscriber> composition to identify usage and throttling violations without mutation.
5. Demonstrate S101 (PREMIUM), S105 (BASIC), and an ENTERPRISE subscriber under 75% severe congestion.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Q8_NetworkTrafficPolicyEngine {

    // Custom functional interface for dynamic bandwidth allocation policy
    @FunctionalInterface
    interface BandwidthPolicy {
        double allocate(Subscriber subscriber);
    }

    // Subscription plan tiers with maximum bandwidth caps in Mbps
    enum PlanType {
        BASIC(20.0),
        PREMIUM(100.0),
        ENTERPRISE(500.0);

        private final double maxBandwidthMbps;

        PlanType(double maxBandwidthMbps) {
            this.maxBandwidthMbps = maxBandwidthMbps;
        }

        public double getMaxBandwidthMbps() {
            return maxBandwidthMbps;
        }
    }

    // Immutable subscriber network profile record
    static final class Subscriber {
        private final String subscriberId;
        private final PlanType plan;
        private final double requestedBandwidth;
        private final double currentUsage;
        private final double congestionPercent;
        private final int priorityLevel;

        public Subscriber(String subscriberId, PlanType plan, double requestedBandwidth,
                          double currentUsage, double congestionPercent, int priorityLevel) {
            // Validate required identifiers and enums
            if (subscriberId == null || subscriberId.trim().isEmpty()) {
                throw new IllegalArgumentException("Subscriber ID must not be null or blank");
            }
            if (plan == null) {
                throw new IllegalArgumentException("Plan type must not be null");
            }
            // Validate numeric bounds for traffic attributes
            if (requestedBandwidth <= 0) {
                throw new IllegalArgumentException("Requested bandwidth must be > 0");
            }
            if (currentUsage < 0) {
                throw new IllegalArgumentException("Current usage must be >= 0");
            }
            if (congestionPercent < 0.0 || congestionPercent > 100.0) {
                throw new IllegalArgumentException("Congestion percentage must be between 0 and 100");
            }
            if (priorityLevel < 1) {
                throw new IllegalArgumentException("Priority level must be >= 1");
            }
            this.subscriberId = subscriberId.trim();
            this.plan = plan;
            this.requestedBandwidth = requestedBandwidth;
            this.currentUsage = currentUsage;
            this.congestionPercent = congestionPercent;
            this.priorityLevel = priorityLevel;
        }

        public String getSubscriberId() {
            return subscriberId;
        }

        public PlanType getPlan() {
            return plan;
        }

        public double getRequestedBandwidth() {
            return requestedBandwidth;
        }

        public double getCurrentUsage() {
            return currentUsage;
        }

        public double getCongestionPercent() {
            return congestionPercent;
        }

        public int getPriorityLevel() {
            return priorityLevel;
        }
    }

    // Immutable evaluation snapshot so original Subscriber records are never mutated
    static final class AllocationResult {
        private final Subscriber subscriber;
        private final double allocatedBandwidth;
        private final boolean exceedsUsageLimit;
        private final boolean requestThrottled;
        private final boolean severeCongestionAlert;

        public AllocationResult(Subscriber subscriber, double allocatedBandwidth,
                                boolean exceedsUsageLimit, boolean requestThrottled,
                                boolean severeCongestionAlert) {
            this.subscriber = subscriber;
            this.allocatedBandwidth = allocatedBandwidth;
            this.exceedsUsageLimit = exceedsUsageLimit;
            this.requestThrottled = requestThrottled;
            this.severeCongestionAlert = severeCongestionAlert;
        }

        public Subscriber getSubscriber() {
            return subscriber;
        }

        public double getAllocatedBandwidth() {
            return allocatedBandwidth;
        }

        public boolean isExceedsUsageLimit() {
            return exceedsUsageLimit;
        }

        public boolean isRequestThrottled() {
            return requestThrottled;
        }

        public boolean isSevereCongestionAlert() {
            return severeCongestionAlert;
        }
    }

    public static void main(String[] args) {
        // Standard congestion adjuster: <30% -> 1.0x, 30..60% -> 0.8x, >60% -> 0.5x
        BiFunction<Double, Double, Double> standardCongestionAdjuster = (bandwidth, congestion) -> {
            if (congestion < 30.0) {
                return bandwidth;
            } else if (congestion <= 60.0) {
                return bandwidth * 0.80;
            } else {
                return bandwidth * 0.50;
            }
        };

        // Enterprise priority adjuster: under severe congestion (>60%), only 20% reduction (0.8x) instead of 50%
        BiFunction<Double, Double, Double> enterpriseCongestionAdjuster = (bandwidth, congestion) -> {
            if (congestion < 30.0) {
                return bandwidth;
            } else {
                return bandwidth * 0.80;
            }
        };

        // BinaryOperator selecting the minimum of two bandwidth values
        BinaryOperator<Double> minBandwidthOperator = Math::min;

        // Implement BandwidthPolicy combining plan cap, congestion availability, and minimum operator
        BandwidthPolicy dynamicPolicy = subscriber -> {
            double requested = subscriber.getRequestedBandwidth();
            double planLimit = subscriber.getPlan().getMaxBandwidthMbps();

            // Cap requested bandwidth to the plan limit first before applying congestion scaling
            double planBoundedRequest = minBandwidthOperator.apply(requested, planLimit);

            // Choose enterprise priority adjuster for ENTERPRISE subscribers, standard otherwise
            BiFunction<Double, Double, Double> adjuster =
                    (subscriber.getPlan() == PlanType.ENTERPRISE)
                            ? enterpriseCongestionAdjuster
                            : standardCongestionAdjuster;

            // Calculate available network bandwidth under current congestion
            double availableNetworkBandwidth = adjuster.apply(planBoundedRequest, subscriber.getCongestionPercent());

            // Pick minimum of requested, planLimit, and availableNetworkBandwidth, floored at 0
            double minAllowed = minBandwidthOperator.apply(
                    requested,
                    minBandwidthOperator.apply(planLimit, availableNetworkBandwidth)
            );
            return Math.max(0.0, minAllowed);
        };

        // Predicates checking compliance without mutating any Subscriber instance
        Predicate<Subscriber> exceedsCurrentUsageLimit =
                sub -> sub.getCurrentUsage() > dynamicPolicy.allocate(sub);

        Predicate<Subscriber> exceedsRequestedAllocation =
                sub -> sub.getRequestedBandwidth() > dynamicPolicy.allocate(sub);

        Predicate<Subscriber> underSevereCongestion =
                sub -> sub.getCongestionPercent() > 60.0;

        // Compose predicates to detect high-severity violations (severe congestion AND usage exceeds limit)
        Predicate<Subscriber> criticalCongestionViolation =
                underSevereCongestion.and(exceedsCurrentUsageLimit);

        // Compose predicates to detect any subscriber needing traffic shaping (usage > allocated OR requested > allocated)
        Predicate<Subscriber> requiresTrafficShaping =
                exceedsCurrentUsageLimit.or(exceedsRequestedAllocation);

        // Create sample subscriber scenarios including S101, S105, and an ENTERPRISE subscriber at 75% congestion
        List<Subscriber> subscribers = Arrays.asList(
                new Subscriber("S101", PlanType.PREMIUM, 80.0, 58.0, 40.0, 2),     // min(80,100)=80 -> 64 Mbps (WITHIN LIMIT)
                new Subscriber("S105", PlanType.BASIC, 25.0, 18.0, 40.0, 3),       // min(25,20)=20 -> 16 Mbps (EXCEEDS LIMIT)
                new Subscriber("S201", PlanType.ENTERPRISE, 400.0, 290.0, 75.0, 1),// Priority 0.8x -> 320 Mbps (WITHIN LIMIT)
                new Subscriber("S108", PlanType.PREMIUM, 90.0, 60.0, 75.0, 2),     // Severe 0.5x -> 45 Mbps (EXCEEDS LIMIT)
                new Subscriber("S112", PlanType.BASIC, 15.0, 12.0, 20.0, 3)        // Low congestion 1.0x -> 15 Mbps (WITHIN LIMIT)
        );

        // Evaluate all subscribers via Stream API into immutable AllocationResult records
        List<AllocationResult> results = subscribers.stream()
                .map(sub -> new AllocationResult(
                        sub,
                        dynamicPolicy.allocate(sub),
                        exceedsCurrentUsageLimit.test(sub),
                        exceedsRequestedAllocation.test(sub),
                        criticalCongestionViolation.test(sub)
                ))
                .collect(Collectors.toList());

        // Print traffic policy evaluation report
        System.out.println("========== DYNAMIC NETWORK TRAFFIC POLICY REPORT ==========");
        System.out.printf("%-6s %-11s %7s %8s %7s %9s %9s %-14s %-10s%n",
                "SubID", "Plan", "PlanCap", "ReqMbps", "Usage", "Congest%", "AllocMbps", "UsageStatus", "Throttled");
        System.out.println("----------------------------------------------------------------------------------------------");
        results.forEach(res -> {
            Subscriber s = res.getSubscriber();
            System.out.printf("%-6s %-11s %7.1f %8.1f %7.1f %8.1f%% %9.1f %-14s %-10s%n",
                    s.getSubscriberId(),
                    s.getPlan(),
                    s.getPlan().getMaxBandwidthMbps(),
                    s.getRequestedBandwidth(),
                    s.getCurrentUsage(),
                    s.getCongestionPercent(),
                    res.getAllocatedBandwidth(),
                    res.isExceedsUsageLimit() ? "EXCEEDS LIMIT" : "WITHIN LIMIT",
                    res.isRequestThrottled() ? "YES" : "NO");
        });

        // Highlight subscribers requiring traffic shaping and severe congestion alerts using Stream API
        System.out.println("\n========== TRAFFIC SHAPING & ALERT SUMMARY ==========");
        List<String> shapingIds = subscribers.stream()
                .filter(requiresTrafficShaping)
                .map(Subscriber::getSubscriberId)
                .collect(Collectors.toList());

        List<String> criticalAlerts = results.stream()
                .filter(AllocationResult::isSevereCongestionAlert)
                .map(r -> r.getSubscriber().getSubscriberId())
                .collect(Collectors.toList());

        System.out.println("Subscribers Requiring Shaping : " + shapingIds);
        System.out.println("Severe Congestion Violations  : " + criticalAlerts);
        System.out.println("Immutability Verified         : Original S101 requestedBandwidth remains "
                + subscribers.get(0).getRequestedBandwidth() + " Mbps");
    }
}
