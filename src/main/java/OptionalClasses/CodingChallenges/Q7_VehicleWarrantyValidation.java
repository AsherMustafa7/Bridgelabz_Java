package OptionalClasses.CodingChallenges;

/*
Question 7 (Medium) - Automotive: Vehicle Service History and Warranty Validation
Problem Statement:
Design a vehicle warranty validation module that looks up a vehicle by ID, validates purchase date,
odometer reading, and warranty duration, and accurately determines whether the vehicle's warranty
is ACTIVE, EXPIRED (stating whether date, mileage, or both were exceeded), DETAILS UNAVAILABLE
(when warranty data is absent), or VEHICLE NOT FOUND. Missing service history must never invalidate
an otherwise active warranty.

Hint =>
1. Create immutable Warranty and Vehicle models using OptionalLong for odometer, Optional<Warranty>, and Optional<List<String>> for service history.
2. Create a custom VehicleNotFoundException and throw it via Optional.orElseThrow() when lookup fails.
3. Validate purchaseDate (not in future), odometerReading (>= 0), and warranty duration (> 0).
4. Use Optional.flatMap() to extract warranty, filter() to verify expiry date and mileage limit, and map() to compute remaining Period via java.time.Period.between().
5. Clearly distinguish VEHICLE NOT FOUND, DETAILS UNAVAILABLE, EXPIRED (with exact reason), and ACTIVE (with remaining years/months/days and km).

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalLong;

public class Q7_VehicleWarrantyValidation {

    // Enum representing supported warranty plans
    public enum WarrantyType {
        STANDARD,
        EXTENDED
    }

    // Custom runtime exception thrown when a requested vehicle ID does not exist
    public static class VehicleNotFoundException extends RuntimeException {
        public VehicleNotFoundException(String message) {
            super(message);
        }
    }

    // Immutable Warranty entity storing duration, coverage mileage, and warranty tier
    public static final class Warranty {
        private final int durationYears;
        private final long maxCoveredKm;
        private final WarrantyType type;

        // Constructor validates positive warranty duration and non-negative mileage limit
        public Warranty(int durationYears, long maxCoveredKm, WarrantyType type) {
            if (durationYears <= 0) {
                throw new IllegalArgumentException("Warranty durationYears must be greater than 0.");
            }
            if (maxCoveredKm < 0) {
                throw new IllegalArgumentException("Warranty maxCoveredKm cannot be negative.");
            }
            this.durationYears = durationYears;
            this.maxCoveredKm = maxCoveredKm;
            this.type = Objects.requireNonNull(type, "Warranty type must not be null.");
        }

        // Getter for warranty duration in years
        public int getDurationYears() {
            return durationYears;
        }

        // Getter for maximum covered kilometers
        public long getMaxCoveredKm() {
            return maxCoveredKm;
        }

        // Getter for warranty type (STANDARD or EXTENDED)
        public WarrantyType getType() {
            return type;
        }
    }

    // Immutable Vehicle entity using Optional wrappers for nullable or optional records
    public static final class Vehicle {
        private final String vehicleId;
        private final String ownerName;
        private final LocalDate purchaseDate;
        private final OptionalLong odometerReading;
        private final Optional<Warranty> warranty;
        private final Optional<List<String>> serviceHistory;

        // Constructor validates required fields and non-negative odometer reading
        public Vehicle(String vehicleId, String ownerName, LocalDate purchaseDate,
                       OptionalLong odometerReading, Optional<Warranty> warranty,
                       Optional<List<String>> serviceHistory) {
            if (vehicleId == null || vehicleId.trim().isEmpty()) {
                throw new IllegalArgumentException("Vehicle ID must not be empty.");
            }
            this.vehicleId = vehicleId;
            this.ownerName = Objects.requireNonNull(ownerName, "Owner name must not be null.");
            this.purchaseDate = Objects.requireNonNull(purchaseDate, "Purchase date must not be null.");
            this.odometerReading = Objects.requireNonNull(odometerReading, "Odometer OptionalLong must not be null.");

            // Ensure odometer reading, when present, is non-negative
            if (this.odometerReading.isPresent() && this.odometerReading.getAsLong() < 0) {
                throw new IllegalArgumentException("Odometer reading cannot be negative.");
            }

            this.warranty = Objects.requireNonNull(warranty, "Warranty Optional must not be null.");
            // Defensively wrap service history list as unmodifiable if present
            this.serviceHistory = Objects.requireNonNull(serviceHistory, "Service history Optional must not be null.")
                    .map(list -> Collections.unmodifiableList(new ArrayList<>(list)));
        }

        // Getter for vehicle ID
        public String getVehicleId() {
            return vehicleId;
        }

        // Getter for owner name
        public String getOwnerName() {
            return ownerName;
        }

        // Getter for vehicle purchase date
        public LocalDate getPurchaseDate() {
            return purchaseDate;
        }

        // Getter for optional odometer reading in kilometers
        public OptionalLong getOdometerReading() {
            return odometerReading;
        }

        // Getter for optional warranty details
        public Optional<Warranty> getWarranty() {
            return warranty;
        }

        // Getter for optional service history list
        public Optional<List<String>> getServiceHistory() {
            return serviceHistory;
        }
    }

    // Repository storing vehicle records with Optional lookup
    public static class VehicleRepository {
        private final Map<String, Vehicle> vehicleStore = new HashMap<>();

        // Populates repository from a list of vehicles
        public VehicleRepository(List<Vehicle> vehicles) {
            if (vehicles != null) {
                for (Vehicle vehicle : vehicles) {
                    vehicleStore.put(vehicle.getVehicleId(), vehicle);
                }
            }
        }

        // Finds a vehicle by ID, returning Optional.empty() when absent or null
        public Optional<Vehicle> findByVehicleId(String id) {
            if (id == null) {
                return Optional.empty();
            }
            return Optional.ofNullable(vehicleStore.get(id));
        }
    }

    // Immutable summary representing an active warranty's remaining validity
    public static final class ActiveWarrantyDetails {
        private final LocalDate expiryDate;
        private final Period remainingPeriod;
        private final long remainingKm;
        private final WarrantyType warrantyType;

        // Constructor holds calculated expiry date, remaining period, and remaining km
        public ActiveWarrantyDetails(LocalDate expiryDate, Period remainingPeriod,
                                     long remainingKm, WarrantyType warrantyType) {
            this.expiryDate = expiryDate;
            this.remainingPeriod = remainingPeriod;
            this.remainingKm = remainingKm;
            this.warrantyType = warrantyType;
        }

        // Getter for expiry date
        public LocalDate getExpiryDate() {
            return expiryDate;
        }

        // Getter for remaining time period
        public Period getRemainingPeriod() {
            return remainingPeriod;
        }

        // Getter for remaining mileage coverage
        public long getRemainingKm() {
            return remainingKm;
        }

        // Getter for warranty type
        public WarrantyType getWarrantyType() {
            return warrantyType;
        }
    }

    // Service performing warranty validation using Optional flatMap, filter, map, and orElseThrow
    public static class WarrantyValidationService {
        private final VehicleRepository repository;

        // Constructor injects VehicleRepository
        public WarrantyValidationService(VehicleRepository repository) {
            this.repository = Objects.requireNonNull(repository, "VehicleRepository must not be null.");
        }

        // Evaluates warranty status for a given vehicle ID on the specified evaluation date
        public String validateWarranty(String vehicleId, LocalDate evaluationDate) {
            Objects.requireNonNull(evaluationDate, "Evaluation date must not be null.");

            // Lookup vehicle or throw VehicleNotFoundException if missing
            Vehicle vehicle = repository.findByVehicleId(vehicleId)
                    .orElseThrow(() -> new VehicleNotFoundException("Vehicle ID '" + vehicleId + "' not found in registry."));

            // Validate purchase date is not in the future relative to the evaluation date
            if (vehicle.getPurchaseDate().isAfter(evaluationDate)) {
                throw new IllegalArgumentException(
                        "Invalid purchase date for " + vehicleId + ": purchase date "
                                + vehicle.getPurchaseDate() + " is in the future relative to " + evaluationDate + ".");
            }

            // Validate odometer reading presence and non-negative value
            if (!vehicle.getOdometerReading().isPresent()) {
                return buildReport(vehicle, "DETAILS UNAVAILABLE",
                        "Odometer reading is missing; mileage eligibility cannot be verified.");
            }
            long currentOdometer = vehicle.getOdometerReading().getAsLong();

            // Check whether warranty details are attached to the vehicle
            Optional<Vehicle> vehicleOpt = Optional.of(vehicle);
            Optional<Warranty> warrantyOpt = vehicleOpt.flatMap(Vehicle::getWarranty);
            if (!warrantyOpt.isPresent()) {
                return buildReport(vehicle, "DETAILS UNAVAILABLE",
                        "No warranty record found for this vehicle.");
            }

            // Use Optional flatMap -> filter -> map pipeline to validate active warranty and compute remaining Period
            Optional<ActiveWarrantyDetails> activeDetailsOpt = vehicleOpt
                    .flatMap(Vehicle::getWarranty)
                    .filter(w -> !evaluationDate.isAfter(vehicle.getPurchaseDate().plusYears(w.getDurationYears())))
                    .filter(w -> currentOdometer <= w.getMaxCoveredKm())
                    .map(w -> {
                        LocalDate expiryDate = vehicle.getPurchaseDate().plusYears(w.getDurationYears());
                        Period remaining = Period.between(evaluationDate, expiryDate);
                        long remainingKm = w.getMaxCoveredKm() - currentOdometer;
                        return new ActiveWarrantyDetails(expiryDate, remaining, remainingKm, w.getType());
                    });

            // Format ACTIVE report if valid, otherwise compute the exact EXPIRED reason
            return activeDetailsOpt
                    .map(details -> {
                        Period p = details.getRemainingPeriod();
                        String detailMessage = String.format(
                                "Type=%s | Expires=%s | Remaining=%d Year(s), %d Month(s), %d Day(s) | Remaining Coverage=%d KM",
                                details.getWarrantyType(),
                                details.getExpiryDate(),
                                p.getYears(),
                                p.getMonths(),
                                p.getDays(),
                                details.getRemainingKm()
                        );
                        return buildReport(vehicle, "ACTIVE", detailMessage);
                    })
                    .orElseGet(() -> {
                        // Warranty is present here; determine exact expiration reason (date, km, or both)
                        Warranty w = warrantyOpt.orElseThrow(IllegalStateException::new);
                        LocalDate expiryDate = vehicle.getPurchaseDate().plusYears(w.getDurationYears());
                        boolean dateExpired = evaluationDate.isAfter(expiryDate);
                        boolean kmExceeded = currentOdometer > w.getMaxCoveredKm();

                        String reason;
                        if (dateExpired && kmExceeded) {
                            reason = String.format(
                                    "Warranty period expired on %s AND odometer (%d KM) exceeded limit (%d KM).",
                                    expiryDate, currentOdometer, w.getMaxCoveredKm());
                        } else if (dateExpired) {
                            reason = String.format(
                                    "Warranty period expired on %s (duration: %d Year(s)).",
                                    expiryDate, w.getDurationYears());
                        } else {
                            reason = String.format(
                                    "Odometer reading (%d KM) exceeded max coverage limit (%d KM).",
                                    currentOdometer, w.getMaxCoveredKm());
                        }
                        return buildReport(vehicle, "EXPIRED", reason);
                    });
        }

        // Builds a formatted summary line block for a single vehicle; missing service history never invalidates warranty
        private String buildReport(Vehicle vehicle, String status, String details) {
            String odometerDisplay = vehicle.getOdometerReading().isPresent()
                    ? vehicle.getOdometerReading().getAsLong() + " KM"
                    : "Not Recorded";

            // Safely summarize optional service history without affecting warranty status
            String serviceHistorySummary = vehicle.getServiceHistory()
                    .filter(list -> !list.isEmpty())
                    .map(list -> list.size() + " record(s) available")
                    .orElse("Not Available (does not affect warranty)");

            return String.format(
                    "Vehicle ID      : %s | Owner: %s%n"
                            + "Purchase Date   : %s | Odometer: %s%n"
                            + "Service History : %s%n"
                            + "Warranty Status : %s%n"
                            + "Details         : %s",
                    vehicle.getVehicleId(),
                    vehicle.getOwnerName(),
                    vehicle.getPurchaseDate(),
                    odometerDisplay,
                    serviceHistorySummary,
                    status,
                    details
            );
        }
    }

    // Entry point executing warranty checks for all sample vehicles plus a missing vehicle ID
    public static void main(String[] args) {
        // Fixed evaluation date from problem specification
        LocalDate evaluationDate = LocalDate.of(2026, 12, 2);

        // Initialize sample vehicles matching problem inputs
        List<Vehicle> vehicles = Arrays.asList(
                new Vehicle(
                        "V101", "Rahul", LocalDate.of(2024, 1, 10),
                        OptionalLong.of(15000L),
                        Optional.of(new Warranty(2, 50000L, WarrantyType.STANDARD)),
                        Optional.of(Arrays.asList("2024-07-10: Periodic Service", "2025-01-15: Brake Inspection"))
                ),
                new Vehicle(
                        "V102", "Anita", LocalDate.of(2021, 5, 20),
                        OptionalLong.of(70000L),
                        Optional.of(new Warranty(3, 60000L, WarrantyType.EXTENDED)),
                        Optional.of(Arrays.asList("2022-05-20: Annual Service", "2023-05-22: Transmission Check"))
                ),
                new Vehicle(
                        "V103", "Vikram", LocalDate.of(2025, 3, 15),
                        OptionalLong.of(8000L),
                        Optional.empty(),
                        Optional.empty()
                ),
                new Vehicle(
                        "V104", "Meera", LocalDate.of(2025, 6, 1),
                        OptionalLong.of(20000L),
                        Optional.of(new Warranty(2, 40000L, WarrantyType.STANDARD)),
                        Optional.empty()
                )
        );

        // Instantiate repository and validation service
        VehicleRepository repository = new VehicleRepository(vehicles);
        WarrantyValidationService service = new WarrantyValidationService(repository);

        // IDs to validate, including V999 to demonstrate VehicleNotFoundException
        List<String> idsToCheck = Arrays.asList("V101", "V102", "V103", "V104", "V999");

        System.out.println("========== WARRANTY VALIDATION ==========");
        System.out.println("Evaluation Date : " + evaluationDate);
        System.out.println("-----------------------------------------");

        for (String id : idsToCheck) {
            try {
                // Validate warranty and display formatted result
                String result = service.validateWarranty(id, evaluationDate);
                System.out.println(result);
            } catch (VehicleNotFoundException ex) {
                // Gracefully display VEHICLE NOT FOUND status
                System.out.println("Vehicle ID      : " + id);
                System.out.println("Warranty Status : VEHICLE NOT FOUND");
                System.out.println("Details         : " + ex.getMessage());
            }
            System.out.println("-----------------------------------------");
        }
    }
}
