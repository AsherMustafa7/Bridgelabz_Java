package OptionalClasses.CodingChallenges;

/*
Easy Q4: Student Scholarship Eligibility (Education)
Create a student scholarship evaluation system using Java 8 Optional and OptionalDouble to
evaluate academic and financial criteria safely when some records may be incomplete. A student
is eligible only when CGPA >= 8.5, attendance >= 85%, and annual family income < 500000.
Missing fields result in RECORD INCOMPLETE with the exact missing reason, failed criteria
result in NOT ELIGIBLE with specific reasons, and qualified students receive SCHOLARSHIP ELIGIBLE.

Hint =>
1. Model Student with studentId, name, semester, OptionalDouble cgpa, OptionalDouble attendance,
   and OptionalDouble annualIncome, validating ranges when present (CGPA 0..10, attendance
   0..100, income >= 0).
2. Create StudentRepository with Optional<Student> findById(String id) and List<Student> findAll().
3. Inspect OptionalDouble presence first to detect incomplete records and report the exact
   missing attributes.
4. Use Optional.filter() and Optional.orElse() to classify complete student records as
   SCHOLARSHIP ELIGIBLE or NOT ELIGIBLE along with detailed reasons.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;

public class Q4_StudentScholarshipEligibility {

    // Scholarship eligibility thresholds
    private static final double MIN_CGPA = 8.5;
    private static final double MIN_ATTENDANCE = 85.0;
    private static final double MAX_ANNUAL_INCOME_EXCLUSIVE = 500000.0;

    // Data model representing a student with optional academic and financial metrics
    static class Student {
        private final String studentId;
        private final String name;
        private final int semester;
        private final OptionalDouble cgpa;
        private final OptionalDouble attendance;
        private final OptionalDouble annualIncome;

        // Constructor validating identity fields and value ranges when OptionalDouble is present
        public Student(String studentId, String name, int semester,
                       OptionalDouble cgpa, OptionalDouble attendance, OptionalDouble annualIncome) {
            if (studentId == null || studentId.trim().isEmpty()) {
                throw new IllegalArgumentException("Student ID must not be empty.");
            }
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Student name must not be empty.");
            }
            if (semester <= 0) {
                throw new IllegalArgumentException("Semester must be positive: " + semester);
            }

            OptionalDouble safeCgpa = (cgpa != null) ? cgpa : OptionalDouble.empty();
            OptionalDouble safeAttendance = (attendance != null) ? attendance : OptionalDouble.empty();
            OptionalDouble safeIncome = (annualIncome != null) ? annualIncome : OptionalDouble.empty();

            if (safeCgpa.isPresent() && (safeCgpa.getAsDouble() < 0.0 || safeCgpa.getAsDouble() > 10.0)) {
                throw new IllegalArgumentException("CGPA must be between 0 and 10: " + safeCgpa.getAsDouble());
            }
            if (safeAttendance.isPresent() && (safeAttendance.getAsDouble() < 0.0 || safeAttendance.getAsDouble() > 100.0)) {
                throw new IllegalArgumentException("Attendance must be between 0 and 100: " + safeAttendance.getAsDouble());
            }
            if (safeIncome.isPresent() && safeIncome.getAsDouble() < 0.0) {
                throw new IllegalArgumentException("Annual income cannot be negative: " + safeIncome.getAsDouble());
            }

            this.studentId = studentId.trim();
            this.name = name.trim();
            this.semester = semester;
            this.cgpa = safeCgpa;
            this.attendance = safeAttendance;
            this.annualIncome = safeIncome;
        }

        public String getStudentId() {
            return studentId;
        }

        public String getName() {
            return name;
        }

        public int getSemester() {
            return semester;
        }

        public OptionalDouble getCgpa() {
            return cgpa;
        }

        public OptionalDouble getAttendance() {
            return attendance;
        }

        public OptionalDouble getAnnualIncome() {
            return annualIncome;
        }
    }

    // Repository storing student records in insertion order
    static class StudentRepository {
        private final Map<String, Student> students = new LinkedHashMap<>();

        // Registers a student ensuring unique student IDs
        public void addStudent(Student student) {
            if (student == null) {
                throw new IllegalArgumentException("Student cannot be null.");
            }
            if (students.containsKey(student.getStudentId())) {
                throw new IllegalArgumentException("Duplicate student ID: " + student.getStudentId());
            }
            students.put(student.getStudentId(), student);
        }

        // Looks up a student by ID returning Optional (never null)
        public Optional<Student> findById(String id) {
            if (id == null || id.trim().isEmpty()) {
                return Optional.empty();
            }
            return Optional.ofNullable(students.get(id.trim()));
        }

        // Returns an unmodifiable list of all registered students
        public List<Student> findAll() {
            return Collections.unmodifiableList(new ArrayList<>(students.values()));
        }
    }

    // Collects exact names of any missing required OptionalDouble fields
    private static List<String> findMissingFields(Student student) {
        List<String> missing = new ArrayList<>();
        if (!student.getCgpa().isPresent()) {
            missing.add("CGPA is missing");
        }
        if (!student.getAttendance().isPresent()) {
            missing.add("Attendance is missing");
        }
        if (!student.getAnnualIncome().isPresent()) {
            missing.add("Annual income is missing");
        }
        return missing;
    }

    // Collects exact reasons why a complete student record fails scholarship criteria
    private static List<String> findIneligibilityReasons(Student student) {
        List<String> reasons = new ArrayList<>();
        if (student.getCgpa().isPresent() && student.getCgpa().getAsDouble() < MIN_CGPA) {
            reasons.add(String.format("CGPA (%.2f) is below %.1f", student.getCgpa().getAsDouble(), MIN_CGPA));
        }
        if (student.getAttendance().isPresent() && student.getAttendance().getAsDouble() < MIN_ATTENDANCE) {
            reasons.add(String.format("Attendance (%.1f%%) is below %.1f%%",
                    student.getAttendance().getAsDouble(), MIN_ATTENDANCE));
        }
        if (student.getAnnualIncome().isPresent()
                && student.getAnnualIncome().getAsDouble() >= MAX_ANNUAL_INCOME_EXCLUSIVE) {
            reasons.add(String.format("Annual income (%.2f) is not below %.0f",
                    student.getAnnualIncome().getAsDouble(), MAX_ANNUAL_INCOME_EXCLUSIVE));
        }
        return reasons;
    }

    // Evaluates scholarship eligibility for a single student ID using Optional
    private static void evaluateStudent(StudentRepository repository, String studentId) {
        System.out.println("========== SCHOLARSHIP EVALUATION ==========");
        Optional<Student> studentOpt = repository.findById(studentId);

        // Handle unknown student ID safely without calling get()
        if (!studentOpt.isPresent()) {
            System.out.println("Student ID : " + studentId);
            System.out.println("Status     : STUDENT NOT FOUND");
            System.out.println();
            return;
        }

        // Process present student record safely via ifPresent()
        studentOpt.ifPresent(student -> {
            String cgpaText = student.getCgpa().isPresent()
                    ? String.format("%.2f", student.getCgpa().getAsDouble()) : "Missing";
            String attendanceText = student.getAttendance().isPresent()
                    ? String.format("%.1f%%", student.getAttendance().getAsDouble()) : "Missing";
            String incomeText = student.getAnnualIncome().isPresent()
                    ? String.format("%.2f", student.getAnnualIncome().getAsDouble()) : "Missing";

            System.out.println("Student ID : " + student.getStudentId());
            System.out.println("Name       : " + student.getName());
            System.out.println("Semester   : " + student.getSemester());
            System.out.println("CGPA       : " + cgpaText);
            System.out.println("Attendance : " + attendanceText);
            System.out.println("Income     : " + incomeText);

            // First verify whether any required OptionalDouble field is missing
            List<String> missingFields = findMissingFields(student);
            if (!missingFields.isEmpty()) {
                System.out.println("Status     : RECORD INCOMPLETE");
                System.out.println("Reason     : " + String.join("; ", missingFields));
                return;
            }

            // Use Optional.filter() and Optional.orElse() to decide eligibility
            String status = Optional.of(student)
                    .filter(s -> s.getCgpa().isPresent() && s.getCgpa().getAsDouble() >= MIN_CGPA)
                    .filter(s -> s.getAttendance().isPresent() && s.getAttendance().getAsDouble() >= MIN_ATTENDANCE)
                    .filter(s -> s.getAnnualIncome().isPresent()
                            && s.getAnnualIncome().getAsDouble() < MAX_ANNUAL_INCOME_EXCLUSIVE)
                    .map(s -> "SCHOLARSHIP ELIGIBLE")
                    .orElse("NOT ELIGIBLE");

            System.out.println("Status     : " + status);
            if ("NOT ELIGIBLE".equals(status)) {
                List<String> reasons = findIneligibilityReasons(student);
                System.out.println("Reason     : " + String.join("; ", reasons));
            } else {
                System.out.println("Reason     : Meets all academic and financial scholarship criteria.");
            }
        });
        System.out.println();
    }

    public static void main(String[] args) {
        // Populate student repository with sample records
        StudentRepository repository = new StudentRepository();
        repository.addStudent(new Student("S101", "Rahul", 6,
                OptionalDouble.of(9.2), OptionalDouble.of(92.0), OptionalDouble.of(300000.0)));
        repository.addStudent(new Student("S102", "Priya", 6,
                OptionalDouble.of(8.1), OptionalDouble.of(95.0), OptionalDouble.of(250000.0)));
        repository.addStudent(new Student("S103", "Arjun", 6,
                OptionalDouble.of(9.0), OptionalDouble.empty(), OptionalDouble.of(200000.0)));
        repository.addStudent(new Student("S104", "Sneha", 6,
                OptionalDouble.of(8.9), OptionalDouble.of(90.0), OptionalDouble.of(600000.0)));
        repository.addStudent(new Student("S105", "Kiran", 6,
                OptionalDouble.empty(), OptionalDouble.of(90.0), OptionalDouble.of(300000.0)));

        // Evaluate scholarship eligibility for all students in the repository
        for (Student student : repository.findAll()) {
            evaluateStudent(repository, student.getStudentId());
        }
    }
}
