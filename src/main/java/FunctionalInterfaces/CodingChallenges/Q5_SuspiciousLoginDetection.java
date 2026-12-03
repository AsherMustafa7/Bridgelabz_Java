package FunctionalInterfaces.CodingChallenges;

/*
Medium Question 5 (Cybersecurity): Real-Time Suspicious Login Detection

A cybersecurity monitoring service ingests authentication events that may
arrive out of chronological order across many users and detects anomalous
login patterns in real time.

Problem Statement:
Build a suspicious login detection engine using Java 8 functional interfaces,
`java.time.Duration`, and the Stream API:
- Define a custom `@FunctionalInterface` named `LoginAnalyzer` with
  `List<String> analyze(List<LoginRecord> records)`.
- Flag a user if ANY of the following rules occurs (always isolated per user;
  records may be unsorted; never rely on only consecutive records):
  1. Failed Login Burst: MORE than 3 FAILED login attempts (> 3; exactly 3
     must NOT trigger) within any 10-minute window.
  2. Impossible Travel / Geographic Inconsistency: Successful logins from
     2 different geographical locations within 5 minutes (evaluated with
     `BiPredicate<LoginRecord, LoginRecord>`).
  3. Multiple Device Anomaly: MORE than 2 distinct device IDs (> 2) used
     within any 15-minute window.
- Use `Predicate<LoginRecord>` for failed logins,
  `BiPredicate<LoginRecord, LoginRecord>` for geographic inconsistency, and
  `Function<List<LoginRecord>, Set<String>>` for extracting unique suspicious
  user IDs.
- Print a security report showing every flagged user ID and all triggered
  reason(s), while confirming benign users are not falsely flagged.

Hint =>
1. Model `LoginRecord` with `LoginStatus` enum (`SUCCESS`, `FAILED`) and
   `LocalDateTime timestamp`.
2. Group records by `userId` using `Collectors.groupingBy` so comparisons
   never cross user boundaries.
3. Sort each user's records by timestamp before applying sliding-window
   checks with `Duration.between(...).abs().compareTo(window) <= 0`.
4. Compare all pairs of a user's successful logins with the geographic
   `BiPredicate` so interleaved events do not hide suspicious travel.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Q5_SuspiciousLoginDetection {

    // Enum representing the outcome of an authentication attempt
    enum LoginStatus {
        SUCCESS,
        FAILED
    }

    // Custom functional interface returning security findings for a batch of login records
    @FunctionalInterface
    interface LoginAnalyzer {
        // Analyzes authentication records and returns human-readable security alerts
        List<String> analyze(List<LoginRecord> records);
    }

    // Immutable data model representing a single login event
    static class LoginRecord {
        // Unique identifier for this login event
        private final String loginId;
        // User account identifier
        private final String userId;
        // Source IP address of the client
        private final String ipAddress;
        // Event timestamp (may arrive out of order in incoming stream)
        private final LocalDateTime timestamp;
        // Geographic location derived from IP/GeoIP lookup
        private final String location;
        // Outcome of the login attempt (SUCCESS or FAILED)
        private final LoginStatus status;
        // Unique hardware/browser fingerprint device identifier
        private final String deviceId;

        // Constructor validating required login event fields
        public LoginRecord(String loginId, String userId, String ipAddress,
                           LocalDateTime timestamp, String location,
                           LoginStatus status, String deviceId) {
            if (loginId == null || loginId.trim().isEmpty()) {
                throw new IllegalArgumentException("Login ID must not be null or empty.");
            }
            if (userId == null || userId.trim().isEmpty()) {
                throw new IllegalArgumentException("User ID must not be null or empty.");
            }
            if (ipAddress == null || ipAddress.trim().isEmpty()) {
                throw new IllegalArgumentException("IP address must not be null or empty.");
            }
            if (timestamp == null) {
                throw new IllegalArgumentException("Timestamp must not be null.");
            }
            if (location == null || location.trim().isEmpty()) {
                throw new IllegalArgumentException("Location must not be null or empty.");
            }
            if (status == null) {
                throw new IllegalArgumentException("Login status must not be null.");
            }
            if (deviceId == null || deviceId.trim().isEmpty()) {
                throw new IllegalArgumentException("Device ID must not be null or empty.");
            }

            // Assign validated fields
            this.loginId = loginId.trim();
            this.userId = userId.trim();
            this.ipAddress = ipAddress.trim();
            this.timestamp = timestamp;
            this.location = location.trim();
            this.status = status;
            this.deviceId = deviceId.trim();
        }

        // Getter for login ID
        public String getLoginId() {
            return loginId;
        }

        // Getter for user ID
        public String getUserId() {
            return userId;
        }

        // Getter for IP address
        public String getIpAddress() {
            return ipAddress;
        }

        // Getter for timestamp
        public LocalDateTime getTimestamp() {
            return timestamp;
        }

        // Getter for geographical location
        public String getLocation() {
            return location;
        }

        // Getter for login status
        public LoginStatus getStatus() {
            return status;
        }

        // Getter for device ID
        public String getDeviceId() {
            return deviceId;
        }
    }

    // Rule 1 helper: returns true if the user has MORE than 3 failed logins within any 10-minute window
    private static boolean hasExcessiveFailedLogins(List<LoginRecord> userRecords,
                                                      Predicate<LoginRecord> isFailedLogin) {
        // Filter failed attempts for this user and sort chronologically so unsorted inputs work properly
        List<LoginRecord> failedLogins = userRecords.stream()
                .filter(isFailedLogin)
                .sorted(Comparator.comparing(LoginRecord::getTimestamp))
                .collect(Collectors.toList());

        // Exact 10-minute duration boundary (600 seconds)
        Duration tenMinutes = Duration.ofMinutes(10);

        // Sliding window over all failed login timestamps (handles non-consecutive records)
        int left = 0;
        for (int right = 0; right < failedLogins.size(); right++) {
            // Shrink window from the left while the span exceeds 10 minutes
            while (Duration.between(
                    failedLogins.get(left).getTimestamp(),
                    failedLogins.get(right).getTimestamp()).compareTo(tenMinutes) > 0) {
                left++;
            }
            // Count failed attempts inside the current 10-minute window (strictly > 3 triggers alert)
            int countInWindow = right - left + 1;
            if (countInWindow > 3) {
                return true;
            }
        }
        return false;
    }

    // Rule 2 helper: returns true if ANY pair of successful logins violates the geographic BiPredicate
    private static boolean hasGeographicInconsistency(List<LoginRecord> userRecords,
                                                      BiPredicate<LoginRecord, LoginRecord> geoInconsistent) {
        // Extract only successful logins for this user and sort chronologically
        List<LoginRecord> successLogins = userRecords.stream()
                .filter(record -> record.getStatus() == LoginStatus.SUCCESS)
                .sorted(Comparator.comparing(LoginRecord::getTimestamp))
                .collect(Collectors.toList());

        // Compare all pairs within the 5-minute horizon (not just adjacent records)
        for (int i = 0; i < successLogins.size(); i++) {
            for (int j = i + 1; j < successLogins.size(); j++) {
                // Stop inner loop early once timestamps are more than 5 minutes apart
                Duration gap = Duration.between(
                        successLogins.get(i).getTimestamp(),
                        successLogins.get(j).getTimestamp());
                if (gap.compareTo(Duration.ofMinutes(5)) > 0) {
                    break;
                }
                // Evaluate geographic inconsistency using the provided BiPredicate
                if (geoInconsistent.test(successLogins.get(i), successLogins.get(j))) {
                    return true;
                }
            }
        }
        return false;
    }

    // Rule 3 helper: returns true if MORE than 2 distinct devices are used within any 15-minute window
    private static boolean hasExcessiveDeviceSwitching(List<LoginRecord> userRecords) {
        // Sort all user records chronologically regardless of arrival order
        List<LoginRecord> sorted = userRecords.stream()
                .sorted(Comparator.comparing(LoginRecord::getTimestamp))
                .collect(Collectors.toList());

        // Exact 15-minute duration boundary (900 seconds)
        Duration fifteenMinutes = Duration.ofMinutes(15);

        // Evaluate the distinct device set inside every 15-minute sliding window
        int left = 0;
        for (int right = 0; right < sorted.size(); right++) {
            // Advance left pointer whenever window exceeds 15 minutes
            while (Duration.between(
                    sorted.get(left).getTimestamp(),
                    sorted.get(right).getTimestamp()).compareTo(fifteenMinutes) > 0) {
                left++;
            }
            // Collect distinct device IDs inside [left..right]
            Set<String> distinctDevices = new HashSet<>();
            for (int k = left; k <= right; k++) {
                distinctDevices.add(sorted.get(k).getDeviceId());
            }
            // Strictly more than 2 distinct devices triggers Rule 3
            if (distinctDevices.size() > 2) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        // Predicate identifying failed authentication attempts
        Predicate<LoginRecord> isFailedLogin =
                record -> record.getStatus() == LoginStatus.FAILED;

        // BiPredicate detecting successful logins from 2 different locations within 5 minutes for the same user
        BiPredicate<LoginRecord, LoginRecord> isGeoInconsistent = (first, second) ->
                first.getUserId().equals(second.getUserId())
                        && first.getStatus() == LoginStatus.SUCCESS
                        && second.getStatus() == LoginStatus.SUCCESS
                        && !first.getLocation().equalsIgnoreCase(second.getLocation())
                        && Duration.between(first.getTimestamp(), second.getTimestamp())
                                .abs().compareTo(Duration.ofMinutes(5)) <= 0;

        // Helper function mapping each flagged user ID to its list of triggered security rules
        Function<List<LoginRecord>, Map<String, List<String>>> detectViolationsByUser = records -> {
            // Group records by userId in sorted user order so users are never cross-compared
            Map<String, List<LoginRecord>> groupedByUser = records.stream()
                    .collect(Collectors.groupingBy(
                            LoginRecord::getUserId,
                            TreeMap::new,
                            Collectors.toList()
                    ));

            // Preserve sorted user ID order in the findings map
            Map<String, List<String>> flaggedUsers = new LinkedHashMap<>();

            // Evaluate all three security rules independently for every user
            groupedByUser.forEach((userId, userRecords) -> {
                List<String> reasons = new ArrayList<>();

                // Check Rule 1: > 3 failed logins within 10 minutes
                if (hasExcessiveFailedLogins(userRecords, isFailedLogin)) {
                    reasons.add("More than 3 failed logins within 10 minutes");
                }
                // Check Rule 2: Successful logins from 2 different locations within 5 minutes
                if (hasGeographicInconsistency(userRecords, isGeoInconsistent)) {
                    reasons.add("Successful logins from multiple geographic locations within 5 minutes");
                }
                // Check Rule 3: > 2 distinct devices used within 15 minutes
                if (hasExcessiveDeviceSwitching(userRecords)) {
                    reasons.add("More than 2 distinct devices used within 15 minutes");
                }

                // Record user only if at least one anomaly rule fired
                if (!reasons.isEmpty()) {
                    flaggedUsers.put(userId, reasons);
                }
            });

            return flaggedUsers;
        };

        // Function extracting the unique set of suspicious user IDs from raw login records
        Function<List<LoginRecord>, Set<String>> extractSuspiciousUserIds =
                records -> new LinkedHashSet<>(detectViolationsByUser.apply(records).keySet());

        // Custom LoginAnalyzer implementation producing formatted security report lines
        LoginAnalyzer securityAnalyzer = records -> detectViolationsByUser.apply(records)
                .entrySet()
                .stream()
                .map(entry -> String.format("FLAGGED User: %-5s | Reasons: %s",
                        entry.getKey(),
                        String.join("; ", entry.getValue())))
                .collect(Collectors.toList());

        // Reference timestamp for building realistic authentication scenarios
        LocalDateTime base = LocalDateTime.of(2026, 10, 20, 14, 0, 0);

        // Intentionally UNSORTED login events testing all rules and edge cases
        List<LoginRecord> loginRecords = Arrays.asList(
                // U101: 4 failed logins within 9 minutes (arriving out of order + interleaved success) -> FLAGGED (Rule 1)
                new LoginRecord("L001", "U101", "10.0.0.11", base.plusMinutes(8), "Delhi", LoginStatus.FAILED, "DEV-A1"),
                new LoginRecord("L002", "U101", "10.0.0.11", base.plusMinutes(2), "Delhi", LoginStatus.FAILED, "DEV-A1"),
                new LoginRecord("L003", "U101", "10.0.0.11", base.plusMinutes(5), "Delhi", LoginStatus.SUCCESS, "DEV-A1"),
                new LoginRecord("L004", "U101", "10.0.0.11", base.plusMinutes(9), "Delhi", LoginStatus.FAILED, "DEV-A1"),
                new LoginRecord("L005", "U101", "10.0.0.11", base.plusMinutes(0), "Delhi", LoginStatus.FAILED, "DEV-A1"),

                // U104: Successful logins from Mumbai & London 3 minutes apart with an interleaved same-city login -> FLAGGED (Rule 2)
                new LoginRecord("L006", "U104", "172.16.1.5", base.plusMinutes(13), "London", LoginStatus.SUCCESS, "DEV-B1"),
                new LoginRecord("L007", "U104", "172.16.1.2", base.plusMinutes(10), "Mumbai", LoginStatus.SUCCESS, "DEV-B1"),
                new LoginRecord("L008", "U104", "172.16.1.2", base.plusMinutes(11), "Mumbai", LoginStatus.SUCCESS, "DEV-B1"),

                // U108: 3 distinct devices used within 12 minutes (unsorted) -> FLAGGED (Rule 3)
                new LoginRecord("L009", "U108", "192.168.1.9", base.plusMinutes(30), "Bengaluru", LoginStatus.SUCCESS, "DEV-C3"),
                new LoginRecord("L010", "U108", "192.168.1.7", base.plusMinutes(18), "Bengaluru", LoginStatus.SUCCESS, "DEV-C1"),
                new LoginRecord("L011", "U108", "192.168.1.8", base.plusMinutes(24), "Bengaluru", LoginStatus.FAILED, "DEV-C2"),

                // U109: Triggers both Rule 2 (geo) and Rule 3 (devices) -> FLAGGED (Multiple reasons)
                new LoginRecord("L012", "U109", "203.0.113.1", base.plusMinutes(40), "Chennai", LoginStatus.SUCCESS, "DEV-D1"),
                new LoginRecord("L013", "U109", "203.0.113.2", base.plusMinutes(42), "Singapore", LoginStatus.SUCCESS, "DEV-D2"),
                new LoginRecord("L014", "U109", "203.0.113.3", base.plusMinutes(44), "Singapore", LoginStatus.SUCCESS, "DEV-D3"),

                // U201: Benign user with EXACTLY 3 failed logins within 5 minutes -> NOT FLAGGED (must be > 3)
                new LoginRecord("L015", "U201", "10.1.2.3", base.plusMinutes(1), "Pune", LoginStatus.FAILED, "DEV-E1"),
                new LoginRecord("L016", "U201", "10.1.2.3", base.plusMinutes(3), "Pune", LoginStatus.FAILED, "DEV-E1"),
                new LoginRecord("L017", "U201", "10.1.2.3", base.plusMinutes(5), "Pune", LoginStatus.FAILED, "DEV-E1"),

                // U202: Benign user with 2 different locations 20 minutes apart -> NOT FLAGGED (> 5 min window)
                new LoginRecord("L018", "U202", "10.2.3.4", base.plusMinutes(0), "Hyderabad", LoginStatus.SUCCESS, "DEV-F1"),
                new LoginRecord("L019", "U202", "10.2.3.5", base.plusMinutes(20), "Kolkata", LoginStatus.SUCCESS, "DEV-F2"),

                // U203: Benign user with 4 failed logins spread across 25 minutes (max 2 in any 10-min window) -> NOT FLAGGED
                new LoginRecord("L020", "U203", "10.3.4.5", base.plusMinutes(0), "Jaipur", LoginStatus.FAILED, "DEV-G1"),
                new LoginRecord("L021", "U203", "10.3.4.5", base.plusMinutes(4), "Jaipur", LoginStatus.FAILED, "DEV-G1"),
                new LoginRecord("L022", "U203", "10.3.4.5", base.plusMinutes(15), "Jaipur", LoginStatus.FAILED, "DEV-G1"),
                new LoginRecord("L023", "U203", "10.3.4.5", base.plusMinutes(25), "Jaipur", LoginStatus.FAILED, "DEV-G1")
        );

        // Extract unique suspicious user IDs using Function<List<LoginRecord>, Set<String>>
        Set<String> suspiciousUsers = extractSuspiciousUserIds.apply(loginRecords);

        // Generate detailed security alert report using custom LoginAnalyzer
        List<String> securityReport = securityAnalyzer.analyze(loginRecords);

        // Print unique flagged user IDs
        System.out.println("=== Suspicious Login Detection Security Report ===");
        System.out.println("Unique Suspicious User IDs: " + suspiciousUsers);
        System.out.println();

        // Print detailed per-user findings
        securityReport.forEach(System.out::println);

        // Identify and display clean (non-flagged) users to verify zero false positives
        Set<String> cleanUsers = loginRecords.stream()
                .map(LoginRecord::getUserId)
                .filter(userId -> !suspiciousUsers.contains(userId))
                .collect(Collectors.toCollection(LinkedHashSet::new));
        System.out.println("\nBenign (Not Flagged) Users: " + cleanUsers);
    }
}
