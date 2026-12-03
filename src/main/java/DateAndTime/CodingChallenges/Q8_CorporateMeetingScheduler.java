package DateAndTime.CodingChallenges;

/*
Problem 8 (Medium): Corporate Meeting Scheduler & Conflict Detection
Concepts: LocalDateTime, LocalTime, Duration, Comparator, List

Write a Java program using the Java 8 Date & Time API to schedule corporate meetings within
standard working hours (09:00 to 18:00), detect overlapping conflicts, maintain a chronologically
sorted schedule, compute total scheduled duration, and identify all remaining free time slots.
- Working hours: 09:00 to 18:00 inclusive.
- Validations:
  * endTime must be strictly after startTime.
  * Meeting duration must be between 15 minutes and 8 hours inclusive.
  * Meeting must stay completely within [09:00, 18:00] on the schedule date.
  * Existing schedule cannot exceed 20 meetings.
- Overlap rule: Two meetings A and B overlap if and only if
  A.start < B.end AND B.start < A.end.
  Back-to-back touching meetings (e.g., 10:00-11:00 and 11:00-12:00) are NON-conflicting.
- On conflict, display every conflicting meeting and reject the booking; otherwise book the
  meeting, sort chronologically, calculate total booked duration, and compute free slots.

Hint =>
1. Create a Meeting model storing title, startTime (LocalDateTime), and endTime (LocalDateTime).
2. Enforce working-hour bounds (09:00-18:00), duration limits (15 min - 8 hrs), and the 20-meeting cap.
3. Implement overlaps(Meeting other) as start.isBefore(other.end) && other.start.isBefore(end).
4. Collect all conflicting meetings before deciding whether to book the new meeting.
5. Sort meetings with Comparator.comparing(Meeting::getStartTime) to compute total duration and free gaps.
6. Run the sample conflict scenario plus boundary, multi-conflict, valid booking, and invalid test cases.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Q8_CorporateMeetingScheduler {

    // Official office working hours: 09:00 to 18:00
    private static final LocalTime WORK_START = LocalTime.of(9, 0);
    private static final LocalTime WORK_END = LocalTime.of(18, 0);

    // Minimum and maximum allowed duration for a single meeting
    private static final long MIN_MEETING_MINUTES = 15L;
    private static final long MAX_MEETING_MINUTES = 8L * 60L;

    // Maximum number of existing meetings allowed in one employee's daily schedule
    private static final int MAX_MEETINGS = 20;

    // Formatters for display
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // Immutable model representing a scheduled corporate meeting
    public static final class Meeting {
        private final String title;
        private final LocalDateTime startTime;
        private final LocalDateTime endTime;

        public Meeting(String title, LocalDateTime startTime, LocalDateTime endTime) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Meeting title cannot be null or empty.");
            }
            if (startTime == null || endTime == null) {
                throw new IllegalArgumentException("Meeting start and end times cannot be null.");
            }
            // Validate endTime > startTime
            if (!endTime.isAfter(startTime)) {
                throw new IllegalArgumentException(
                        "Invalid meeting '" + title + "': End time (" + endTime.toLocalTime()
                                + ") must be strictly after start time (" + startTime.toLocalTime() + ").");
            }
            this.title = title.trim();
            this.startTime = startTime;
            this.endTime = endTime;
        }

        public String getTitle() {
            return title;
        }

        public LocalDateTime getStartTime() {
            return startTime;
        }

        public LocalDateTime getEndTime() {
            return endTime;
        }

        // Returns exact meeting duration
        public Duration getDuration() {
            return Duration.between(startTime, endTime);
        }

        // Checks strict overlap: a.start < b.end && b.start < a.end (touching endpoints do NOT conflict)
        public boolean overlaps(Meeting other) {
            return this.startTime.isBefore(other.endTime) && other.startTime.isBefore(this.endTime);
        }

        @Override
        public String toString() {
            return title + " (" + startTime.toLocalTime().format(TIME_FORMATTER)
                    + " - " + endTime.toLocalTime().format(TIME_FORMATTER) + ")";
        }
    }

    // Immutable model representing an unbooked free time slot within working hours
    public static final class TimeSlot {
        private final LocalDateTime startTime;
        private final LocalDateTime endTime;

        public TimeSlot(LocalDateTime startTime, LocalDateTime endTime) {
            this.startTime = startTime;
            this.endTime = endTime;
        }

        public Duration getDuration() {
            return Duration.between(startTime, endTime);
        }

        @Override
        public String toString() {
            return startTime.toLocalTime().format(TIME_FORMATTER)
                    + " - " + endTime.toLocalTime().format(TIME_FORMATTER)
                    + " (" + formatDuration(getDuration()) + ")";
        }
    }

    // Stateful daily scheduler for a single employee on a given calendar date
    public static final class EmployeeScheduler {
        private final String employeeId;
        private final String employeeName;
        private final LocalDate scheduleDate;
        private final List<Meeting> meetings;

        public EmployeeScheduler(String employeeId, String employeeName, LocalDate scheduleDate) {
            if (employeeId == null || employeeId.trim().isEmpty()
                    || employeeName == null || employeeName.trim().isEmpty()
                    || scheduleDate == null) {
                throw new IllegalArgumentException("Employee ID, name, and schedule date are required.");
            }
            this.employeeId = employeeId.trim();
            this.employeeName = employeeName.trim();
            this.scheduleDate = scheduleDate;
            this.meetings = new ArrayList<>();
        }

        // Validates a meeting against capacity, date, working-hour bounds, and duration limits
        private void validateMeetingRules(Meeting meeting) {
            // Check 20-meeting limit
            if (meetings.size() >= MAX_MEETINGS) {
                throw new IllegalArgumentException(
                        "Schedule limit reached: Cannot exceed maximum of " + MAX_MEETINGS + " meetings per day.");
            }
            // Ensure meeting belongs to this schedule's date
            if (!meeting.getStartTime().toLocalDate().equals(scheduleDate)
                    || !meeting.getEndTime().toLocalDate().equals(scheduleDate)) {
                throw new IllegalArgumentException(
                        "Meeting must start and end on the schedule date (" + scheduleDate + ").");
            }
            // Enforce working hours [09:00, 18:00]
            LocalDateTime dayStart = LocalDateTime.of(scheduleDate, WORK_START);
            LocalDateTime dayEnd = LocalDateTime.of(scheduleDate, WORK_END);
            if (meeting.getStartTime().isBefore(dayStart) || meeting.getEndTime().isAfter(dayEnd)) {
                throw new IllegalArgumentException(
                        "Meeting '" + meeting.getTitle() + "' (" + meeting.getStartTime().toLocalTime()
                                + " - " + meeting.getEndTime().toLocalTime()
                                + ") is outside working hours (09:00 - 18:00).");
            }
            // Enforce duration bounds: 15 minutes to 8 hours inclusive
            long durationSeconds = meeting.getDuration().getSeconds();
            if (durationSeconds < MIN_MEETING_MINUTES * 60L || durationSeconds > MAX_MEETING_MINUTES * 60L) {
                throw new IllegalArgumentException(
                        "Meeting '" + meeting.getTitle() + "' duration (" + formatDuration(meeting.getDuration())
                                + ") must be between 15 minutes and 8 hours.");
            }
        }

        // Finds all existing meetings that conflict with the candidate meeting (sorted chronologically)
        public List<Meeting> findConflicts(Meeting candidate) {
            List<Meeting> conflicts = new ArrayList<>();
            for (Meeting existing : meetings) {
                // Use strict overlap condition
                if (existing.overlaps(candidate)) {
                    conflicts.add(existing);
                }
            }
            // Sort conflicting meetings chronologically
            conflicts.sort(Comparator.comparing(Meeting::getStartTime).thenComparing(Meeting::getEndTime));
            return conflicts;
        }

        // Attempts to schedule a meeting; returns list of conflicts (empty list means successfully booked)
        public List<Meeting> scheduleMeeting(Meeting newMeeting) {
            // Validate all business rules first
            validateMeetingRules(newMeeting);

            // Detect any overlapping meetings
            List<Meeting> conflicts = findConflicts(newMeeting);
            if (!conflicts.isEmpty()) {
                // Do not book when conflicts exist
                return conflicts;
            }

            // Book the meeting and maintain chronological order
            meetings.add(newMeeting);
            meetings.sort(Comparator.comparing(Meeting::getStartTime).thenComparing(Meeting::getEndTime));
            return Collections.emptyList();
        }

        // Returns an unmodifiable chronologically sorted view of scheduled meetings
        public List<Meeting> getSortedMeetings() {
            return Collections.unmodifiableList(meetings);
        }

        // Computes total booked duration across all scheduled meetings
        public Duration getTotalScheduledDuration() {
            Duration total = Duration.ZERO;
            for (Meeting meeting : meetings) {
                total = total.plus(meeting.getDuration());
            }
            return total;
        }

        // Computes all unbooked free slots between 09:00 and 18:00
        public List<TimeSlot> getFreeTimeSlots() {
            List<TimeSlot> freeSlots = new ArrayList<>();
            LocalDateTime cursor = LocalDateTime.of(scheduleDate, WORK_START);
            LocalDateTime dayEnd = LocalDateTime.of(scheduleDate, WORK_END);

            // Walk chronologically through sorted meetings to capture gaps
            for (Meeting meeting : meetings) {
                if (meeting.getStartTime().isAfter(cursor)) {
                    freeSlots.add(new TimeSlot(cursor, meeting.getStartTime()));
                }
                if (meeting.getEndTime().isAfter(cursor)) {
                    cursor = meeting.getEndTime();
                }
            }

            // Capture any remaining free window after the last meeting until 18:00
            if (cursor.isBefore(dayEnd)) {
                freeSlots.add(new TimeSlot(cursor, dayEnd));
            }
            return freeSlots;
        }

        // Prints the full scheduler report for a booking attempt
        public void attemptAndPrintReport(Meeting candidate) {
            System.out.println("========== MEETING SCHEDULER ==========");
            System.out.println("Employee          : " + employeeId + " - " + employeeName);
            System.out.println("Date              : " + scheduleDate.format(DATE_FORMATTER));
            System.out.println("Requested Meeting : " + candidate);

            try {
                // Try booking the candidate meeting
                List<Meeting> conflicts = scheduleMeeting(candidate);
                if (!conflicts.isEmpty()) {
                    // Conflict detected: display every conflicting meeting and reject booking
                    System.out.println("Status            : CONFLICT DETECTED");
                    System.out.println("Conflicting Meetings:");
                    for (Meeting conflict : conflicts) {
                        System.out.println("  - " + conflict);
                    }
                    System.out.println("Result            : Meeting CANNOT be booked due to schedule conflict.");
                } else {
                    // No conflict: meeting booked; display updated sorted schedule, total duration, and free slots
                    System.out.println("Status            : BOOKED SUCCESSFULLY");
                    printScheduleSummary();
                }
            } catch (IllegalArgumentException ex) {
                // Validation failure (duration, working hours, capacity, etc.)
                System.out.println("Status            : REJECTED (VALIDATION ERROR)");
                System.out.println("Reason            : " + ex.getMessage());
            }
            System.out.println("=======================================");
        }

        // Prints sorted meetings, total scheduled duration, and available free time slots
        public void printScheduleSummary() {
            System.out.println("Scheduled Meetings (Chronological):");
            for (int i = 0; i < meetings.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + meetings.get(i));
            }
            System.out.println("Total Booked Time : " + formatDuration(getTotalScheduledDuration()));
            System.out.println("Free Time Slots (09:00 - 18:00):");
            List<TimeSlot> freeSlots = getFreeTimeSlots();
            if (freeSlots.isEmpty()) {
                System.out.println("  None (Fully Booked)");
            } else {
                for (TimeSlot slot : freeSlots) {
                    System.out.println("  - " + slot);
                }
            }
        }
    }

    // Helper to build a LocalDateTime on a given date from hour and minute
    private static LocalDateTime at(LocalDate date, int hour, int minute) {
        return LocalDateTime.of(date, LocalTime.of(hour, minute));
    }

    // Formats Duration as clean human-readable hours and minutes
    public static String formatDuration(Duration duration) {
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        if (hours > 0 && minutes > 0) {
            return hours + " Hour(s) " + minutes + " Minute(s)";
        } else if (hours > 0) {
            return hours + " Hour(s)";
        }
        return minutes + " Minute(s)";
    }

    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2026, 12, 2);

        // Initialize Rahul's schedule with the two existing sample meetings
        EmployeeScheduler rahulSchedule = new EmployeeScheduler("EMP101", "Rahul", date);
        rahulSchedule.scheduleMeeting(new Meeting("Project Discussion", at(date, 10, 0), at(date, 11, 0)));
        rahulSchedule.scheduleMeeting(new Meeting("Client Review", at(date, 12, 0), at(date, 13, 0)));

        // Sample Input / Test Case 1: Overlapping Meeting (Sprint Planning 10:30 - 11:30 conflicts with 10:00 - 11:00)
        System.out.println(">>> SAMPLE INPUT / TEST CASE 1: OVERLAPPING CONFLICT <<<");
        rahulSchedule.attemptAndPrintReport(new Meeting("Sprint Planning", at(date, 10, 30), at(date, 11, 30)));

        // Test Case 2: Touching Endpoints (11:00 - 12:00 touches both 10:00-11:00 and 12:00-13:00 -> NON-CONFLICTING!)
        System.out.println("\n>>> TEST CASE 2: BACK-TO-BACK TOUCHING BOUNDARY (VALID BOOKING) <<<");
        rahulSchedule.attemptAndPrintReport(new Meeting("Design Sync", at(date, 11, 0), at(date, 12, 0)));

        // Test Case 3: Multi-Conflict Detection (10:30 - 12:30 conflicts with 3 existing meetings at once)
        System.out.println("\n>>> TEST CASE 3: MULTIPLE CONFLICTS SIMULTANEOUSLY <<<");
        rahulSchedule.attemptAndPrintReport(new Meeting("Architecture Marathon", at(date, 10, 30), at(date, 12, 30)));

        // Test Case 4: Outside Working Hours (before 09:00 and after 18:00)
        System.out.println("\n>>> TEST CASE 4: OUTSIDE WORKING HOURS <<<");
        rahulSchedule.attemptAndPrintReport(new Meeting("Early Standup", at(date, 8, 30), at(date, 9, 15)));
        rahulSchedule.attemptAndPrintReport(new Meeting("Late Wrap-up", at(date, 17, 30), at(date, 18, 30)));

        // Test Case 5: Invalid Duration (< 15 min, > 8 hours) and Reversed Start/End Times
        System.out.println("\n>>> TEST CASE 5: INVALID DURATION & REVERSED TIMES <<<");
        rahulSchedule.attemptAndPrintReport(new Meeting("Quick Ping", at(date, 14, 0), at(date, 14, 10)));
        rahulSchedule.attemptAndPrintReport(new Meeting("All-Day Workshop", at(date, 9, 0), at(date, 17, 30)));
        try {
            // Attempting to instantiate a meeting with end <= start fails in constructor
            new Meeting("Reversed Meeting", at(date, 15, 0), at(date, 14, 30));
        } catch (IllegalArgumentException ex) {
            System.out.println("[VALIDATION ERROR] " + ex.getMessage());
        }

        // Test Case 6: Maximum Capacity Boundary (20 existing meetings -> 21st rejected)
        System.out.println("\n>>> TEST CASE 6: MAXIMUM 20 MEETINGS CAPACITY LIMIT <<<");
        EmployeeScheduler busyScheduler = new EmployeeScheduler("EMP202", "Meera", date);
        // Book 20 consecutive 20-minute meetings starting at 09:00 (20 * 20 min = 400 min -> ends at 15:40)
        LocalDateTime slotStart = at(date, 9, 0);
        for (int i = 1; i <= MAX_MEETINGS; i++) {
            LocalDateTime slotEnd = slotStart.plusMinutes(20);
            busyScheduler.scheduleMeeting(new Meeting("Slot-" + i, slotStart, slotEnd));
            slotStart = slotEnd;
        }
        System.out.println("Successfully booked " + busyScheduler.getSortedMeetings().size() + " meetings for EMP202.");
        // Attempt to book the 21st meeting within working hours -> must be rejected
        busyScheduler.attemptAndPrintReport(new Meeting("Overflow Meeting", at(date, 16, 0), at(date, 16, 30)));
    }
}
