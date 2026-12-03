package FunctionalInterfaces.CodingChallenges;

/*
Q10 (Hard - Aviation): Intelligent Flight Disruption and Passenger Reallocation System
Build a 6-stage flight disruption recovery and passenger reallocation engine using Java 8 functional interfaces
with immutable Passenger/Flight models and a separate thread-safe SeatAllocationTracker (AtomicInteger):
- Stage 1 (@FunctionalInterface PassengerPriorityPolicy + Comparator): Priority score FIRST=100, BUSINESS=70,
  ECONOMY=40, +30 connecting flight, +20 cancelled within 2 hours; sort descending by priority.
- Stage 2 (@FunctionalInterface FlightMatcher): Match same source/destination, not original cancelled flight,
  ACTIVE status, departure > currentTime, delay <= maxAcceptableDelayMinutes, arrival <= maxAcceptableArrival.
- Stage 3 (BiPredicate<Passenger, Flight>): Verify remaining seats > 0 and checkedInBags <= maxBaggageCapacity.
- Stage 4 (Function + BinaryOperator): Find suitable flights and select best (earliest arrival -> earliest departure
  -> highest remaining seats).
- Stage 5 (BiFunction<Passenger, Flight, Optional<Reallocation>>): Thread-safe seat reservation using AtomicInteger
  compareAndSet and processed-passenger guard so seats never go negative and no passenger is assigned twice.
- Stage 6 (Supplier<String> + Stream API/Collectors): Generate unique reallocation references and print
  FLIGHT DISRUPTION REPORT and FLIGHT CAPACITY SUMMARY across 20 affected passengers.

Hint =>
1. Keep Passenger, Flight, and Reallocation immutable; store mutable seat counters in a separate SeatAllocationTracker.
2. Implement Stage 1 priority scoring and descending sort via Comparator<Passenger>.
3. Filter eligible flights with Stage 2 FlightMatcher and Stage 3 BiPredicate<Passenger, Flight>.
4. Pick the optimal flight via Stage 4 Function and BinaryOperator<Flight>.
5. Reserve seats atomically in Stage 5 and aggregate final reports in Stage 6 using Stream API & Collectors.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Q10_FlightDisruptionReallocation {

    // Stage 1 custom functional interface for computing passenger reallocation priority
    @FunctionalInterface
    interface PassengerPriorityPolicy {
        int calculatePriority(Passenger passenger);
    }

    // Stage 2 custom functional interface for route, status, and schedule compatibility
    @FunctionalInterface
    interface FlightMatcher {
        boolean matches(Passenger passenger, Flight flight);
    }

    // Ticket cabin tiers with base priority weights
    enum TicketCategory {
        FIRST(100),
        BUSINESS(70),
        ECONOMY(40);

        private final int baseScore;

        TicketCategory(int baseScore) {
            this.baseScore = baseScore;
        }

        public int getBaseScore() {
            return baseScore;
        }
    }

    // Operational states of a flight
    enum FlightStatus {
        ACTIVE,
        CANCELLED,
        DELAYED
    }

    // Reallocation outcome status
    enum ReallocationStatus {
        REALLOCATED,
        MANUAL_ASSISTANCE
    }

    // Immutable passenger record
    static final class Passenger {
        private final String passengerId;
        private final String originalFlightId;
        private final String source;
        private final String destination;
        private final LocalDateTime departureTime;
        private final LocalDateTime arrivalTime;
        private final TicketCategory ticketCategory;
        private final boolean connectingFlight;
        private final boolean cancelledWithinTwoHours;
        private final int checkedInBags;
        private final long maxAcceptableDelayMinutes;
        private final LocalDateTime maxAcceptableArrival;

        public Passenger(String passengerId, String originalFlightId, String source, String destination,
                         LocalDateTime departureTime, LocalDateTime arrivalTime, TicketCategory ticketCategory,
                         boolean connectingFlight, boolean cancelledWithinTwoHours, int checkedInBags,
                         long maxAcceptableDelayMinutes, LocalDateTime maxAcceptableArrival) {
            this.passengerId = passengerId;
            this.originalFlightId = originalFlightId;
            this.source = source;
            this.destination = destination;
            this.departureTime = departureTime;
            this.arrivalTime = arrivalTime;
            this.ticketCategory = ticketCategory;
            this.connectingFlight = connectingFlight;
            this.cancelledWithinTwoHours = cancelledWithinTwoHours;
            this.checkedInBags = checkedInBags;
            this.maxAcceptableDelayMinutes = maxAcceptableDelayMinutes;
            this.maxAcceptableArrival = maxAcceptableArrival;
        }

        public String getPassengerId() {
            return passengerId;
        }

        public String getOriginalFlightId() {
            return originalFlightId;
        }

        public String getSource() {
            return source;
        }

        public String getDestination() {
            return destination;
        }

        public LocalDateTime getDepartureTime() {
            return departureTime;
        }

        public LocalDateTime getArrivalTime() {
            return arrivalTime;
        }

        public TicketCategory getTicketCategory() {
            return ticketCategory;
        }

        public boolean hasConnectingFlight() {
            return connectingFlight;
        }

        public boolean isCancelledWithinTwoHours() {
            return cancelledWithinTwoHours;
        }

        public int getCheckedInBags() {
            return checkedInBags;
        }

        public long getMaxAcceptableDelayMinutes() {
            return maxAcceptableDelayMinutes;
        }

        public LocalDateTime getMaxAcceptableArrival() {
            return maxAcceptableArrival;
        }
    }

    // Immutable flight record (seat mutations are isolated inside SeatAllocationTracker)
    static final class Flight {
        private final String flightId;
        private final String source;
        private final String destination;
        private final LocalDateTime departureTime;
        private final LocalDateTime arrivalTime;
        private final int initialAvailableSeats;
        private final int maxBaggageCapacity;
        private final FlightStatus status;

        public Flight(String flightId, String source, String destination, LocalDateTime departureTime,
                      LocalDateTime arrivalTime, int initialAvailableSeats, int maxBaggageCapacity,
                      FlightStatus status) {
            this.flightId = flightId;
            this.source = source;
            this.destination = destination;
            this.departureTime = departureTime;
            this.arrivalTime = arrivalTime;
            this.initialAvailableSeats = initialAvailableSeats;
            this.maxBaggageCapacity = maxBaggageCapacity;
            this.status = status;
        }

        public String getFlightId() {
            return flightId;
        }

        public String getSource() {
            return source;
        }

        public String getDestination() {
            return destination;
        }

        public LocalDateTime getDepartureTime() {
            return departureTime;
        }

        public LocalDateTime getArrivalTime() {
            return arrivalTime;
        }

        public int getInitialAvailableSeats() {
            return initialAvailableSeats;
        }

        public int getMaxBaggageCapacity() {
            return maxBaggageCapacity;
        }

        public FlightStatus getStatus() {
            return status;
        }
    }

    // Immutable reallocation outcome record
    static final class Reallocation {
        private final String reference;
        private final String passengerId;
        private final String originalFlightId;
        private final int priorityScore;
        private final String alternativeFlightId;
        private final ReallocationStatus status;

        public Reallocation(String reference, String passengerId, String originalFlightId,
                            int priorityScore, String alternativeFlightId, ReallocationStatus status) {
            this.reference = reference;
            this.passengerId = passengerId;
            this.originalFlightId = originalFlightId;
            this.priorityScore = priorityScore;
            this.alternativeFlightId = alternativeFlightId;
            this.status = status;
        }

        public String getReference() {
            return reference;
        }

        public String getPassengerId() {
            return passengerId;
        }

        public String getOriginalFlightId() {
            return originalFlightId;
        }

        public int getPriorityScore() {
            return priorityScore;
        }

        public String getAlternativeFlightId() {
            return alternativeFlightId;
        }

        public ReallocationStatus getStatus() {
            return status;
        }
    }

    // Thread-safe seat tracker maintaining AtomicInteger counters outside immutable Flight objects
    static final class SeatAllocationTracker {
        private final Map<String, AtomicInteger> remainingSeatsByFlight = new ConcurrentHashMap<>();
        private final Map<String, AtomicInteger> allocatedSeatsByFlight = new ConcurrentHashMap<>();
        private final Set<String> assignedPassengers = ConcurrentHashMap.newKeySet();

        public SeatAllocationTracker(List<Flight> flights) {
            // Initialize atomic seat counters for every flight
            flights.forEach(f -> {
                remainingSeatsByFlight.put(f.getFlightId(), new AtomicInteger(Math.max(0, f.getInitialAvailableSeats())));
                allocatedSeatsByFlight.put(f.getFlightId(), new AtomicInteger(0));
            });
        }

        public int getRemainingSeats(String flightId) {
            AtomicInteger counter = remainingSeatsByFlight.get(flightId);
            return counter == null ? 0 : counter.get();
        }

        public int getAllocatedSeats(String flightId) {
            AtomicInteger counter = allocatedSeatsByFlight.get(flightId);
            return counter == null ? 0 : counter.get();
        }

        public boolean isPassengerAlreadyAssigned(String passengerId) {
            return assignedPassengers.contains(passengerId);
        }

        // Atomically reserve one seat for a passenger; ensures seats never go negative and no double assignment
        public boolean tryReserveSeat(String passengerId, String flightId) {
            // Atomically claim the passenger so they cannot be processed/assigned twice
            if (!assignedPassengers.add(passengerId)) {
                return false;
            }
            AtomicInteger remaining = remainingSeatsByFlight.get(flightId);
            if (remaining == null) {
                assignedPassengers.remove(passengerId);
                return false;
            }
            // CAS loop decrements remaining seats only if strictly > 0
            while (true) {
                int current = remaining.get();
                if (current <= 0) {
                    // Roll back passenger claim if seat became unavailable
                    assignedPassengers.remove(passengerId);
                    return false;
                }
                if (remaining.compareAndSet(current, current - 1)) {
                    allocatedSeatsByFlight.get(flightId).incrementAndGet();
                    return true;
                }
            }
        }
    }

    // Build 20 affected sample passengers from cancelled flight AI301 (DEL -> BOM)
    private static List<Passenger> buildSamplePassengers(LocalDateTime origDep, LocalDateTime origArr) {
        return Collections.unmodifiableList(Arrays.asList(
                new Passenger("P001", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.FIRST, true, true, 2, 240, origArr.plusHours(5)),
                new Passenger("P002", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.FIRST, false, true, 3, 240, origArr.plusHours(5)),
                new Passenger("P003", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.FIRST, true, false, 2, 180, origArr.plusHours(4)),
                new Passenger("P004", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.BUSINESS, true, true, 2, 240, origArr.plusHours(5)),
                new Passenger("P005", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.BUSINESS, true, true, 3, 240, origArr.plusHours(5)),
                new Passenger("P006", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.BUSINESS, false, true, 2, 180, origArr.plusHours(4)),
                new Passenger("P007", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.BUSINESS, true, false, 1, 240, origArr.plusHours(5)),
                new Passenger("P008", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.BUSINESS, false, false, 2, 240, origArr.plusHours(5)),
                new Passenger("P009", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.ECONOMY, true, true, 2, 240, origArr.plusHours(5)),
                new Passenger("P010", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.ECONOMY, true, true, 1, 240, origArr.plusHours(5)),
                new Passenger("P011", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.ECONOMY, true, true, 4, 240, origArr.plusHours(5)), // 4 bags -> fits AI315 only
                new Passenger("P012", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.ECONOMY, false, true, 2, 240, origArr.plusHours(5)),
                new Passenger("P013", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.ECONOMY, false, true, 2, 90, origArr.plusHours(2)),  // Tight delay/arrival
                new Passenger("P014", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.ECONOMY, true, false, 2, 240, origArr.plusHours(5)),
                new Passenger("P015", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.ECONOMY, false, true, 1, 240, origArr.plusHours(5)),
                new Passenger("P016", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.ECONOMY, false, false, 2, 240, origArr.plusHours(5)),
                new Passenger("P017", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.ECONOMY, false, false, 3, 240, origArr.plusHours(5)),
                new Passenger("P018", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.ECONOMY, false, false, 1, 240, origArr.plusHours(5)),
                new Passenger("P019", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.ECONOMY, false, false, 5, 240, origArr.plusHours(5)), // Exceeds all bag limits
                new Passenger("P020", "AI301", "DEL", "BOM", origDep, origArr, TicketCategory.ECONOMY, false, false, 1, 240, origArr.plusHours(5))
        ));
    }

    public static void main(String[] args) {
        // Reference timestamp when disruption recovery runs (09:00 on 20-Oct-2026)
        LocalDateTime currentTime = LocalDateTime.of(2026, 10, 20, 9, 0);
        LocalDateTime origDeparture = LocalDateTime.of(2026, 10, 20, 10, 0);
        LocalDateTime origArrival = LocalDateTime.of(2026, 10, 20, 12, 15);
        DateTimeFormatter timeFmt = DateTimeFormatter.ofPattern("HH:mm");

        // Define immutable flight inventory including cancelled AI301, active alternatives AI305/AI310/AI315, delayed AI320, and other route AI402
        List<Flight> flights = Collections.unmodifiableList(Arrays.asList(
                new Flight("AI301", "DEL", "BOM", origDeparture, origArrival, 0, 3, FlightStatus.CANCELLED),
                new Flight("AI305", "DEL", "BOM", origDeparture.plusMinutes(60), origArrival.plusMinutes(60), 6, 3, FlightStatus.ACTIVE),
                new Flight("AI310", "DEL", "BOM", origDeparture.plusMinutes(120), origArrival.plusMinutes(120), 5, 2, FlightStatus.ACTIVE),
                new Flight("AI315", "DEL", "BOM", origDeparture.plusMinutes(210), origArrival.plusMinutes(205), 4, 4, FlightStatus.ACTIVE),
                new Flight("AI320", "DEL", "BOM", origDeparture.plusMinutes(90), origArrival.plusMinutes(90), 8, 3, FlightStatus.DELAYED),
                new Flight("AI402", "DEL", "BLR", origDeparture.plusMinutes(45), origArrival.plusMinutes(60), 10, 3, FlightStatus.ACTIVE)
        ));

        // Initialize thread-safe seat tracker outside immutable Flight records
        SeatAllocationTracker seatTracker = new SeatAllocationTracker(flights);

        // Build 20 affected passengers from cancelled flight AI301
        List<Passenger> passengers = buildSamplePassengers(origDeparture, origArrival);

        // Stage 1: Compute passenger priority score (FIRST=100, BUSINESS=70, ECONOMY=40, +30 connecting, +20 <2h cancel)
        PassengerPriorityPolicy priorityPolicy = passenger -> {
            int score = passenger.getTicketCategory().getBaseScore();
            if (passenger.hasConnectingFlight()) {
                score += 30;
            }
            if (passenger.isCancelledWithinTwoHours()) {
                score += 20;
            }
            return score;
        };

        // Stage 1 Comparator: Sort passengers descending by priority score, then ascending by passengerId
        Comparator<Passenger> priorityDescendingComparator = Comparator
                .comparingInt(priorityPolicy::calculatePriority)
                .reversed()
                .thenComparing(Passenger::getPassengerId);

        // Stage 2: Match route, exclude original cancelled flight, require ACTIVE status, future departure, and delay/arrival bounds
        FlightMatcher flightMatcher = (passenger, flight) -> {
            if (!flight.getSource().equalsIgnoreCase(passenger.getSource())
                    || !flight.getDestination().equalsIgnoreCase(passenger.getDestination())) {
                return false;
            }
            if (flight.getFlightId().equals(passenger.getOriginalFlightId())) {
                return false;
            }
            if (flight.getStatus() != FlightStatus.ACTIVE) {
                return false;
            }
            if (!flight.getDepartureTime().isAfter(currentTime)) {
                return false;
            }
            long delayMinutes = Math.max(0L, Duration.between(passenger.getDepartureTime(), flight.getDepartureTime()).toMinutes());
            if (delayMinutes > passenger.getMaxAcceptableDelayMinutes()) {
                return false;
            }
            return !flight.getArrivalTime().isAfter(passenger.getMaxAcceptableArrival());
        };

        // Stage 3: Verify seat availability (> 0) and baggage capacity compatibility
        BiPredicate<Passenger, Flight> capacityAndBaggageFilter = (passenger, flight) ->
                seatTracker.getRemainingSeats(flight.getFlightId()) > 0
                        && passenger.getCheckedInBags() <= flight.getMaxBaggageCapacity();

        // Stage 4a: Find all suitable alternative flights for a given passenger
        Function<Passenger, List<Flight>> findSuitableFlights = passenger -> flights.stream()
                .filter(flight -> flightMatcher.matches(passenger, flight))
                .filter(flight -> capacityAndBaggageFilter.test(passenger, flight))
                .collect(Collectors.toList());

        // Stage 4b: BinaryOperator selecting the best flight (earliest arrival -> earliest departure -> highest remaining seats)
        Comparator<Flight> bestFlightComparator = Comparator
                .comparing(Flight::getArrivalTime)
                .thenComparing(Flight::getDepartureTime)
                .thenComparing(Comparator.comparingInt((Flight f) -> seatTracker.getRemainingSeats(f.getFlightId())).reversed())
                .thenComparing(Flight::getFlightId);

        BinaryOperator<Flight> bestFlightSelector = (f1, f2) ->
                bestFlightComparator.compare(f1, f2) <= 0 ? f1 : f2;

        // Stage 6 Supplier: Generate unique, thread-safe reallocation reference IDs
        AtomicInteger referenceSequence = new AtomicInteger(1000);
        Supplier<String> referenceGenerator = () -> "REALLOC-" + referenceSequence.incrementAndGet();

        // Stage 5: Perform thread-safe seat decrement and build Optional<Reallocation>
        BiFunction<Passenger, Flight, Optional<Reallocation>> seatAllocator = (passenger, flight) -> {
            if (flight == null) {
                return Optional.empty();
            }
            boolean reserved = seatTracker.tryReserveSeat(passenger.getPassengerId(), flight.getFlightId());
            if (!reserved) {
                return Optional.empty();
            }
            return Optional.of(new Reallocation(
                    referenceGenerator.get(),
                    passenger.getPassengerId(),
                    passenger.getOriginalFlightId(),
                    priorityPolicy.calculatePriority(passenger),
                    flight.getFlightId(),
                    ReallocationStatus.REALLOCATED
            ));
        };

        // Execute Stages 1-5 in priority order to reallocate all 20 affected passengers
        List<Reallocation> reallocations = passengers.stream()
                .sorted(priorityDescendingComparator)
                .map(passenger -> {
                    // Find suitable flights and pick the best available alternative via BinaryOperator
                    List<Flight> candidates = findSuitableFlights.apply(passenger);
                    Optional<Flight> bestFlight = candidates.stream().reduce(bestFlightSelector);

                    // Attempt atomic reservation on the best flight, falling back to MANUAL_ASSISTANCE if none available
                    Optional<Reallocation> allocation = bestFlight
                            .flatMap(flight -> seatAllocator.apply(passenger, flight));

                    return allocation.orElseGet(() -> new Reallocation(
                            referenceGenerator.get(),
                            passenger.getPassengerId(),
                            passenger.getOriginalFlightId(),
                            priorityPolicy.calculatePriority(passenger),
                            "N/A",
                            ReallocationStatus.MANUAL_ASSISTANCE
                    ));
                })
                .collect(Collectors.toList());

        // Verify duplicate passenger guard: attempting to reallocate P001 a second time must return Optional.empty()
        Optional<Reallocation> duplicateAttempt = seatAllocator.apply(passengers.get(0), flights.get(1));

        // Stage 6: Partition reallocations via Stream API & Collectors into successful vs manual assistance
        Map<ReallocationStatus, List<Reallocation>> groupedByStatus = reallocations.stream()
                .collect(Collectors.groupingBy(Reallocation::getStatus));

        List<Reallocation> successfulList = groupedByStatus.getOrDefault(ReallocationStatus.REALLOCATED, Collections.emptyList());
        List<Reallocation> manualList = groupedByStatus.getOrDefault(ReallocationStatus.MANUAL_ASSISTANCE, Collections.emptyList());

        // Print Flight Disruption Report
        System.out.println("========== FLIGHT DISRUPTION REPORT ==========");
        System.out.printf("%-13s %-6s %-8s %8s %-10s %-18s%n",
                "Reference", "PaxID", "OrigFlt", "Priority", "AltFlight", "Status");
        System.out.println("---------------------------------------------------------------------");
        reallocations.forEach(r -> System.out.printf("%-13s %-6s %-8s %8d %-10s %-18s%n",
                r.getReference(),
                r.getPassengerId(),
                r.getOriginalFlightId(),
                r.getPriorityScore(),
                r.getAlternativeFlightId(),
                r.getStatus()));

        System.out.println("\nTotal Affected Passengers : " + passengers.size());
        System.out.println("Successfully Reallocated  : " + successfulList.size());
        System.out.println("Manual Assistance Needed  : " + manualList.size() + " -> "
                + manualList.stream().map(Reallocation::getPassengerId).collect(Collectors.toList()));
        System.out.println("Duplicate P001 Guard Check: "
                + (!duplicateAttempt.isPresent() ? "PASSED (blocked second assignment)" : "FAILED"));

        // Print Flight Capacity Summary (initial, allocated, remaining seats per flight)
        System.out.println("\n========== FLIGHT CAPACITY SUMMARY ==========");
        System.out.printf("%-8s %-9s %-6s %-6s %-10s %8s %9s %9s %7s%n",
                "Flight", "Route", "Dep", "Arr", "Status", "Initial", "Allocated", "Remaining", "MaxBags");
        System.out.println("--------------------------------------------------------------------------------");
        flights.forEach(f -> {
            int initial = f.getInitialAvailableSeats();
            int allocated = seatTracker.getAllocatedSeats(f.getFlightId());
            int remaining = seatTracker.getRemainingSeats(f.getFlightId());
            System.out.printf("%-8s %-9s %-6s %-6s %-10s %8d %9d %9d %7d%n",
                    f.getFlightId(),
                    f.getSource() + "->" + f.getDestination(),
                    f.getDepartureTime().format(timeFmt),
                    f.getArrivalTime().format(timeFmt),
                    f.getStatus(),
                    initial,
                    allocated,
                    remaining,
                    f.getMaxBaggageCapacity());
        });
    }
}
