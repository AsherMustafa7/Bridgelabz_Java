package DateAndTime.CodingChallenges;

/*
Problem 7 (Medium): International Flight Schedule & Time Zone Converter
Concepts: ZonedDateTime, ZoneId, Instant, Duration, DateTimeFormatter

Write a Java program using the Java 8 Date & Time API to compute accurate international
flight arrival details across IANA time zones (including automatic Daylight Saving Time handling).
- Validate that origin and destination zones are valid IANA ZoneId identifiers (no hardcoded UTC offsets).
- Validate that flight duration is between 30 minutes and 24 hours (1440 minutes) inclusive.
- Construct the departure ZonedDateTime in the origin time zone, convert it to an UTC Instant,
  add the flight Duration, and convert the arrival Instant into the destination ZoneId.
- Compare departure local date and arrival local date to classify arrival as SAME DAY,
  NEXT DAY, or PREVIOUS DAY.

Hint =>
1. Parse origin and destination time zones strictly using ZoneId.of(zoneName).
2. Validate flight duration in total minutes against [30, 1440] before building a Duration object.
3. Combine LocalDateTime and origin ZoneId into a departure ZonedDateTime.
4. Convert departure ZonedDateTime to Instant, add Duration, and call atZone(destinationZone).
5. Compare arrivalZdt.toLocalDate() with departureZdt.toLocalDate() to derive SAME DAY / NEXT DAY / PREVIOUS DAY.
6. Format dates and times clearly with DateTimeFormatter and test normal, DST, day-shift, and invalid cases.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.DateTimeException;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Q7_InternationalFlightSchedule {

    // Minimum allowed flight duration (30 minutes)
    private static final long MIN_FLIGHT_MINUTES = 30L;

    // Maximum allowed flight duration (24 hours = 1440 minutes)
    private static final long MAX_FLIGHT_MINUTES = 24L * 60L;

    // Formatter for human-readable date display (e.g., 03 December 2026)
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH);

    // Formatter for 12-hour clock time display (e.g., 12:30 AM)
    private static final DateTimeFormatter TIME_12H_FORMATTER =
            DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH);

    // Formatter for 24-hour clock with zone offset details (e.g., 00:30 GMT+00:00)
    private static final DateTimeFormatter TIME_24H_ZONE_FORMATTER =
            DateTimeFormatter.ofPattern("HH:mm z (xxx)", Locale.ENGLISH);

    // Immutable model representing the computed international flight itinerary
    public static final class FlightItinerary {
        private final String flightNumber;
        private final String originCity;
        private final String destinationCity;
        private final ZonedDateTime departureTime;
        private final ZonedDateTime arrivalTime;
        private final Duration duration;
        private final String dayIndicator;

        public FlightItinerary(
                String flightNumber,
                String originCity,
                String destinationCity,
                ZonedDateTime departureTime,
                ZonedDateTime arrivalTime,
                Duration duration,
                String dayIndicator) {
            this.flightNumber = flightNumber;
            this.originCity = originCity;
            this.destinationCity = destinationCity;
            this.departureTime = departureTime;
            this.arrivalTime = arrivalTime;
            this.duration = duration;
            this.dayIndicator = dayIndicator;
        }

        public String getFlightNumber() {
            return flightNumber;
        }

        public String getOriginCity() {
            return originCity;
        }

        public String getDestinationCity() {
            return destinationCity;
        }

        public ZonedDateTime getDepartureTime() {
            return departureTime;
        }

        public ZonedDateTime getArrivalTime() {
            return arrivalTime;
        }

        public Duration getDuration() {
            return duration;
        }

        public String getDayIndicator() {
            return dayIndicator;
        }
    }

    // Validates and resolves an IANA time zone identifier without hardcoding offsets
    public static ZoneId parseZoneId(String zoneIdStr, String label) {
        // Reject null or blank zone strings
        if (zoneIdStr == null || zoneIdStr.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " time zone cannot be null or empty.");
        }
        try {
            // Resolve through Java's built-in IANA TZDB rules
            return ZoneId.of(zoneIdStr.trim());
        } catch (DateTimeException ex) {
            // Wrap DateTimeException / ZoneRulesException with a clear diagnostic message
            throw new IllegalArgumentException(
                    "Invalid " + label + " time zone: '" + zoneIdStr + "'. Use a valid IANA ZoneId (e.g., Asia/Kolkata).",
                    ex);
        }
    }

    // Validates flight duration hours and minutes against [30 minutes, 24 hours]
    public static Duration parseAndValidateDuration(long hours, long minutes) {
        // Reject negative hour or minute components
        if (hours < 0 || minutes < 0) {
            throw new IllegalArgumentException("Flight duration hours and minutes cannot be negative.");
        }
        // Reject minutes >= 60 when hours are also specified to avoid malformed duration inputs
        if (minutes >= 60 && hours > 0) {
            throw new IllegalArgumentException("Minutes component must be between 0 and 59 when hours are provided.");
        }
        // Calculate total duration in minutes
        long totalMinutes = (hours * 60L) + minutes;
        // Enforce allowed flight duration range [30 min, 1440 min]
        if (totalMinutes < MIN_FLIGHT_MINUTES || totalMinutes > MAX_FLIGHT_MINUTES) {
            throw new IllegalArgumentException(
                    "Invalid flight duration (" + totalMinutes + " minutes). Duration must be between "
                            + MIN_FLIGHT_MINUTES + " minutes and " + MAX_FLIGHT_MINUTES + " minutes (24 hours).");
        }
        // Return immutable Duration instance
        return Duration.ofMinutes(totalMinutes);
    }

    // Determines SAME DAY, NEXT DAY, or PREVIOUS DAY by comparing local calendar dates
    public static String determineDayIndicator(LocalDate departureDate, LocalDate arrivalDate) {
        // Arrival calendar date equals departure calendar date
        if (arrivalDate.isEqual(departureDate)) {
            return "SAME DAY";
        }
        // Arrival calendar date is later than departure calendar date
        if (arrivalDate.isAfter(departureDate)) {
            return "NEXT DAY";
        }
        // Arrival calendar date is earlier than departure calendar date (westbound across zones/IDL)
        return "PREVIOUS DAY";
    }

    // Computes full international flight schedule using ZonedDateTime -> Instant -> Duration -> ZonedDateTime
    public static FlightItinerary calculateFlightSchedule(
            String flightNumber,
            String originCity,
            String originZoneStr,
            LocalDateTime departureLocalDateTime,
            String destinationCity,
            String destinationZoneStr,
            long durationHours,
            long durationMinutes) {
        // Validate flight metadata fields
        if (flightNumber == null || flightNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Flight number cannot be empty.");
        }
        if (originCity == null || originCity.trim().isEmpty()
                || destinationCity == null || destinationCity.trim().isEmpty()) {
            throw new IllegalArgumentException("Origin and destination cities must not be empty.");
        }
        if (departureLocalDateTime == null) {
            throw new IllegalArgumentException("Departure date and time cannot be null.");
        }

        // Parse and validate both IANA ZoneIds
        ZoneId originZone = parseZoneId(originZoneStr, "origin");
        ZoneId destinationZone = parseZoneId(destinationZoneStr, "destination");

        // Validate and construct the flight Duration
        Duration flightDuration = parseAndValidateDuration(durationHours, durationMinutes);

        // Anchor the local departure time into the origin time zone
        ZonedDateTime departureZdt = ZonedDateTime.of(departureLocalDateTime, originZone);

        // Convert departure ZonedDateTime to timeline Instant (UTC epoch point)
        Instant departureInstant = departureZdt.toInstant();

        // Add exact elapsed flight Duration on the UTC timeline (immune to DST shifts)
        Instant arrivalInstant = departureInstant.plus(flightDuration);

        // Project the arrival Instant into the destination's IANA ZoneId (auto-applies DST if active)
        ZonedDateTime arrivalZdt = arrivalInstant.atZone(destinationZone);

        // Classify calendar day change between departure local date and arrival local date
        String dayIndicator = determineDayIndicator(departureZdt.toLocalDate(), arrivalZdt.toLocalDate());

        // Return complete FlightItinerary
        return new FlightItinerary(
                flightNumber.trim(),
                originCity.trim(),
                destinationCity.trim(),
                departureZdt,
                arrivalZdt,
                flightDuration,
                dayIndicator);
    }

    // Formats Duration cleanly as "Xh Ym"
    private static String formatDuration(Duration duration) {
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        return hours + " Hours " + minutes + " Minutes";
    }

    // Prints formatted flight itinerary report
    public static void printFlightDetails(FlightItinerary itinerary) {
        ZonedDateTime dep = itinerary.getDepartureTime();
        ZonedDateTime arr = itinerary.getArrivalTime();

        System.out.println("========== FLIGHT DETAILS ==========");
        System.out.println("Flight Number      : " + itinerary.getFlightNumber());
        System.out.println("Route              : " + itinerary.getOriginCity() + " -> " + itinerary.getDestinationCity());
        System.out.println("Origin Zone        : " + dep.getZone());
        System.out.println("Departure Date     : " + dep.toLocalDate().format(DATE_FORMATTER));
        System.out.println("Departure Time     : " + dep.format(TIME_12H_FORMATTER)
                + " [" + dep.format(TIME_24H_ZONE_FORMATTER) + "]");
        System.out.println("Flight Duration    : " + formatDuration(itinerary.getDuration()));
        System.out.println("Destination Zone   : " + arr.getZone());
        System.out.println("Arrival Date       : " + arr.toLocalDate().format(DATE_FORMATTER));
        System.out.println("Arrival Time       : " + arr.format(TIME_12H_FORMATTER)
                + " [" + arr.format(TIME_24H_ZONE_FORMATTER) + "]");
        System.out.println("Day Indicator      : " + itinerary.getDayIndicator());
        System.out.println("====================================");
    }

    // Executes a flight schedule test case and handles invalid inputs gracefully
    private static void runTestCase(
            String testTitle,
            String flightNumber,
            String originCity,
            String originZone,
            LocalDateTime departureDateTime,
            String destinationCity,
            String destinationZone,
            long durationHours,
            long durationMinutes) {
        System.out.println("\n--- " + testTitle + " ---");
        try {
            FlightItinerary itinerary = calculateFlightSchedule(
                    flightNumber,
                    originCity,
                    originZone,
                    departureDateTime,
                    destinationCity,
                    destinationZone,
                    durationHours,
                    durationMinutes);
            printFlightDetails(itinerary);
        } catch (IllegalArgumentException ex) {
            // Print validation error cleanly without terminating the test suite
            System.out.println("[VALIDATION ERROR] " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Sample Input: AI101, Kolkata (Asia/Kolkata), 2026-12-02 22:00, London (Europe/London), Duration 8h 0m
        // Note: Using exact IANA tzdb rules: 22:00 IST (UTC+05:30) = 16:30 UTC; +8h = 00:30 UTC = 12:30 AM GMT on 03 December 2026 (NEXT DAY)
        System.out.println(">>> SAMPLE INPUT DEMONSTRATION <<<");
        runTestCase(
                "Sample Case / Test Case 1: Kolkata -> London (December, GMT)",
                "AI101",
                "Kolkata",
                "Asia/Kolkata",
                LocalDateTime.of(2026, 12, 2, 22, 0),
                "London",
                "Europe/London",
                8,
                0);

        System.out.println("\n>>> TEST SUITE (ALL 6 TEST CASES + BOUNDARIES) <<<");

        // Test Case 2: Kolkata -> Singapore (Same Day eastbound flight)
        runTestCase(
                "Test Case 2: Kolkata -> Singapore (SAME DAY)",
                "SQ517",
                "Kolkata",
                "Asia/Kolkata",
                LocalDateTime.of(2026, 12, 2, 10, 0),
                "Singapore",
                "Asia/Singapore",
                4,
                30);

        // Test Case 3: Kolkata -> New York (Long-haul westbound across time zones)
        runTestCase(
                "Test Case 3: Kolkata -> New York (Long-Haul EST)",
                "AI105",
                "Kolkata",
                "Asia/Kolkata",
                LocalDateTime.of(2026, 12, 2, 2, 0),
                "New York",
                "America/New_York",
                15,
                30);

        // Test Case 4: London -> New York during DST transition window (US already in EDT UTC-4 while UK is still GMT UTC+0)
        runTestCase(
                "Test Case 4a: London -> New York (DST Date: March 15, 2026 - US EDT, UK GMT)",
                "BA117",
                "London",
                "Europe/London",
                LocalDateTime.of(2026, 3, 15, 9, 0),
                "New York",
                "America/New_York",
                7,
                30);

        // Additional DST / PREVIOUS DAY check: Tokyo -> Los Angeles (arrives previous calendar day)
        runTestCase(
                "Test Case 4b: Tokyo -> Los Angeles (PREVIOUS DAY across Date Line, Summer PDT)",
                "JL062",
                "Tokyo",
                "Asia/Tokyo",
                LocalDateTime.of(2026, 7, 10, 1, 0),
                "Los Angeles",
                "America/Los_Angeles",
                10,
                0);

        // Test Case 5: Unknown / Invalid IANA ZoneId
        runTestCase(
                "Test Case 5: Invalid Time Zone Identifier",
                "XX999",
                "Kolkata",
                "Asia/Kolkata",
                LocalDateTime.of(2026, 12, 2, 10, 0),
                "Atlantis",
                "Ocean/Atlantis",
                5,
                0);

        // Test Case 6: Invalid Duration (0 minutes, plus boundary checks < 30 min and > 24 hours)
        runTestCase(
                "Test Case 6a: Invalid Flight Duration (0 Minutes)",
                "AI202",
                "Kolkata",
                "Asia/Kolkata",
                LocalDateTime.of(2026, 12, 2, 12, 0),
                "London",
                "Europe/London",
                0,
                0);
        runTestCase(
                "Test Case 6b: Invalid Flight Duration (> 24 Hours)",
                "AI203",
                "Kolkata",
                "Asia/Kolkata",
                LocalDateTime.of(2026, 12, 2, 12, 0),
                "New York",
                "America/New_York",
                25,
                0);
    }
}
