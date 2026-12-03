package FunctionalInterfaces.CodingChallenges;

/*
Easy Question 4 (Logistics): Delivery Assignment and Route Prioritization

A logistics fulfillment center prioritizes outbound deliveries, determines
shipping charges, and generates unique dispatch confirmation codes.

Problem Statement:
Build a route prioritization and shipping charge engine using Java 8
functional interfaces (`Predicate`, `Function`, `Comparator`, `Supplier`) and
Streams:
- Use a `Predicate<Delivery>` to identify EXPRESS deliveries.
- Use another `Predicate<Delivery>` to identify FREE deliveries
  (`distanceKm < 10` AND `packageWeight < 5`).
- Compute final delivery charge using `Function<Delivery, Double>`:
  - FREE delivery -> 0.0
  - Otherwise, EXPRESS -> 1.5 * baseCharge
  - Otherwise, STANDARD -> baseCharge
- Prioritize deliveries using `Comparator<Delivery>`: EXPRESS first, then
  shortest distance first — WITHOUT modifying the original delivery list.
- Dynamically generate unique dispatch confirmation references (`DSP-XXXX`)
  using `Supplier<String>`.

Hint =>
1. Model `Delivery` with `DeliveryPriority` enum (`EXPRESS`, `STANDARD`) and
   validate distanceKm > 0, packageWeight >= 0, baseCharge >= 0.
2. Define separate `Predicate<Delivery>` instances for express and free rules.
3. Build `Comparator<Delivery>` using `Comparator.comparing` and
   `thenComparingDouble` so EXPRESS precedes STANDARD and shorter distance wins.
4. Sort via `stream().sorted(comparator).collect(Collectors.toList())` so the
   original list remains untouched.
5. Generate dynamic confirmation codes with `Supplier<String>` backed by `UUID`.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Q4_DeliveryRoutePrioritization {

    // Enum representing delivery service levels
    enum DeliveryPriority {
        EXPRESS,
        STANDARD
    }

    // Immutable data model representing an outbound shipment
    static class Delivery {
        // Unique shipment/delivery identifier
        private final String deliveryId;
        // Destination city or hub name
        private final String destination;
        // Delivery route distance in kilometers (must be > 0)
        private final double distanceKm;
        // Package weight in kilograms (must be >= 0)
        private final double packageWeight;
        // Requested shipping priority (EXPRESS or STANDARD)
        private final DeliveryPriority priority;
        // Standard base shipping charge (must be >= 0)
        private final double baseCharge;

        // Constructor validating all delivery properties
        public Delivery(String deliveryId, String destination, double distanceKm,
                        double packageWeight, DeliveryPriority priority, double baseCharge) {
            // Ensure delivery ID is valid
            if (deliveryId == null || deliveryId.trim().isEmpty()) {
                throw new IllegalArgumentException("Delivery ID must not be null or empty.");
            }
            // Ensure destination is valid
            if (destination == null || destination.trim().isEmpty()) {
                throw new IllegalArgumentException("Destination must not be null or empty.");
            }
            // Ensure route distance is strictly positive
            if (distanceKm <= 0) {
                throw new IllegalArgumentException("Distance must be greater than 0: " + distanceKm);
            }
            // Ensure package weight is non-negative
            if (packageWeight < 0) {
                throw new IllegalArgumentException("Package weight cannot be negative: " + packageWeight);
            }
            // Ensure priority is provided
            if (priority == null) {
                throw new IllegalArgumentException("Delivery priority must not be null.");
            }
            // Ensure base charge is non-negative
            if (baseCharge < 0) {
                throw new IllegalArgumentException("Base charge cannot be negative: " + baseCharge);
            }

            // Assign validated fields
            this.deliveryId = deliveryId.trim();
            this.destination = destination.trim();
            this.distanceKm = distanceKm;
            this.packageWeight = packageWeight;
            this.priority = priority;
            this.baseCharge = baseCharge;
        }

        // Getter for delivery ID
        public String getDeliveryId() {
            return deliveryId;
        }

        // Getter for destination
        public String getDestination() {
            return destination;
        }

        // Getter for distance in kilometers
        public double getDistanceKm() {
            return distanceKm;
        }

        // Getter for package weight in kilograms
        public double getPackageWeight() {
            return packageWeight;
        }

        // Getter for delivery priority
        public DeliveryPriority getPriority() {
            return priority;
        }

        // Getter for base charge
        public double getBaseCharge() {
            return baseCharge;
        }
    }

    public static void main(String[] args) {
        // Predicate identifying EXPRESS priority deliveries
        Predicate<Delivery> isExpress =
                delivery -> delivery.getPriority() == DeliveryPriority.EXPRESS;

        // Predicate identifying FREE deliveries (distance < 10 km AND weight < 5 kg)
        Predicate<Delivery> isFreeDelivery =
                delivery -> delivery.getDistanceKm() < 10.0 && delivery.getPackageWeight() < 5.0;

        // Function computing the final delivery charge based on free and express rules
        Function<Delivery, Double> calculateFinalCharge = delivery -> {
            // Free delivery rule overrides both EXPRESS and STANDARD pricing
            if (isFreeDelivery.test(delivery)) {
                return 0.0;
            }
            // EXPRESS deliveries incur a 1.5x multiplier on base charge
            if (isExpress.test(delivery)) {
                return 1.5 * delivery.getBaseCharge();
            }
            // STANDARD deliveries pay the unmodified base charge
            return delivery.getBaseCharge();
        };

        // Comparator placing EXPRESS first (0 before 1), then shortest distance first
        Comparator<Delivery> routePriorityComparator = Comparator
                .comparingInt((Delivery d) -> isExpress.test(d) ? 0 : 1)
                .thenComparingDouble(Delivery::getDistanceKm);

        // Supplier dynamically generating unique DSP-XXXX dispatch confirmation references
        Supplier<String> dispatchCodeSupplier = () ->
                "DSP-" + UUID.randomUUID().toString().replace("-", "").substring(0, 4).toUpperCase();

        // Original unsorted list of incoming deliveries (must remain unmodified)
        List<Delivery> originalDeliveries = Arrays.asList(
                new Delivery("D101", "Pune Hub", 20.0, 10.0, DeliveryPriority.STANDARD, 120.0),
                new Delivery("D102", "Mumbai Central", 12.0, 6.0, DeliveryPriority.EXPRESS, 120.0),
                new Delivery("D103", "Thane West", 8.0, 3.0, DeliveryPriority.STANDARD, 120.0),
                new Delivery("D104", "Andheri East", 5.0, 2.0, DeliveryPriority.EXPRESS, 120.0),
                new Delivery("D105", "Navi Mumbai", 10.0, 4.0, DeliveryPriority.EXPRESS, 100.0),
                new Delivery("D106", "Bandra", 6.0, 5.0, DeliveryPriority.STANDARD, 100.0)
        );

        // Produce a new prioritized list via Stream sorting without mutating originalDeliveries
        List<Delivery> prioritizedDeliveries = originalDeliveries.stream()
                .sorted(routePriorityComparator)
                .collect(Collectors.toList());

        // Print the prioritized dispatch schedule with dynamically generated codes
        System.out.println("=== Prioritized Delivery Dispatch Schedule ===");
        prioritizedDeliveries.stream()
                .map(delivery -> {
                    // Compute final shipping charge for this delivery
                    double charge = calculateFinalCharge.apply(delivery);
                    // Format charge label as FREE when zero, otherwise numeric amount
                    String chargeLabel = isFreeDelivery.test(delivery)
                            ? "FREE (0.0)"
                            : String.format("%.1f", charge);
                    // Generate a fresh confirmation code for each dispatched shipment
                    String dispatchRef = dispatchCodeSupplier.get();

                    return String.format(
                            "%s | %-14s | %-8s | %5.1f KM | %4.1f KG | Charge: %-10s | Ref: %s",
                            delivery.getDeliveryId(),
                            delivery.getDestination(),
                            delivery.getPriority(),
                            delivery.getDistanceKm(),
                            delivery.getPackageWeight(),
                            chargeLabel,
                            dispatchRef
                    );
                })
                .forEach(System.out::println);

        // Verify that the original list order was not mutated during prioritization
        System.out.println("\n=== Original List Order Verification (Unmodified) ===");
        String originalOrder = originalDeliveries.stream()
                .map(Delivery::getDeliveryId)
                .collect(Collectors.joining(" -> "));
        String sortedOrder = prioritizedDeliveries.stream()
                .map(Delivery::getDeliveryId)
                .collect(Collectors.joining(" -> "));

        System.out.println("Original Order   : " + originalOrder);
        System.out.println("Prioritized Order: " + sortedOrder);
    }
}
