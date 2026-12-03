package DateAndTime.CodingChallenges;

/*
Problem 10 (Hard): Smart Railway Reservation & Multi-Train Journey Planner
Concepts: LocalDateTime, Duration, Comparator, List, Recursive DFS Route Finding

Write a Java program using the Java 8 Date & Time API to validate multi-train railway journeys,
calculate travel and station layover durations, and automatically discover the fastest valid
connecting route across a network of candidate train schedules.
- TrainSchedule model: unique trainNumber, trainName, non-empty departureStation & arrivalStation,
  LocalDateTime departureTime and arrivalTime (arrivalTime > departureTime). Max 10 trains per journey.
- Route validation rules:
  * First train must depart from the requested source station.
  * Each connecting train must depart from the previous train's arrival station.
  * Final train must arrive at the requested destination station.
  * Every station waiting gap must be between 30 minutes and 6 hours inclusive (30 <= minutes <= 360).
  * All train numbers in a route must be unique.
- Compute individual train durations, station waiting times, total train duration, total waiting time,
  and total elapsed journey duration.
- Additional Challenge: Implement a recursive DFS route finder that discovers all valid connecting
  routes from a pool of candidate trains and selects the fastest route (shortest total elapsed duration,
  tie-breaking by fewest train changes).

Hint =>
1. Create an immutable TrainSchedule class validating non-empty stations and arrivalTime.isAfter(departureTime).
2. Validate route continuity (station chaining), uniqueness of train numbers, and [30 min, 6 hrs] connection gaps.
3. Sum individual Duration.between(dep, arr) for total train time and gaps for total waiting time.
4. Implement a recursive DFS method tracking visited stations to prevent cycles while enforcing connection rules.
5. Sort discovered valid routes by total elapsed Duration, then by number of legs (train changes).
6. Demonstrate the sample Kolkata->Mumbai itinerary, the DFS fastest-route finder, and boundary/invalid test cases.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class Q10_RailwayMultiTrainJourneyPlanner {

    // Maximum number of trains permitted in a single multi-train journey
    private static final int MAX_TRAINS = 10;

    // Minimum and maximum allowed waiting gap between connecting trains (30 min to 6 hours inclusive)
    private static final long MIN_WAIT_SECONDS = 30L * 60L;
    private static final long MAX_WAIT_SECONDS = 6L * 3600L;

    // Formatters for itinerary printing
    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm", Locale.ENGLISH);
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH);

    // Immutable model representing a single scheduled train leg
    public static final class TrainSchedule {
        private final String trainNumber;
        private final String trainName;
        private final String departureStation;
        private final String arrivalStation;
        private final LocalDateTime departureTime;
        private final LocalDateTime arrivalTime;

        public TrainSchedule(
                String trainNumber,
                String trainName,
                String departureStation,
                String arrivalStation,
                LocalDateTime departureTime,
                LocalDateTime arrivalTime) {
            // Validate required non-blank text fields
            if (trainNumber == null || trainNumber.trim().isEmpty()) {
                throw new IllegalArgumentException("Train number cannot be null or empty.");
            }
            if (trainName == null || trainName.trim().isEmpty()) {
                throw new IllegalArgumentException("Train name cannot be null or empty.");
            }
            if (departureStation == null || departureStation.trim().isEmpty()
                    || arrivalStation == null || arrivalStation.trim().isEmpty()) {
                throw new IllegalArgumentException("Departure and arrival stations must not be empty.");
            }
            if (departureStation.trim().equalsIgnoreCase(arrivalStation.trim())) {
                throw new IllegalArgumentException(
                        "Train " + trainNumber + ": Departure and arrival stations cannot be identical.");
            }
            // Validate temporal ordering: arrival must be strictly after departure
            if (departureTime == null || arrivalTime == null || !arrivalTime.isAfter(departureTime)) {
                throw new IllegalArgumentException(
                        "Train " + trainNumber + ": Arrival time must be strictly after departure time.");
            }

            this.trainNumber = trainNumber.trim();
            this.trainName = trainName.trim();
            this.departureStation = departureStation.trim();
            this.arrivalStation = arrivalStation.trim();
            this.departureTime = departureTime;
            this.arrivalTime = arrivalTime;
        }

        public String getTrainNumber() {
            return trainNumber;
        }

        public String getTrainName() {
            return trainName;
        }

        public String getDepartureStation() {
            return departureStation;
        }

        public String getArrivalStation() {
            return arrivalStation;
        }

        public LocalDateTime getDepartureTime() {
            return departureTime;
        }

        public LocalDateTime getArrivalTime() {
            return arrivalTime;
        }

        // Returns exact travel duration of this train leg
        public Duration getTravelDuration() {
            return Duration.between(departureTime, arrivalTime);
        }
    }

    // Immutable model representing a validated multi-train journey summary
    public static final class JourneyPlan {
        private final String passengerName;
        private final String sourceStation;
        private final String destinationStation;
        private final LocalDate journeyDate;
        private final List<TrainSchedule> legs;
        private final List<Duration> waitingDurations;
        private final Duration totalTrainDuration;
        private final Duration totalWaitingDuration;
        private final Duration totalJourneyDuration;

        public JourneyPlan(
                String passengerName,
                String sourceStation,
                String destinationStation,
                LocalDate journeyDate,
                List<TrainSchedule> legs,
                List<Duration> waitingDurations,
                Duration totalTrainDuration,
                Duration totalWaitingDuration,
                Duration totalJourneyDuration) {
            this.passengerName = passengerName;
            this.sourceStation = sourceStation;
            this.destinationStation = destinationStation;
            this.journeyDate = journeyDate;
            this.legs = Collections.unmodifiableList(new ArrayList<>(legs));
            this.waitingDurations = Collections.unmodifiableList(new ArrayList<>(waitingDurations));
            this.totalTrainDuration = totalTrainDuration;
            this.totalWaitingDuration = totalWaitingDuration;
            this.totalJourneyDuration = totalJourneyDuration;
        }

        public List<TrainSchedule> getLegs() {
            return legs;
        }

        public Duration getTotalTrainDuration() {
            return totalTrainDuration;
        }

        public Duration getTotalWaitingDuration() {
            return totalWaitingDuration;
        }

        public Duration getTotalJourneyDuration() {
            return totalJourneyDuration;
        }

        public int getTrainChanges() {
            return Math.max(0, legs.size() - 1);
        }
    }

    // Checks whether a connection gap between two trains falls within [30 minutes, 6 hours] inclusive
    public static boolean isValidConnectionGap(LocalDateTime previousArrival, LocalDateTime nextDeparture) {
        if (nextDeparture.isBefore(previousArrival)) {
            return false;
        }
        long waitSeconds = Duration.between(previousArrival, nextDeparture).getSeconds();
        return waitSeconds >= MIN_WAIT_SECONDS && waitSeconds <= MAX_WAIT_SECONDS;
    }

    // Validates a complete sequence of connecting trains and builds a JourneyPlan
    public static JourneyPlan validateAndPlanJourney(
            String passengerName,
            String sourceStation,
            String destinationStation,
            LocalDate journeyDate,
            List<TrainSchedule> legs) {
        if (passengerName == null || passengerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Passenger name cannot be empty.");
        }
        if (sourceStation == null || sourceStation.trim().isEmpty()
                || destinationStation == null || destinationStation.trim().isEmpty()) {
            throw new IllegalArgumentException("Source and destination stations cannot be empty.");
        }
        if (legs == null || legs.isEmpty()) {
            throw new IllegalArgumentException("Journey must contain at least one train.");
        }
        // Enforce maximum 10 trains per journey
        if (legs.size() > MAX_TRAINS) {
            throw new IllegalArgumentException(
                    "Journey exceeds maximum allowed limit of " + MAX_TRAINS + " trains.");
        }

        // Verify first train departs from sourceStation
        TrainSchedule first = legs.get(0);
        if (!first.getDepartureStation().equalsIgnoreCase(sourceStation.trim())) {
            throw new IllegalArgumentException(
                    "First train (" + first.getTrainNumber() + ") departs from '" + first.getDepartureStation()
                            + "', expected source station '" + sourceStation + "'.");
        }

        // Verify final train arrives at destinationStation
        TrainSchedule last = legs.get(legs.size() - 1);
        if (!last.getArrivalStation().equalsIgnoreCase(destinationStation.trim())) {
            throw new IllegalArgumentException(
                    "Final train (" + last.getTrainNumber() + ") arrives at '" + last.getArrivalStation()
                            + "', expected destination station '" + destinationStation + "'.");
        }

        // Track unique train numbers and accumulate durations
        Set<String> usedTrainNumbers = new HashSet<>();
        List<Duration> waitingDurations = new ArrayList<>();
        Duration totalTrainDuration = Duration.ZERO;
        Duration totalWaitingDuration = Duration.ZERO;

        for (int i = 0; i < legs.size(); i++) {
            TrainSchedule current = legs.get(i);

            // Reject duplicate train numbers within the same journey
            if (!usedTrainNumbers.add(current.getTrainNumber())) {
                throw new IllegalArgumentException(
                        "Duplicate train number detected in itinerary: " + current.getTrainNumber());
            }

            // Accumulate travel duration for this leg
            totalTrainDuration = totalTrainDuration.plus(current.getTravelDuration());

            // Validate connection station continuity and waiting gap against previous train
            if (i > 0) {
                TrainSchedule previous = legs.get(i - 1);
                // Ensure connecting train departs from previous arrival station
                if (!previous.getArrivalStation().equalsIgnoreCase(current.getDepartureStation())) {
                    throw new IllegalArgumentException(
                            "Station mismatch between Train " + previous.getTrainNumber()
                                    + " (arrives " + previous.getArrivalStation() + ") and Train "
                                    + current.getTrainNumber() + " (departs " + current.getDepartureStation() + ").");
                }
                // Calculate exact connection wait duration
                Duration wait = Duration.between(previous.getArrivalTime(), current.getDepartureTime());
                if (wait.isNegative() || !isValidConnectionGap(previous.getArrivalTime(), current.getDepartureTime())) {
                    throw new IllegalArgumentException(
                            "Invalid connection gap at " + previous.getArrivalStation() + " ("
                                    + formatDuration(wait) + "). Gap must be between 30 Minutes and 6 Hours inclusive.");
                }
                waitingDurations.add(wait);
                totalWaitingDuration = totalWaitingDuration.plus(wait);
            }
        }

        // Compute total elapsed journey duration from first departure to final arrival
        Duration totalElapsedDuration = Duration.between(first.getDepartureTime(), last.getArrivalTime());

        return new JourneyPlan(
                passengerName.trim(),
                sourceStation.trim(),
                destinationStation.trim(),
                journeyDate != null ? journeyDate : first.getDepartureTime().toLocalDate(),
                legs,
                waitingDurations,
                totalTrainDuration,
                totalWaitingDuration,
                totalElapsedDuration);
    }

    // Additional Challenge: Recursive DFS route finder discovering all valid connecting routes
    public static List<JourneyPlan> findAllValidRoutes(
            String passengerName,
            String sourceStation,
            String destinationStation,
            LocalDate journeyDate,
            List<TrainSchedule> candidatePool) {
        // Validate unique train numbers in the candidate pool
        Set<String> poolTrainNumbers = new HashSet<>();
        for (TrainSchedule train : candidatePool) {
            if (!poolTrainNumbers.add(train.getTrainNumber())) {
                throw new IllegalArgumentException(
                        "Candidate train pool contains duplicate train number: " + train.getTrainNumber());
            }
        }

        List<JourneyPlan> discoveredRoutes = new ArrayList<>();
        List<TrainSchedule> currentPath = new ArrayList<>();
        Set<String> visitedStations = new HashSet<>();
        // Mark source station as visited to avoid cycles returning to origin
        visitedStations.add(sourceStation.trim().toLowerCase(Locale.ENGLISH));

        // Launch recursive DFS exploration
        dfsExplore(
                passengerName,
                sourceStation.trim(),
                destinationStation.trim(),
                journeyDate,
                sourceStation.trim(),
                candidatePool,
                currentPath,
                visitedStations,
                discoveredRoutes);

        // Sort routes by fastest total elapsed duration, tie-breaking by fewest train changes, then earliest arrival
        discoveredRoutes.sort(
                Comparator.comparing(JourneyPlan::getTotalJourneyDuration)
                        .thenComparingInt(JourneyPlan::getTrainChanges)
                        .thenComparing(plan -> plan.getLegs().get(plan.getLegs().size() - 1).getArrivalTime()));

        return discoveredRoutes;
    }

    // Recursive DFS helper exploring valid connecting train sequences
    private static void dfsExplore(
            String passengerName,
            String sourceStation,
            String destinationStation,
            LocalDate journeyDate,
            String currentStation,
            List<TrainSchedule> pool,
            List<TrainSchedule> currentPath,
            Set<String> visitedStations,
            List<JourneyPlan> results) {
        // Base case: reached destination station with at least one leg
        if (!currentPath.isEmpty() && currentStation.equalsIgnoreCase(destinationStation)) {
            results.add(validateAndPlanJourney(
                    passengerName, sourceStation, destinationStation, journeyDate, currentPath));
            return;
        }
        // Stop expanding if maximum train count per journey is reached
        if (currentPath.size() >= MAX_TRAINS) {
            return;
        }

        // Inspect every candidate train departing from currentStation
        for (TrainSchedule candidate : pool) {
            // Skip trains not departing from the current station
            if (!candidate.getDepartureStation().equalsIgnoreCase(currentStation)) {
                continue;
            }
            // Skip if next station was already visited in this path (prevents station cycles)
            String nextStationKey = candidate.getArrivalStation().toLowerCase(Locale.ENGLISH);
            if (visitedStations.contains(nextStationKey)) {
                continue;
            }
            // For connecting legs, enforce the [30 min, 6 hours] layover window
            if (!currentPath.isEmpty()) {
                TrainSchedule previousLeg = currentPath.get(currentPath.size() - 1);
                if (!isValidConnectionGap(previousLeg.getArrivalTime(), candidate.getDepartureTime())) {
                    continue;
                }
            }

            // Choose candidate leg and recurse
            currentPath.add(candidate);
            visitedStations.add(nextStationKey);

            dfsExplore(
                    passengerName,
                    sourceStation,
                    destinationStation,
                    journeyDate,
                    candidate.getArrivalStation(),
                    pool,
                    currentPath,
                    visitedStations,
                    results);

            // Backtrack for next branch exploration
            visitedStations.remove(nextStationKey);
            currentPath.remove(currentPath.size() - 1);
        }
    }

    // Formats Duration cleanly (e.g., "30 Hours" or "2 Hours 30 Minutes")
    public static String formatDuration(Duration duration) {
        if (duration.isNegative()) {
            return "-" + formatDuration(duration.abs());
        }
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        if (hours > 0 && minutes > 0) {
            return hours + " Hours " + minutes + " Minutes";
        } else if (hours > 0) {
            return hours + " Hours";
        }
        return minutes + " Minutes";
    }

    // Prints a formatted Journey Itinerary report
    public static void printJourneyItinerary(JourneyPlan plan) {
        System.out.println("========== JOURNEY ITINERARY ==========");
        System.out.println("Passenger          : " + plan.passengerName);
        System.out.println("Route              : " + plan.sourceStation + " -> " + plan.destinationStation);
        System.out.println("Journey Date       : " + plan.journeyDate.format(DATE_FORMATTER));
        System.out.println("Train Legs         :");

        List<TrainSchedule> legs = plan.getLegs();
        for (int i = 0; i < legs.size(); i++) {
            TrainSchedule leg = legs.get(i);
            System.out.printf(
                    "  Leg %d: [%s] %s (%s -> %s)%n"
                            + "         Dep: %s | Arr: %s | Travel: %s%n",
                    i + 1,
                    leg.getTrainNumber(),
                    leg.getTrainName(),
                    leg.getDepartureStation(),
                    leg.getArrivalStation(),
                    leg.getDepartureTime().format(DATE_TIME_FORMATTER),
                    leg.getArrivalTime().format(DATE_TIME_FORMATTER),
                    formatDuration(leg.getTravelDuration()));

            // Print waiting time at transfer station before next leg
            if (i < plan.waitingDurations.size()) {
                System.out.println("         >> Waiting at " + leg.getArrivalStation()
                        + ": " + formatDuration(plan.waitingDurations.get(i)));
            }
        }

        System.out.println("Total Train Time   : " + formatDuration(plan.getTotalTrainDuration()));
        System.out.println("Total Waiting Time : " + formatDuration(plan.getTotalWaitingDuration()));
        System.out.println("Total Journey Time : " + formatDuration(plan.getTotalJourneyDuration()));
        System.out.println("Train Changes      : " + plan.getTrainChanges());
        System.out.println("Journey Status     : COMPLETED");
        System.out.println("=======================================");
    }

    // Helper to test journey validation and capture expected errors cleanly
    private static void runValidationTest(
            String testTitle,
            String source,
            String destination,
            List<TrainSchedule> legs) {
        System.out.println("\n--- " + testTitle + " ---");
        try {
            JourneyPlan plan = validateAndPlanJourney(
                    "Test Passenger", source, destination, LocalDate.of(2026, 12, 2), legs);
            System.out.println("[VALID ROUTE] Train Time: " + formatDuration(plan.getTotalTrainDuration())
                    + " | Waiting: " + formatDuration(plan.getTotalWaitingDuration())
                    + " | Total Elapsed: " + formatDuration(plan.getTotalJourneyDuration()));
        } catch (IllegalArgumentException ex) {
            System.out.println("[VALIDATION ERROR] " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Sample Input: Utkarsh Jain, Kolkata -> Mumbai, 2026-12-02
        System.out.println(">>> SAMPLE INPUT DEMONSTRATION <<<");
        TrainSchedule rajdhani = new TrainSchedule(
                "12301", "Rajdhani Express", "Kolkata", "Delhi",
                LocalDateTime.of(2026, 12, 2, 8, 0),
                LocalDateTime.of(2026, 12, 2, 18, 0));
        TrainSchedule bhopalExp = new TrainSchedule(
                "12155", "Bhopal Express", "Delhi", "Bhopal",
                LocalDateTime.of(2026, 12, 2, 19, 0),
                LocalDateTime.of(2026, 12, 3, 3, 0));
        TrainSchedule goldenTemple = new TrainSchedule(
                "12904", "Golden Temple Mail", "Bhopal", "Mumbai",
                LocalDateTime.of(2026, 12, 3, 4, 0),
                LocalDateTime.of(2026, 12, 3, 16, 0));

        List<TrainSchedule> sampleLegs = new ArrayList<>();
        sampleLegs.add(rajdhani);
        sampleLegs.add(bhopalExp);
        sampleLegs.add(goldenTemple);

        JourneyPlan samplePlan = validateAndPlanJourney(
                "Utkarsh Jain", "Kolkata", "Mumbai", LocalDate.of(2026, 12, 2), sampleLegs);
        printJourneyItinerary(samplePlan);

        // Additional Challenge: Recursive DFS Route Finder selecting the fastest route
        System.out.println("\n>>> ADDITIONAL CHALLENGE: RECURSIVE DFS FASTEST ROUTE FINDER <<<");
        List<TrainSchedule> networkPool = new ArrayList<>();
        // Route 1 (via Delhi -> Bhopal): 32 Hours, 2 train changes
        networkPool.add(rajdhani);
        networkPool.add(bhopalExp);
        networkPool.add(goldenTemple);
        // Route 2 (via Nagpur): 28 Hours, 1 train change (faster!)
        networkPool.add(new TrainSchedule(
                "12860", "Gitanjali Express", "Kolkata", "Nagpur",
                LocalDateTime.of(2026, 12, 2, 9, 0),
                LocalDateTime.of(2026, 12, 2, 23, 0)));
        networkPool.add(new TrainSchedule(
                "12106", "Vidarbha Express", "Nagpur", "Mumbai",
                LocalDateTime.of(2026, 12, 3, 1, 0),
                LocalDateTime.of(2026, 12, 3, 13, 0)));
        // Route 3 (via Nagpur -> Pune): 28 Hours, 2 train changes (ties Route 2 on duration, loses tie-breaker on changes!)
        networkPool.add(new TrainSchedule(
                "12114", "Garib Rath", "Nagpur", "Pune",
                LocalDateTime.of(2026, 12, 3, 0, 30),
                LocalDateTime.of(2026, 12, 3, 9, 30)));
        networkPool.add(new TrainSchedule(
                "12124", "Deccan Queen", "Pune", "Mumbai",
                LocalDateTime.of(2026, 12, 3, 10, 0),
                LocalDateTime.of(2026, 12, 3, 13, 0)));
        // Invalid connection (only 15-minute gap at Nagpur -> DFS must prune this branch)
        networkPool.add(new TrainSchedule(
                "12999", "Impossible Sprinter", "Nagpur", "Mumbai",
                LocalDateTime.of(2026, 12, 2, 23, 15),
                LocalDateTime.of(2026, 12, 3, 8, 0)));

        List<JourneyPlan> allRoutes = findAllValidRoutes(
                "Utkarsh Jain", "Kolkata", "Mumbai", LocalDate.of(2026, 12, 2), networkPool);
        System.out.println("Discovered " + allRoutes.size() + " valid connecting route(s) (sorted fastest first):");
        for (int i = 0; i < allRoutes.size(); i++) {
            JourneyPlan route = allRoutes.get(i);
            StringBuilder chain = new StringBuilder();
            for (int j = 0; j < route.getLegs().size(); j++) {
                if (j > 0) {
                    chain.append(" -> ");
                }
                chain.append(route.getLegs().get(j).getTrainNumber())
                        .append(" (")
                        .append(route.getLegs().get(j).getDepartureStation())
                        .append("-")
                        .append(route.getLegs().get(j).getArrivalStation())
                        .append(")");
            }
            System.out.println("  Option " + (i + 1) + ": " + chain
                    + " | Elapsed: " + formatDuration(route.getTotalJourneyDuration())
                    + " | Changes: " + route.getTrainChanges());
        }
        if (!allRoutes.isEmpty()) {
            System.out.println("\nSelected Fastest Route (Tie-Break: Fewest Train Changes):");
            printJourneyItinerary(allRoutes.get(0));
        }

        // Validation & Boundary Test Suite
        System.out.println("\n>>> VALIDATION & BOUNDARY TEST CASES <<<");

        TrainSchedule baseLeg = new TrainSchedule(
                "20001", "Base Express", "Kolkata", "Delhi",
                LocalDateTime.of(2026, 12, 2, 8, 0),
                LocalDateTime.of(2026, 12, 2, 14, 0));

        // Test 1: 20-minute gap (INVALID: below 30-minute minimum)
        List<TrainSchedule> gap20Min = new ArrayList<>();
        gap20Min.add(baseLeg);
        gap20Min.add(new TrainSchedule(
                "20002", "Tight Connection", "Delhi", "Mumbai",
                LocalDateTime.of(2026, 12, 2, 14, 20),
                LocalDateTime.of(2026, 12, 3, 2, 0)));
        runValidationTest("Test 1: 20-Minute Connection Gap (Invalid < 30m)", "Kolkata", "Mumbai", gap20Min);

        // Test 2: 30-minute gap (VALID lower boundary)
        List<TrainSchedule> gap30Min = new ArrayList<>();
        gap30Min.add(baseLeg);
        gap30Min.add(new TrainSchedule(
                "20003", "Exact 30m Express", "Delhi", "Mumbai",
                LocalDateTime.of(2026, 12, 2, 14, 30),
                LocalDateTime.of(2026, 12, 3, 2, 30)));
        runValidationTest("Test 2: 30-Minute Connection Gap (Valid Boundary)", "Kolkata", "Mumbai", gap30Min);

        // Test 3: 6-hour gap (VALID upper boundary)
        List<TrainSchedule> gap6Hrs = new ArrayList<>();
        gap6Hrs.add(baseLeg);
        gap6Hrs.add(new TrainSchedule(
                "20004", "Exact 6h Express", "Delhi", "Mumbai",
                LocalDateTime.of(2026, 12, 2, 20, 0),
                LocalDateTime.of(2026, 12, 3, 8, 0)));
        runValidationTest("Test 3: 6-Hour Connection Gap (Valid Boundary)", "Kolkata", "Mumbai", gap6Hrs);

        // Test 4: 7-hour gap (INVALID: exceeds 6-hour maximum)
        List<TrainSchedule> gap7Hrs = new ArrayList<>();
        gap7Hrs.add(baseLeg);
        gap7Hrs.add(new TrainSchedule(
                "20005", "Long Wait Express", "Delhi", "Mumbai",
                LocalDateTime.of(2026, 12, 2, 21, 0),
                LocalDateTime.of(2026, 12, 3, 9, 0)));
        runValidationTest("Test 4: 7-Hour Connection Gap (Invalid > 6h)", "Kolkata", "Mumbai", gap7Hrs);

        // Test 5: Station mismatch (INVALID: leg 1 arrives Delhi, leg 2 departs Jaipur)
        List<TrainSchedule> stationMismatch = new ArrayList<>();
        stationMismatch.add(baseLeg);
        stationMismatch.add(new TrainSchedule(
                "20006", "Mismatch Express", "Jaipur", "Mumbai",
                LocalDateTime.of(2026, 12, 2, 16, 0),
                LocalDateTime.of(2026, 12, 3, 4, 0)));
        runValidationTest("Test 5: Station Continuity Mismatch (Invalid)", "Kolkata", "Mumbai", stationMismatch);

        // Test 6: Duplicate train number (INVALID)
        List<TrainSchedule> duplicateTrain = new ArrayList<>();
        duplicateTrain.add(baseLeg);
        duplicateTrain.add(new TrainSchedule(
                "20001", "Duplicate Number Express", "Delhi", "Mumbai",
                LocalDateTime.of(2026, 12, 2, 16, 0),
                LocalDateTime.of(2026, 12, 3, 4, 0)));
        runValidationTest("Test 6: Duplicate Train Number (Invalid)", "Kolkata", "Mumbai", duplicateTrain);

        // Test 7: Invalid train schedule where arrival <= departure
        System.out.println("\n--- Test 7: Arrival Before Departure (Invalid) ---");
        try {
            new TrainSchedule(
                    "20007", "Time Travel Express", "Kolkata", "Mumbai",
                    LocalDateTime.of(2026, 12, 2, 18, 0),
                    LocalDateTime.of(2026, 12, 2, 17, 0));
        } catch (IllegalArgumentException ex) {
            System.out.println("[VALIDATION ERROR] " + ex.getMessage());
        }
    }
}
