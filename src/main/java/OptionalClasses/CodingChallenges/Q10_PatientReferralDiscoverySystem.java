package OptionalClasses.CodingChallenges;

/*
Question 10 (Hard) - Healthcare: Distributed Patient Referral and Specialist Discovery System
Problem Statement:
Build a distributed patient referral and specialist discovery system organized into five stages:
1. Retrieve patients via Optional<Patient> (throwing PatientNotFoundException when missing) and inspect optional medical history via flatMap() without blocking referrals when history is absent.
2. Search the patient's preferred hospital branch first, filtering specialists by specialization, availability, insurance acceptance, and present OptionalInt appointment slot.
3. Lazily search alternative hospital branches within the patient's maxTravelDistanceKm, ranking candidates by shortest distance, highest experience, and lowest consultation fee.
4. Resolve appointments through SpecialistResolver, formatting confirmed bookings with Optional.map() or returning a manual review referral message via Optional.orElseGet().
5. Generate healthcare referral analytics using Java Stream API and Collectors.

Hint =>
1. Create immutable MedicalHistory, Specialist (with OptionalInt appointmentSlot), HospitalBranch, and Patient (with Optional<MedicalHistory>) models.
2. Implement PatientRepository with Optional<Patient> findById(String id) and custom PatientNotFoundException.
3. Implement preferred-branch specialist lookup followed by Java 8 lazy orElseGet() alternative-branch search within maxTravelDistanceKm.
4. Sort alternative specialist candidates by distance asc, experienceYears desc, and fee asc.
5. Aggregate referral counts, branch-wise allocations, average specialist experience, and total consultation fees via Stream Collectors.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;
import java.util.stream.Collectors;

public class Q10_PatientReferralDiscoverySystem {

    // Enum classifying how a patient referral was resolved
    public enum ReferralOutcomeType {
        PREFERRED_BRANCH,
        ALTERNATIVE_BRANCH,
        MANUAL_REVIEW
    }

    // Custom runtime exception thrown when a requested patient ID is missing
    public static class PatientNotFoundException extends RuntimeException {
        public PatientNotFoundException(String message) {
            super(message);
        }
    }

    // Immutable MedicalHistory holding prior clinical notes and recommended specialization
    public static final class MedicalHistory {
        private final String notes;
        private final String recommendedSpecialization;

        // Constructor initializes medical history fields
        public MedicalHistory(String notes, String recommendedSpecialization) {
            this.notes = Objects.requireNonNull(notes, "Medical notes must not be null.");
            this.recommendedSpecialization = Objects.requireNonNull(
                    recommendedSpecialization, "Recommended specialization must not be null.");
        }

        // Getter for medical notes
        public String getNotes() {
            return notes;
        }

        // Getter for recommended specialization from prior records
        public String getRecommendedSpecialization() {
            return recommendedSpecialization;
        }
    }

    // Immutable Specialist entity with OptionalInt appointment slot and accepted insurance set
    public static final class Specialist {
        private final String id;
        private final String name;
        private final String specialization;
        private final int experienceYears;
        private final double fee;
        private final boolean available;
        private final Set<String> acceptedInsurers;
        private final OptionalInt appointmentSlot;

        // Constructor validates numeric fields and defensively copies accepted insurers
        public Specialist(String id, String name, String specialization, int experienceYears,
                          double fee, boolean available, Set<String> acceptedInsurers,
                          OptionalInt appointmentSlot) {
            if (experienceYears < 0) {
                throw new IllegalArgumentException("Experience years cannot be negative.");
            }
            if (fee < 0) {
                throw new IllegalArgumentException("Consultation fee cannot be negative.");
            }
            this.id = Objects.requireNonNull(id, "Specialist ID must not be null.");
            this.name = Objects.requireNonNull(name, "Specialist name must not be null.");
            this.specialization = Objects.requireNonNull(specialization, "Specialization must not be null.");
            this.experienceYears = experienceYears;
            this.fee = fee;
            this.available = available;
            this.acceptedInsurers = Collections.unmodifiableSet(
                    new HashSet<>(Objects.requireNonNull(acceptedInsurers, "Accepted insurers must not be null.")));
            this.appointmentSlot = Objects.requireNonNull(appointmentSlot, "Appointment slot OptionalInt must not be null.");
        }

        // Getter for specialist ID
        public String getId() {
            return id;
        }

        // Getter for specialist name
        public String getName() {
            return name;
        }

        // Getter for medical specialization
        public String getSpecialization() {
            return specialization;
        }

        // Getter for years of experience
        public int getExperienceYears() {
            return experienceYears;
        }

        // Getter for consultation fee
        public double getFee() {
            return fee;
        }

        // Indicates whether the specialist is currently accepting appointments
        public boolean isAvailable() {
            return available;
        }

        // Getter for unmodifiable set of accepted insurance providers
        public Set<String> getAcceptedInsurers() {
            return acceptedInsurers;
        }

        // Getter for optional appointment slot number
        public OptionalInt getAppointmentSlot() {
            return appointmentSlot;
        }
    }

    // Immutable HospitalBranch containing location, distance, and assigned specialists
    public static final class HospitalBranch {
        private final String id;
        private final String name;
        private final String location;
        private final double distanceKm;
        private final List<Specialist> specialists;

        // Constructor validates distance and defensively copies specialists list
        public HospitalBranch(String id, String name, String location, double distanceKm,
                              List<Specialist> specialists) {
            if (distanceKm < 0) {
                throw new IllegalArgumentException("Branch distance cannot be negative.");
            }
            this.id = Objects.requireNonNull(id, "Branch ID must not be null.");
            this.name = Objects.requireNonNull(name, "Branch name must not be null.");
            this.location = Objects.requireNonNull(location, "Location must not be null.");
            this.distanceKm = distanceKm;
            this.specialists = Collections.unmodifiableList(
                    new ArrayList<>(Objects.requireNonNull(specialists, "Specialists list must not be null.")));
        }

        // Getter for branch ID
        public String getId() {
            return id;
        }

        // Getter for branch name
        public String getName() {
            return name;
        }

        // Getter for branch location
        public String getLocation() {
            return location;
        }

        // Getter for travel distance in kilometers
        public double getDistanceKm() {
            return distanceKm;
        }

        // Getter for unmodifiable list of specialists at this branch
        public List<Specialist> getSpecialists() {
            return specialists;
        }
    }

    // Immutable Patient entity with optional previous medical records
    public static final class Patient {
        private final String id;
        private final String name;
        private final String requiredSpecialization;
        private final String preferredBranchId;
        private final double maxTravelDistanceKm;
        private final String insuranceProvider;
        private final Optional<MedicalHistory> previousMedicalRecords;

        // Constructor validates travel distance and stores immutable patient details
        public Patient(String id, String name, String requiredSpecialization, String preferredBranchId,
                       double maxTravelDistanceKm, String insuranceProvider,
                       Optional<MedicalHistory> previousMedicalRecords) {
            if (maxTravelDistanceKm <= 0) {
                throw new IllegalArgumentException("Max travel distance must be positive.");
            }
            this.id = Objects.requireNonNull(id, "Patient ID must not be null.");
            this.name = Objects.requireNonNull(name, "Patient name must not be null.");
            this.requiredSpecialization = Objects.requireNonNull(requiredSpecialization, "Specialization must not be null.");
            this.preferredBranchId = Objects.requireNonNull(preferredBranchId, "Preferred branch ID must not be null.");
            this.maxTravelDistanceKm = maxTravelDistanceKm;
            this.insuranceProvider = Objects.requireNonNull(insuranceProvider, "Insurance provider must not be null.");
            this.previousMedicalRecords = Objects.requireNonNull(
                    previousMedicalRecords, "Previous medical records Optional must not be null.");
        }

        // Getter for patient ID
        public String getId() {
            return id;
        }

        // Getter for patient name
        public String getName() {
            return name;
        }

        // Getter for stated required specialization
        public String getRequiredSpecialization() {
            return requiredSpecialization;
        }

        // Getter for preferred hospital branch ID
        public String getPreferredBranchId() {
            return preferredBranchId;
        }

        // Getter for maximum acceptable travel distance in kilometers
        public double getMaxTravelDistanceKm() {
            return maxTravelDistanceKm;
        }

        // Getter for patient's insurance provider
        public String getInsuranceProvider() {
            return insuranceProvider;
        }

        // Getter for optional previous medical records
        public Optional<MedicalHistory> getPreviousMedicalRecords() {
            return previousMedicalRecords;
        }
    }

    // Immutable ReferralResult pairing a matched branch and specialist
    public static final class ReferralResult {
        private final Patient patient;
        private final HospitalBranch branch;
        private final Specialist specialist;
        private final ReferralOutcomeType outcomeType;
        private final String effectiveSpecialization;
        private final String medicalHistoryStatus;

        // Constructor initializes matched referral details
        public ReferralResult(Patient patient, HospitalBranch branch, Specialist specialist,
                              ReferralOutcomeType outcomeType, String effectiveSpecialization,
                              String medicalHistoryStatus) {
            this.patient = patient;
            this.branch = branch;
            this.specialist = specialist;
            this.outcomeType = outcomeType;
            this.effectiveSpecialization = effectiveSpecialization;
            this.medicalHistoryStatus = medicalHistoryStatus;
        }

        // Getter for patient
        public Patient getPatient() {
            return patient;
        }

        // Getter for assigned hospital branch
        public HospitalBranch getBranch() {
            return branch;
        }

        // Getter for assigned specialist
        public Specialist getSpecialist() {
            return specialist;
        }

        // Getter for referral outcome type
        public ReferralOutcomeType getOutcomeType() {
            return outcomeType;
        }

        // Getter for specialization used for matching
        public String getEffectiveSpecialization() {
            return effectiveSpecialization;
        }

        // Getter for medical history availability summary
        public String getMedicalHistoryStatus() {
            return medicalHistoryStatus;
        }
    }

    // Immutable record capturing both confirmed referrals and manual review outcomes for analytics
    public static final class ReferralRecord {
        private final Patient patient;
        private final Optional<ReferralResult> referralResult;
        private final ReferralOutcomeType outcomeType;
        private final String summary;

        // Constructor stores full referral outcome and human-readable summary
        public ReferralRecord(Patient patient, Optional<ReferralResult> referralResult,
                              ReferralOutcomeType outcomeType, String summary) {
            this.patient = patient;
            this.referralResult = referralResult;
            this.outcomeType = outcomeType;
            this.summary = summary;
        }

        // Getter for patient
        public Patient getPatient() {
            return patient;
        }

        // Getter for optional confirmed referral result
        public Optional<ReferralResult> getReferralResult() {
            return referralResult;
        }

        // Getter for referral outcome category
        public ReferralOutcomeType getOutcomeType() {
            return outcomeType;
        }

        // Getter for formatted referral summary text
        public String getSummary() {
            return summary;
        }
    }

    // Stage 1: Repository providing null-safe Optional patient lookup
    public static class PatientRepository {
        private final Map<String, Patient> patientStore = new HashMap<>();

        // Populates repository from a list of patients
        public PatientRepository(List<Patient> patients) {
            if (patients != null) {
                for (Patient patient : patients) {
                    patientStore.put(patient.getId(), patient);
                }
            }
        }

        // Looks up a patient by ID, returning Optional.empty() when absent or null
        public Optional<Patient> findById(String id) {
            if (id == null) {
                return Optional.empty();
            }
            return Optional.ofNullable(patientStore.get(id));
        }
    }

    // Stage 2, 3 & 4: Resolves preferred or lazy alternative specialist referrals
    public static class SpecialistResolver {
        private final PatientRepository patientRepository;
        private final Map<String, HospitalBranch> branchMap;

        // Constructor initializes patient repository and immutable branch index
        public SpecialistResolver(PatientRepository patientRepository, List<HospitalBranch> branches) {
            this.patientRepository = Objects.requireNonNull(patientRepository, "PatientRepository must not be null.");
            Map<String, HospitalBranch> map = new HashMap<>();
            for (HospitalBranch branch : branches) {
                map.put(branch.getId(), branch);
            }
            this.branchMap = Collections.unmodifiableMap(map);
        }

        // Checks whether a specialist matches specialization, availability, insurance, and has an open slot
        private boolean isEligibleSpecialist(Specialist specialist, String specialization, String insuranceProvider) {
            return Optional.ofNullable(specialist)
                    .filter(s -> s.getSpecialization().equalsIgnoreCase(specialization))
                    .filter(Specialist::isAvailable)
                    .filter(s -> s.getAcceptedInsurers().contains(insuranceProvider))
                    .filter(s -> s.getAppointmentSlot().isPresent())
                    .isPresent();
        }

        // Stage 2: Searches preferred hospital branch first via Optional<HospitalBranch>
        private Optional<ReferralResult> searchPreferredBranch(Patient patient, String specialization, String historyStatus) {
            // Rank specialists within preferred branch by highest experience then lowest fee
            Comparator<Specialist> inBranchComparator = Comparator
                    .comparingInt(Specialist::getExperienceYears).reversed()
                    .thenComparingDouble(Specialist::getFee);

            return Optional.ofNullable(branchMap.get(patient.getPreferredBranchId()))
                    .filter(branch -> branch.getDistanceKm() <= patient.getMaxTravelDistanceKm())
                    .flatMap(branch -> branch.getSpecialists().stream()
                            .filter(s -> isEligibleSpecialist(s, specialization, patient.getInsuranceProvider()))
                            .sorted(inBranchComparator)
                            .findFirst()
                            .map(specialist -> new ReferralResult(
                                    patient, branch, specialist,
                                    ReferralOutcomeType.PREFERRED_BRANCH,
                                    specialization, historyStatus
                            )));
        }

        // Stage 3: Lazily searches alternative branches within maxTravelDistanceKm
        private Optional<ReferralResult> searchAlternativeBranches(Patient patient, String specialization, String historyStatus) {
            // Sort by shortest distance -> highest experience -> lowest fee
            Comparator<ReferralResult> alternativeComparator = Comparator
                    .comparingDouble((ReferralResult r) -> r.getBranch().getDistanceKm())
                    .thenComparing(Comparator.comparingInt((ReferralResult r) -> r.getSpecialist().getExperienceYears()).reversed())
                    .thenComparingDouble(r -> r.getSpecialist().getFee());

            return branchMap.values().stream()
                    .filter(branch -> !branch.getId().equals(patient.getPreferredBranchId()))
                    .filter(branch -> branch.getDistanceKm() <= patient.getMaxTravelDistanceKm())
                    .flatMap(branch -> branch.getSpecialists().stream()
                            .filter(s -> isEligibleSpecialist(s, specialization, patient.getInsuranceProvider()))
                            .map(specialist -> new ReferralResult(
                                    patient, branch, specialist,
                                    ReferralOutcomeType.ALTERNATIVE_BRANCH,
                                    specialization, historyStatus
                            )))
                    .sorted(alternativeComparator)
                    .findFirst();
        }

        // Stage 4: Resolves an Optional<ReferralResult> using preferred-first and lazy orElseGet() fallback
        public Optional<ReferralResult> resolveReferral(Patient patient) {
            // Stage 1: Use Optional.flatMap() to inspect previous medical records; continue with stated specialization if absent
            Optional<Patient> patientOpt = Optional.of(patient);
            String effectiveSpecialization = patientOpt
                    .flatMap(Patient::getPreviousMedicalRecords)
                    .map(MedicalHistory::getRecommendedSpecialization)
                    .filter(spec -> !spec.trim().isEmpty())
                    .orElse(patient.getRequiredSpecialization());

            String historyStatus = patientOpt
                    .flatMap(Patient::getPreviousMedicalRecords)
                    .map(history -> "Available (" + history.getNotes() + ")")
                    .orElse("Missing (proceeding with stated specialization)");

            // Stage 2: Search preferred branch first; Stage 3: Lazily fall back to alternative branches only if needed
            return searchPreferredBranch(patient, effectiveSpecialization, historyStatus)
                    .map(Optional::of)
                    .orElseGet(() -> searchAlternativeBranches(patient, effectiveSpecialization, historyStatus));
        }

        // Helper returning Optional<Specialist> directly for callers needing just the specialist
        public Optional<Specialist> resolveSpecialist(String patientId) {
            Patient patient = patientRepository.findById(patientId)
                    .orElseThrow(() -> new PatientNotFoundException("Patient ID '" + patientId + "' not found."));
            return resolveReferral(patient).map(ReferralResult::getSpecialist);
        }

        // Full end-to-end referral execution returning ReferralRecord with formatted summary
        public ReferralRecord referPatient(String patientId) {
            // Stage 1: Lookup patient or throw PatientNotFoundException
            Patient patient = patientRepository.findById(patientId)
                    .orElseThrow(() -> new PatientNotFoundException("Patient ID '" + patientId + "' not found."));

            Optional<ReferralResult> referralOpt = resolveReferral(patient);

            // Stage 4: Format confirmed appointment via Optional.map() or manual review via Optional.orElseGet()
            String summary = referralOpt
                    .map(result -> {
                        Specialist sp = result.getSpecialist();
                        HospitalBranch br = result.getBranch();
                        int slotNumber = sp.getAppointmentSlot().orElse(-1);
                        return String.format(
                                "Patient      : %s (%s) | Specialization: %s | Insurance: %s%n"
                                        + "History      : %s%n"
                                        + "Outcome      : %s%n"
                                        + "Hospital     : %s (%s, %.0f KM)%n"
                                        + "Specialist   : %s (%s, %d Yrs Exp) | Fee: %.0f | Slot: #%d",
                                patient.getName(), patient.getId(), result.getEffectiveSpecialization(),
                                patient.getInsuranceProvider(), result.getMedicalHistoryStatus(),
                                result.getOutcomeType(), br.getName(), br.getId(), br.getDistanceKm(),
                                sp.getName(), sp.getId(), sp.getExperienceYears(), sp.getFee(), slotNumber
                        );
                    })
                    .orElseGet(() -> String.format(
                            "Patient      : %s (%s) | Specialization: %s | Insurance: %s%n"
                                    + "Outcome      : MANUAL_REVIEW%n"
                                    + "Message      : No eligible specialist found within %.0f KM travel limit. Escalated for Manual Review Referral.",
                            patient.getName(), patient.getId(), patient.getRequiredSpecialization(),
                            patient.getInsuranceProvider(), patient.getMaxTravelDistanceKm()
                    ));

            ReferralOutcomeType outcome = referralOpt
                    .map(ReferralResult::getOutcomeType)
                    .orElse(ReferralOutcomeType.MANUAL_REVIEW);

            return new ReferralRecord(patient, referralOpt, outcome, summary);
        }
    }

    // Stage 5: Prints individual referral reports and aggregated healthcare analytics using Stream API & Collectors
    private static void printReferralReportAndAnalytics(List<ReferralRecord> records) {
        System.out.println("========== SPECIALIST REFERRAL REPORT ==========");
        for (ReferralRecord record : records) {
            System.out.println(record.getSummary());
            System.out.println("------------------------------------------------");
        }

        // Compute outcome counts via Stream API
        long totalPatients = records.size();
        long preferredReferrals = records.stream()
                .filter(r -> r.getOutcomeType() == ReferralOutcomeType.PREFERRED_BRANCH)
                .count();
        long alternativeReferrals = records.stream()
                .filter(r -> r.getOutcomeType() == ReferralOutcomeType.ALTERNATIVE_BRANCH)
                .count();
        long manualReferrals = records.stream()
                .filter(r -> r.getOutcomeType() == ReferralOutcomeType.MANUAL_REVIEW)
                .count();

        // Extract confirmed ReferralResult objects safely without calling unchecked Optional.get()
        List<ReferralResult> confirmedReferrals = records.stream()
                .map(ReferralRecord::getReferralResult)
                .filter(Optional::isPresent)
                .map(opt -> opt.orElseThrow(IllegalStateException::new))
                .collect(Collectors.toList());

        // Compute branch-wise patient allocation via Collectors.groupingBy
        Map<String, Long> branchAllocation = confirmedReferrals.stream()
                .collect(Collectors.groupingBy(
                        r -> r.getBranch().getId() + " - " + r.getBranch().getName(),
                        Collectors.counting()
                ));

        // Compute average specialist experience and total consultation fees via Collectors
        double averageExperience = confirmedReferrals.stream()
                .collect(Collectors.averagingInt(r -> r.getSpecialist().getExperienceYears()));
        double totalConsultationFees = confirmedReferrals.stream()
                .collect(Collectors.summingDouble(r -> r.getSpecialist().getFee()));

        System.out.println();
        System.out.println("========== REFERRAL ANALYTICS ==========");
        System.out.println("Total Patients Processed     : " + totalPatients);
        System.out.println("Preferred-Branch Referrals   : " + preferredReferrals);
        System.out.println("Alternative-Branch Referrals : " + alternativeReferrals);
        System.out.println("Manual Review Referrals      : " + manualReferrals);
        System.out.println("Branch-Wise Allocation       :");
        if (branchAllocation.isEmpty()) {
            System.out.println("  None");
        } else {
            branchAllocation.forEach((branchLabel, count) ->
                    System.out.printf("  - %-28s : %d patient(s)%n", branchLabel, count));
        }
        System.out.printf("Average Specialist Experience: %.1f Years%n", averageExperience);
        System.out.printf("Total Consultation Fees      : %.2f%n", totalConsultationFees);
        System.out.println("========================================");
    }

    // Entry point executing sample patient referrals and analytics
    public static void main(String[] args) {
        // Build sample hospital branches and specialists
        Specialist sp101 = new Specialist(
                "SP101", "Dr. Kumar", "CARDIOLOGY", 15, 1000.0, true,
                new HashSet<>(Collections.singletonList("HealthPlus")), OptionalInt.of(101));
        Specialist sp102 = new Specialist(
                "SP102", "Dr. Meera", "NEUROLOGY", 12, 1500.0, false,
                new HashSet<>(Collections.singletonList("CareSecure")), OptionalInt.empty());
        Specialist sp103 = new Specialist(
                "SP103", "Dr. Arun", "NEUROLOGY", 18, 1200.0, true,
                new HashSet<>(Collections.singletonList("CareSecure")), OptionalInt.of(201));
        Specialist sp104 = new Specialist(
                "SP104", "Dr. Ravi", "ORTHOPEDICS", 10, 800.0, true,
                new HashSet<>(Collections.singletonList("HealthPlus")), OptionalInt.of(301));

        List<HospitalBranch> branches = Arrays.asList(
                new HospitalBranch("B101", "Chennai Central", "Chennai", 5.0, Collections.singletonList(sp101)),
                new HospitalBranch("B102", "Chennai North", "Chennai", 8.0, Collections.singletonList(sp102)),
                new HospitalBranch("B103", "Chennai South", "Chennai", 10.0, Collections.<Specialist>emptyList()),
                new HospitalBranch("B104", "Chennai West", "Chennai", 25.0, Arrays.asList(sp103, sp104))
        );

        // Build sample patients
        List<Patient> patients = Arrays.asList(
                new Patient("P101", "Rahul", "CARDIOLOGY", "B101", 30.0, "HealthPlus",
                        Optional.of(new MedicalHistory("Prior ECG follow-up", "CARDIOLOGY"))),
                new Patient("P102", "Priya", "NEUROLOGY", "B102", 50.0, "CareSecure",
                        Optional.empty()),
                new Patient("P103", "Arjun", "ORTHOPEDICS", "B103", 20.0, "HealthPlus",
                        Optional.of(new MedicalHistory("Knee ligament review", "ORTHOPEDICS")))
        );

        // Initialize repository and specialist resolver
        PatientRepository patientRepository = new PatientRepository(patients);
        SpecialistResolver resolver = new SpecialistResolver(patientRepository, branches);

        // Process sample patients (plus demonstrate PatientNotFoundException handling for P999)
        List<ReferralRecord> referralRecords = new ArrayList<>();
        for (String patientId : Arrays.asList("P101", "P102", "P103")) {
            referralRecords.add(resolver.referPatient(patientId));
        }

        // Print referral report and analytics
        printReferralReportAndAnalytics(referralRecords);

        // Demonstrate missing patient handling via PatientNotFoundException
        try {
            resolver.referPatient("P999");
        } catch (PatientNotFoundException ex) {
            System.out.println("Missing Patient Check        : Caught PatientNotFoundException -> " + ex.getMessage());
        }
    }
}
