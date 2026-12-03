package FunctionalInterfaces.CodingChallenges;

/*
Q7 (Medium - Manufacturing): Industrial Equipment Predictive Maintenance
Build a predictive maintenance scoring and triage engine for industrial machines using Java 8 functional interfaces.
Validate machine sensor telemetry (non-negative readings and lastMaintenanceDate not in the future).
Compute a health score starting at 100 using ToDoubleFunction<Machine>:
- Temperature > 80 C -> -20
- Vibration > 7.0 -> -25
- Operating hours > 5000 -> -15
- Load percentage > 90% -> -20
- Failure count > 2 -> -20
Clamp health score at >= 0. Use IntPredicate to check emergency maintenance (score < 50),
Function<Machine, String> to classify (> 75 NORMAL, 50-75 SCHEDULED MAINTENANCE, < 50 IMMEDIATE MAINTENANCE),
and a custom @FunctionalInterface MaintenanceStrategy. Sort machines ascending by health score (most urgent first).

Hint =>
1. Create an immutable Machine class validating non-negative telemetry and non-future maintenance dates.
2. Implement health score calculation with ToDoubleFunction<Machine> and clamp the minimum to 0.
3. Define IntPredicate for emergency detection (score < 50) and Function<Machine, String> for recommendations.
4. Connect recommendation logic through @FunctionalInterface MaintenanceStrategy.
5. Use Stream API sorting (Comparator.comparingDouble) to print the maintenance priority report.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.IntPredicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;

public class Q7_EquipmentPredictiveMaintenance {

    // Custom functional interface representing a pluggable maintenance recommendation strategy
    @FunctionalInterface
    interface MaintenanceStrategy {
        String recommend(Machine machine);
    }

    // Immutable data model representing industrial machine sensor telemetry
    static final class Machine {
        private final String machineId;
        private final double temperature;
        private final double vibrationLevel;
        private final double operatingHours;
        private final LocalDate lastMaintenanceDate;
        private final double loadPercentage;
        private final int failureCount;

        public Machine(String machineId, double temperature, double vibrationLevel, double operatingHours,
                       LocalDate lastMaintenanceDate, double loadPercentage, int failureCount) {
            // Validate machine identifier
            if (machineId == null || machineId.trim().isEmpty()) {
                throw new IllegalArgumentException("Machine ID must not be null or blank");
            }
            // Validate that sensor readings and counters are non-negative
            if (temperature < 0 || vibrationLevel < 0 || operatingHours < 0
                    || loadPercentage < 0 || failureCount < 0) {
                throw new IllegalArgumentException("Sensor telemetry and counts must be >= 0 for " + machineId);
            }
            // Validate that lastMaintenanceDate is present and not in the future
            if (lastMaintenanceDate == null || lastMaintenanceDate.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("Last maintenance date cannot be null or in the future for " + machineId);
            }
            this.machineId = machineId.trim();
            this.temperature = temperature;
            this.vibrationLevel = vibrationLevel;
            this.operatingHours = operatingHours;
            this.lastMaintenanceDate = lastMaintenanceDate;
            this.loadPercentage = loadPercentage;
            this.failureCount = failureCount;
        }

        public String getMachineId() {
            return machineId;
        }

        public double getTemperature() {
            return temperature;
        }

        public double getVibrationLevel() {
            return vibrationLevel;
        }

        public double getOperatingHours() {
            return operatingHours;
        }

        public LocalDate getLastMaintenanceDate() {
            return lastMaintenanceDate;
        }

        public double getLoadPercentage() {
            return loadPercentage;
        }

        public int getFailureCount() {
            return failureCount;
        }
    }

    public static void main(String[] args) {
        // Compute machine health score starting from 100 and applying penalty deductions, clamped at >= 0
        ToDoubleFunction<Machine> healthScoreCalculator = machine -> {
            double score = 100.0;
            if (machine.getTemperature() > 80.0) {
                score -= 20.0;
            }
            if (machine.getVibrationLevel() > 7.0) {
                score -= 25.0;
            }
            if (machine.getOperatingHours() > 5000.0) {
                score -= 15.0;
            }
            if (machine.getLoadPercentage() > 90.0) {
                score -= 20.0;
            }
            if (machine.getFailureCount() > 2) {
                score -= 20.0;
            }
            // Ensure health score never drops below 0
            return Math.max(0.0, score);
        };

        // IntPredicate checking whether a machine requires emergency maintenance (health score < 50)
        IntPredicate requiresEmergencyMaintenance = score -> score < 50;

        // Classify machine status based on its computed health score
        Function<Machine, String> recommendationClassifier = machine -> {
            int score = (int) Math.round(healthScoreCalculator.applyAsDouble(machine));
            if (requiresEmergencyMaintenance.test(score)) {
                return "IMMEDIATE MAINTENANCE";
            } else if (score <= 75) {
                return "SCHEDULED MAINTENANCE";
            } else {
                return "NORMAL";
            }
        };

        // Bind the classification function into the custom MaintenanceStrategy interface
        MaintenanceStrategy predictiveStrategy = recommendationClassifier::apply;

        // Demonstrate input validation rejecting invalid sensor readings or future maintenance dates
        System.out.println("========== TELEMETRY VALIDATION CHECK ==========");
        try {
            new Machine("M999", 72.0, 3.1, 1200, LocalDate.now().plusDays(5), 60.0, 0);
        } catch (IllegalArgumentException ex) {
            System.out.println("Validation caught invalid telemetry: " + ex.getMessage());
        }

        // Create sample factory machines matching key scenarios (M104 -> 25, M102 -> 55, M101 -> 85, plus extremes)
        LocalDate today = LocalDate.now();
        List<Machine> machines = Arrays.asList(
                new Machine("M101", 68.5, 4.2, 5400.0, today.minusDays(20), 72.0, 1), // -15 (hours) => 85
                new Machine("M102", 84.0, 7.6, 3200.0, today.minusDays(45), 82.0, 1), // -20 (temp) -25 (vib) => 55
                new Machine("M103", 92.0, 8.9, 6800.0, today.minusDays(90), 96.0, 4), // all penalties => 0
                new Machine("M104", 86.0, 6.4, 6100.0, today.minusDays(60), 94.0, 3), // -20 -15 -20 -20 => 25
                new Machine("M105", 62.0, 2.8, 1800.0, today.minusDays(10), 55.0, 0)  // no penalties => 100
        );

        // Sort machines ascending by health score so the most urgent machines appear first
        List<Machine> prioritizedMachines = machines.stream()
                .sorted(Comparator.comparingDouble(healthScoreCalculator)
                        .thenComparing(Machine::getMachineId))
                .collect(Collectors.toList());

        // Print the predictive maintenance priority report
        System.out.println("\n========== PREDICTIVE MAINTENANCE REPORT (URGENCY ORDER) ==========");
        System.out.printf("%-8s %7s %7s %8s %7s %5s %-12s %7s %-10s %-22s%n",
                "Machine", "Temp(C)", "Vib", "Hours", "Load%", "Fails", "LastMaint", "Health", "Emergency", "Recommendation");
        System.out.println("------------------------------------------------------------------------------------------------------------");
        prioritizedMachines.forEach(m -> {
            double health = healthScoreCalculator.applyAsDouble(m);
            boolean emergency = requiresEmergencyMaintenance.test((int) Math.round(health));
            String recommendation = predictiveStrategy.recommend(m);
            System.out.printf("%-8s %7.1f %7.1f %8.0f %7.1f %5d %-12s %7.0f %-10s %-22s%n",
                    m.getMachineId(), m.getTemperature(), m.getVibrationLevel(), m.getOperatingHours(),
                    m.getLoadPercentage(), m.getFailureCount(), m.getLastMaintenanceDate(),
                    health, emergency ? "YES" : "NO", recommendation);
        });

        // Print summary count of machines needing immediate emergency intervention
        long emergencyCount = prioritizedMachines.stream()
                .mapToInt(m -> (int) Math.round(healthScoreCalculator.applyAsDouble(m)))
                .filter(requiresEmergencyMaintenance)
                .count();
        System.out.println("\nTotal Machines Monitored        : " + prioritizedMachines.size());
        System.out.println("Emergency Maintenance Required  : " + emergencyCount);
    }
}
