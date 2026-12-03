package OptionalClasses.CodingChallenges;

/*
Easy Q2: Patient Medical Record Retrieval (Healthcare)
Design a healthcare medical record retrieval system using Java 8 Optional to safely query
patient profiles and nested medical diagnoses. Missing patients throw a custom
PatientNotFoundException, patients aged 18 or under are filtered out from adult record access,
and adult patients without a medical record or diagnosis safely return a fallback message
without throwing an exception.

Hint =>
1. Model MedicalRecord (latestDiagnosis, doctorName) and Patient (patientId, name, age,
   nullable medicalRecord, doctorName), validating non-empty patientId and non-negative age.
2. Create a custom PatientNotFoundException with a default no-arg constructor for method
   reference usage.
3. Build PatientRepository with Optional<Patient> findByPatientId(String patientId) and a
   separate method using orElseThrow(PatientNotFoundException::new).
4. Use Optional.filter() for age > 18, chained Optional.map() to navigate Patient ->
   MedicalRecord -> latestDiagnosis, and Optional.orElse("Diagnosis not available") when the
   medical record or diagnosis is missing.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Q2_PatientMedicalRecordRetrieval {

    // Custom exception thrown when a requested patient ID is not found in the repository
    static class PatientNotFoundException extends RuntimeException {
        public PatientNotFoundException() {
            super("Patient record not found in the hospital system.");
        }

        public PatientNotFoundException(String message) {
            super(message);
        }
    }

    // Data model representing a patient's latest medical record
    static class MedicalRecord {
        private final String latestDiagnosis;
        private final String doctorName;

        public MedicalRecord(String latestDiagnosis, String doctorName) {
            this.latestDiagnosis = latestDiagnosis;
            this.doctorName = doctorName;
        }

        public String getLatestDiagnosis() {
            return latestDiagnosis;
        }

        public String getDoctorName() {
            return doctorName;
        }
    }

    // Data model representing a hospital patient with an optional/nullable medical record
    static class Patient {
        private final String patientId;
        private final String name;
        private final int age;
        private final MedicalRecord medicalRecord;
        private final String doctorName;

        // Constructor validating non-empty patientId and non-negative age
        public Patient(String patientId, String name, int age, MedicalRecord medicalRecord, String doctorName) {
            if (patientId == null || patientId.trim().isEmpty()) {
                throw new IllegalArgumentException("Patient ID must not be empty.");
            }
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Patient name must not be empty.");
            }
            if (age < 0) {
                throw new IllegalArgumentException("Patient age cannot be negative: " + age);
            }
            this.patientId = patientId.trim();
            this.name = name.trim();
            this.age = age;
            this.medicalRecord = medicalRecord;
            this.doctorName = (doctorName != null && !doctorName.trim().isEmpty()) ? doctorName.trim() : "Unassigned";
        }

        public String getPatientId() {
            return patientId;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public MedicalRecord getMedicalRecord() {
            return medicalRecord;
        }

        public String getDoctorName() {
            return doctorName;
        }
    }

    // Repository storing and retrieving patient records safely with Optional
    static class PatientRepository {
        private final Map<String, Patient> patients = new HashMap<>();

        // Adds a patient ensuring unique patient IDs
        public void addPatient(Patient patient) {
            if (patient == null) {
                throw new IllegalArgumentException("Patient cannot be null.");
            }
            if (patients.containsKey(patient.getPatientId())) {
                throw new IllegalArgumentException("Duplicate patient ID: " + patient.getPatientId());
            }
            patients.put(patient.getPatientId(), patient);
        }

        // Finds a patient by ID returning Optional (never returns null)
        public Optional<Patient> findByPatientId(String patientId) {
            if (patientId == null || patientId.trim().isEmpty()) {
                return Optional.empty();
            }
            return Optional.ofNullable(patients.get(patientId.trim()));
        }

        // Retrieves a patient or throws PatientNotFoundException using orElseThrow()
        public Patient getPatientOrThrow(String patientId) {
            return findByPatientId(patientId)
                    .orElseThrow(PatientNotFoundException::new);
        }
    }

    // Searches for a patient's medical record and prints structured diagnostic results
    private static void searchMedicalRecord(PatientRepository repository, String patientId) {
        System.out.println("========== MEDICAL RECORD SEARCH ==========");
        System.out.println("Search Patient ID: " + patientId);

        try {
            // Fetch patient or trigger PatientNotFoundException when missing
            Patient patient = repository.getPatientOrThrow(patientId);

            // Apply age > 18 filter using Optional.filter()
            Optional<Patient> adultPatient = Optional.of(patient)
                    .filter(p -> p.getAge() > 18);

            // Distinguish patients filtered out due to being 18 or younger
            if (!adultPatient.isPresent()) {
                System.out.println("Status           : FILTERED (Patient is 18 or below)");
                System.out.println("Patient ID       : " + patient.getPatientId());
                System.out.println("Patient Name     : " + patient.getName());
                System.out.println("Age              : " + patient.getAge());
                System.out.println("Message          : Adult age (> 18) required for this record view.");
                System.out.println();
                return;
            }

            // Use chained Optional.map() to extract MedicalRecord and latestDiagnosis safely
            Optional<String> diagnosisOpt = adultPatient
                    .map(Patient::getMedicalRecord)
                    .map(MedicalRecord::getLatestDiagnosis)
                    .filter(diag -> !diag.trim().isEmpty());

            // Provide safe fallback text via orElse() when diagnosis or record is missing
            String diagnosis = diagnosisOpt.orElse("Diagnosis not available");

            // Resolve attending doctor from medical record or fall back to patient's primary doctor
            String attendingDoctor = adultPatient
                    .map(Patient::getMedicalRecord)
                    .map(MedicalRecord::getDoctorName)
                    .filter(doc -> !doc.trim().isEmpty())
                    .orElse(patient.getDoctorName());

            // Distinguish RECORD FOUND vs PATIENT FOUND (diagnosis not available)
            if (diagnosisOpt.isPresent()) {
                System.out.println("Status           : RECORD FOUND");
            } else {
                System.out.println("Status           : PATIENT FOUND (Diagnosis not available)");
            }
            System.out.println("Patient ID       : " + patient.getPatientId());
            System.out.println("Patient Name     : " + patient.getName());
            System.out.println("Age              : " + patient.getAge());
            System.out.println("Doctor Name      : " + attendingDoctor);
            System.out.println("Latest Diagnosis : " + diagnosis);

        } catch (PatientNotFoundException ex) {
            // Handle missing patient gracefully without crashing the search flow
            System.out.println("Status           : PATIENT NOT FOUND");
            System.out.println("Message          : " + ex.getMessage());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Initialize repository and register sample patients
        PatientRepository repository = new PatientRepository();
        repository.addPatient(new Patient("P101", "Rahul", 25,
                new MedicalRecord("Diabetes", "Dr. Mehta"), "Dr. Mehta"));
        repository.addPatient(new Patient("P102", "Sneha", 16,
                new MedicalRecord("Fever", "Dr. Nair"), "Dr. Nair"));
        repository.addPatient(new Patient("P103", "Arjun", 45,
                null, "Dr. Sharma"));
        repository.addPatient(new Patient("P104", "Kiran", 32,
                new MedicalRecord("Hypertension", "Dr. Rao"), "Dr. Rao"));

        // Execute sample medical record searches
        searchMedicalRecord(repository, "P101");
        searchMedicalRecord(repository, "P102");
        searchMedicalRecord(repository, "P103");
        searchMedicalRecord(repository, "P105");
    }
}
