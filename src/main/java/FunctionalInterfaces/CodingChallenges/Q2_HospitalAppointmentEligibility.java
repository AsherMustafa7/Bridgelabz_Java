package FunctionalInterfaces.CodingChallenges;

/*
Easy Question 2 (Healthcare): Hospital Appointment Eligibility Engine

A multi-specialty hospital schedules outpatient consultations based on medical
priority, insurance coverage, age, and the patient's available budget.

Problem Statement:
Build an appointment eligibility and billing verification engine using Java 8
functional interfaces and method references.
- Define a custom `@FunctionalInterface` named `EligibilityChecker` with
  `boolean isEligible(Patient patient)`.
- Eligibility rules:
  - CRITICAL -> always eligible (never rejected due to lack of insurance)
  - HIGH -> eligible only if insured
  - NORMAL -> eligible only if age > 18 AND insured
- Compute payable consultation fee using `Function<Patient, Double>`:
  - Insured patients receive a 40% discount (pay 60% of consultationFee).
  - Uninsured patients pay the full consultationFee.
- Verify affordability separately from eligibility using
  `BiPredicate<Patient, Double>` (`availableBudget >= payableAmount`).
- Print eligible patients who can afford the consultation along with rejected
  patients and their specific rejection reasons.

Hint =>
1. Create the `Patient` data model with `Priority` enum (`CRITICAL`, `HIGH`,
   `NORMAL`) and validate age >= 0, consultationFee > 0, availableBudget >= 0.
2. Implement `EligibilityChecker` via a method reference to a clean static rule
   evaluator.
3. Implement `Function<Patient, Double>` and `BiPredicate<Patient, Double>`
   using method references where applicable.
4. Keep eligibility verification and affordability verification decoupled so
   the system can report exact rejection causes.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Function;

public class Q2_HospitalAppointmentEligibility {

    // Enum representing triage priority levels for hospital appointments
    enum Priority {
        CRITICAL,
        HIGH,
        NORMAL
    }

    // Custom functional interface to evaluate appointment eligibility
    @FunctionalInterface
    interface EligibilityChecker {
        // Returns true if the given patient satisfies medical and policy rules
        boolean isEligible(Patient patient);
    }

    // Immutable data model representing a hospital patient requesting an appointment
    static class Patient {
        // Unique patient identifier
        private final String patientId;
        // Full name of the patient
        private final String name;
        // Age in years (must be >= 0)
        private final int age;
        // Assigned triage priority level
        private final Priority priority;
        // Whether the patient holds active health insurance
        private final boolean insured;
        // Base consultation fee before any insurance discount (must be > 0)
        private final double consultationFee;
        // Budget currently available to the patient for this visit (>= 0)
        private final double availableBudget;

        // Constructor validating patient details before instantiation
        public Patient(String patientId, String name, int age, Priority priority,
                       boolean insured, double consultationFee, double availableBudget) {
            // Ensure patient ID is valid
            if (patientId == null || patientId.trim().isEmpty()) {
                throw new IllegalArgumentException("Patient ID must not be null or empty.");
            }
            // Ensure patient name is valid
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Patient name must not be null or empty.");
            }
            // Ensure age is non-negative
            if (age < 0) {
                throw new IllegalArgumentException("Age cannot be negative: " + age);
            }
            // Ensure priority is provided
            if (priority == null) {
                throw new IllegalArgumentException("Priority must not be null.");
            }
            // Ensure consultation fee is strictly positive
            if (consultationFee <= 0) {
                throw new IllegalArgumentException("Consultation fee must be greater than 0: " + consultationFee);
            }
            // Ensure available budget is non-negative
            if (availableBudget < 0) {
                throw new IllegalArgumentException("Available budget cannot be negative: " + availableBudget);
            }

            // Assign validated fields
            this.patientId = patientId.trim();
            this.name = name.trim();
            this.age = age;
            this.priority = priority;
            this.insured = insured;
            this.consultationFee = consultationFee;
            this.availableBudget = availableBudget;
        }

        // Getter for patient ID
        public String getPatientId() {
            return patientId;
        }

        // Getter for patient name
        public String getName() {
            return name;
        }

        // Getter for age
        public int getAge() {
            return age;
        }

        // Getter for triage priority
        public Priority getPriority() {
            return priority;
        }

        // Getter for insurance status
        public boolean isInsured() {
            return insured;
        }

        // Getter for base consultation fee
        public double getConsultationFee() {
            return consultationFee;
        }

        // Getter for available budget
        public double getAvailableBudget() {
            return availableBudget;
        }

        // Instance method used via method reference to verify affordability
        public boolean canAfford(double payableAmount) {
            return this.availableBudget >= payableAmount;
        }
    }

    // Static method referenced by EligibilityChecker to enforce triage rules
    private static boolean evaluateEligibility(Patient patient) {
        // CRITICAL patients are always eligible regardless of insurance or age
        if (patient.getPriority() == Priority.CRITICAL) {
            return true;
        }
        // HIGH priority patients require active insurance
        if (patient.getPriority() == Priority.HIGH) {
            return patient.isInsured();
        }
        // NORMAL priority patients must be adults (age > 18) and insured
        return patient.getAge() > 18 && patient.isInsured();
    }

    // Static method referenced by Function<Patient, Double> to calculate payable fee
    private static double computePayableAmount(Patient patient) {
        // Insured patients receive a 40% discount; uninsured patients pay 100%
        return patient.isInsured()
                ? patient.getConsultationFee() * 0.60
                : patient.getConsultationFee();
    }

    // Helper method returning the specific medical/policy rejection reason
    private static String getIneligibilityReason(Patient patient) {
        // HIGH priority rejection occurs only when insurance is missing
        if (patient.getPriority() == Priority.HIGH && !patient.isInsured()) {
            return "Uninsured HIGH Priority Patient";
        }
        // NORMAL priority rejection can be due to age, insurance, or both
        if (patient.getPriority() == Priority.NORMAL) {
            if (patient.getAge() <= 18 && !patient.isInsured()) {
                return "Age <= 18 and Uninsured";
            }
            if (patient.getAge() <= 18) {
                return "Age Must Be > 18 for NORMAL Priority";
            }
            if (!patient.isInsured()) {
                return "Uninsured NORMAL Priority Patient";
            }
        }
        return "Ineligible";
    }

    public static void main(String[] args) {
        // Bind custom EligibilityChecker using a static method reference
        EligibilityChecker eligibilityChecker = Q2_HospitalAppointmentEligibility::evaluateEligibility;

        // Bind payable fee calculator using a static method reference
        Function<Patient, Double> payableCalculator = Q2_HospitalAppointmentEligibility::computePayableAmount;

        // Bind affordability verification using an instance method reference (separate from eligibility)
        BiPredicate<Patient, Double> affordabilityChecker = Patient::canAfford;

        // Prepare sample patients covering all priority, insurance, age, and budget cases
        List<Patient> patients = Arrays.asList(
                new Patient("P101", "Arjun", 32, Priority.HIGH, true, 1000.0, 800.0),
                new Patient("P102", "Riya", 16, Priority.NORMAL, true, 1000.0, 1000.0),
                new Patient("P103", "Manoj", 45, Priority.HIGH, false, 1500.0, 2000.0),
                new Patient("P104", "Sneha", 58, Priority.CRITICAL, false, 1200.0, 1500.0),
                new Patient("P105", "Kiran", 29, Priority.NORMAL, true, 1000.0, 450.0),
                new Patient("P106", "Dev", 40, Priority.CRITICAL, true, 2000.0, 1200.0),
                new Patient("P107", "Pooja", 25, Priority.NORMAL, false, 900.0, 1000.0),
                new Patient("P108", "Farhan", 18, Priority.NORMAL, true, 800.0, 1000.0)
        );

        // Print complete appointment evaluation report for all patients
        System.out.println("=== Hospital Appointment Evaluation Report ===");
        patients.stream()
                .map(patient -> {
                    // Step 1: Check eligibility using custom EligibilityChecker
                    if (!eligibilityChecker.isEligible(patient)) {
                        return String.format("%s %-8s REJECTED - Reason: %s",
                                patient.getPatientId(),
                                patient.getName(),
                                getIneligibilityReason(patient));
                    }

                    // Step 2: Calculate payable consultation amount after insurance discount
                    double payable = payableCalculator.apply(patient);

                    // Step 3: Verify affordability separately using BiPredicate
                    if (!affordabilityChecker.test(patient, payable)) {
                        return String.format("%s %-8s REJECTED - Reason: Insufficient Budget (Payable: %.1f, Budget: %.1f)",
                                patient.getPatientId(),
                                patient.getName(),
                                payable,
                                patient.getAvailableBudget());
                    }

                    // Step 4: Patient is both eligible and able to afford the consultation
                    return String.format("%s %-8s ELIGIBLE Payable: %.1f",
                            patient.getPatientId(),
                            patient.getName(),
                            payable);
                })
                // Print each formatted result using a method reference
                .forEach(System.out::println);

        // Print filtered list of confirmed appointments (eligible AND affordable)
        System.out.println("\n=== Confirmed Appointments (Eligible & Affordable) ===");
        patients.stream()
                .filter(eligibilityChecker::isEligible)
                .filter(patient -> affordabilityChecker.test(patient, payableCalculator.apply(patient)))
                .map(patient -> String.format("%s | %-8s | Priority: %-8s | Insured: %-5s | Payable: %.1f",
                        patient.getPatientId(),
                        patient.getName(),
                        patient.getPriority(),
                        patient.isInsured(),
                        payableCalculator.apply(patient)))
                .forEach(System.out::println);
    }
}
