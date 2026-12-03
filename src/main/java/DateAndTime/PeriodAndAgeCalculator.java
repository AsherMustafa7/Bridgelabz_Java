package DateAndTime;

/*
6. Write a Java program to demonstrate Period.between() by calculating exact age in years, months, and days from a
   birth date to a reference date, as well as measuring date intervals between project milestones and applying
   custom Period offsets.

Hint =>
1. Import LocalDate and Period from the java.time package.
2. Compute exact age using Period.between(birthDate, today) and extract years, months, and days.
3. Calculate date intervals between two milestone dates using Period.between(startDate, endDate).
4. Create a custom Period using Period.of(years, months, days) and add it to a date using plus().
5. Print formatted age and milestone interval summaries clearly to the console.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.LocalDate;
import java.time.Period;

public class PeriodAndAgeCalculator {
    public static void main(String[] args) {
        // Define a sample birth date and the current system date
        LocalDate birthDate = LocalDate.of(1999, 5, 14);
        LocalDate referenceDate = LocalDate.of(2026, 12, 3);

        // Calculate the exact Period (years, months, days) between birthDate and referenceDate
        Period age = Period.between(birthDate, referenceDate);

        // Display the exact calculated age
        System.out.println("=== Exact Age Calculator ===");
        System.out.println("Birth Date:     " + birthDate);
        System.out.println("Reference Date: " + referenceDate);
        System.out.println("Exact Age:      " + age.getYears() + " years, "
                + age.getMonths() + " months, and " + age.getDays() + " days");
        System.out.println("Total Months (approx): " + age.toTotalMonths() + " months");

        // Define key project milestones to measure phase durations
        LocalDate projectKickoff = LocalDate.of(2025, 1, 15);
        LocalDate betaRelease = LocalDate.of(2025, 10, 28);
        LocalDate generalAvailability = LocalDate.of(2026, 6, 10);

        // Compute the Period between kickoff and beta release
        Period kickoffToBeta = Period.between(projectKickoff, betaRelease);
        // Compute the Period between beta release and general availability
        Period betaToGa = Period.between(betaRelease, generalAvailability);
        // Compute the total Period from kickoff to general availability
        Period totalProjectSpan = Period.between(projectKickoff, generalAvailability);

        // Display milestone intervals
        System.out.println("\n=== Project Milestone Intervals ===");
        System.out.println("Kickoff (" + projectKickoff + ") -> Beta (" + betaRelease + "): "
                + formatPeriod(kickoffToBeta));
        System.out.println("Beta (" + betaRelease + ") -> GA (" + generalAvailability + "): "
                + formatPeriod(betaToGa));
        System.out.println("Total Span (" + projectKickoff + " -> " + generalAvailability + "): "
                + formatPeriod(totalProjectSpan));

        // Create a custom warranty period of 2 years, 6 months, and 15 days
        Period warrantyPeriod = Period.of(2, 6, 15);
        // Add the custom period to the general availability date to get the support end date
        LocalDate supportEndDate = generalAvailability.plus(warrantyPeriod);
        // Print the resulting support expiration date
        System.out.println("\n=== Applying Custom Period ===");
        System.out.println("Warranty Period:  " + formatPeriod(warrantyPeriod));
        System.out.println("Support End Date: " + supportEndDate);
    }

    // Helper method to format a Period into a human-readable string
    private static String formatPeriod(Period period) {
        return period.getYears() + "y " + period.getMonths() + "m " + period.getDays() + "d";
    }
}
