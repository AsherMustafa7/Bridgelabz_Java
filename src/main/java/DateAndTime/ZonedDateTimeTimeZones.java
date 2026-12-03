package DateAndTime;

/*
5. Write a Java program to demonstrate ZoneId and ZonedDateTime by displaying the current time and converting a
   scheduled global meeting timestamp across GMT, Asia/Kolkata (IST), America/Los_Angeles (PST), UTC, and Asia/Tokyo.

Hint =>
1. Import ZoneId, ZonedDateTime, LocalDateTime, and DateTimeFormatter from java.time packages.
2. Create ZoneId constants for "GMT", "Asia/Kolkata", "America/Los_Angeles", "UTC", and "Asia/Tokyo".
3. Display the current time in each time zone using ZonedDateTime.now(zoneId).
4. Create a fixed ZonedDateTime for a global meeting in UTC and convert it to every target zone using withZoneSameInstant().
5. Format outputs with zone abbreviations and UTC offsets so the time differences are clearly visible.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class ZonedDateTimeTimeZones {
    public static void main(String[] args) {
        // Define ZoneId instances for the five target time zones
        ZoneId gmtZone = ZoneId.of("GMT");
        ZoneId istZone = ZoneId.of("Asia/Kolkata");
        ZoneId pstZone = ZoneId.of("America/Los_Angeles");
        ZoneId utcZone = ZoneId.of("UTC");
        ZoneId tokyoZone = ZoneId.of("Asia/Tokyo");

        // Create a readable formatter including date, time, UTC offset, and zone ID
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z (XXX) '['VV']'");

        // Display the current instant rendered in each of the five time zones
        System.out.println("=== Current Time Across Time Zones ===");
        System.out.println("GMT:                 " + ZonedDateTime.now(gmtZone).format(formatter));
        System.out.println("Asia/Kolkata (IST):  " + ZonedDateTime.now(istZone).format(formatter));
        System.out.println("America/Los_Angeles: " + ZonedDateTime.now(pstZone).format(formatter));
        System.out.println("UTC:                 " + ZonedDateTime.now(utcZone).format(formatter));
        System.out.println("Asia/Tokyo (JST):    " + ZonedDateTime.now(tokyoZone).format(formatter));

        // Schedule a fixed global release meeting at 14:00 UTC on 2026-12-03
        LocalDateTime meetingLocal = LocalDateTime.of(2026, 12, 3, 14, 0, 0);
        ZonedDateTime meetingInUtc = ZonedDateTime.of(meetingLocal, utcZone);

        // Convert the exact same instant to the other four time zones using withZoneSameInstant()
        ZonedDateTime meetingInGmt = meetingInUtc.withZoneSameInstant(gmtZone);
        ZonedDateTime meetingInIst = meetingInUtc.withZoneSameInstant(istZone);
        ZonedDateTime meetingInPst = meetingInUtc.withZoneSameInstant(pstZone);
        ZonedDateTime meetingInTokyo = meetingInUtc.withZoneSameInstant(tokyoZone);

        // Print the converted meeting schedule across all five zones
        System.out.println("\n=== Global Meeting Conversion (Same Instant) ===");
        System.out.println("UTC (Origin):        " + meetingInUtc.format(formatter));
        System.out.println("GMT:                 " + meetingInGmt.format(formatter));
        System.out.println("Asia/Kolkata (IST):  " + meetingInIst.format(formatter));
        System.out.println("America/Los_Angeles: " + meetingInPst.format(formatter));
        System.out.println("Asia/Tokyo (JST):    " + meetingInTokyo.format(formatter));

        // Verify that the converted ZonedDateTimes represent the exact same epoch instant
        boolean sameInstantCheck = meetingInIst.toInstant().equals(meetingInPst.toInstant());
        System.out.println("\nDo IST and PST meeting times represent the exact same instant? " + sameInstantCheck);
    }
}
