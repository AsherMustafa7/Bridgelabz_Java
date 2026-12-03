package OptionalClasses.CodingChallenges;

/*
Medium Q5: Employee Hierarchical Reporting System (HR)
Design an HR employee reporting hierarchy resolver using Java 8 Optional and Stream API.
The system resolves each employee's direct manager and manager's manager via chained
Optional.flatMap(), extracts manager names via Optional.map(), throws a custom
EmployeeNotFoundException via Optional.orElseThrow() for unknown IDs, validates against
duplicate IDs, self-reporting, and circular reporting chains, classifies hierarchy status
(COMPLETE, PARTIAL, TOP LEVEL EMPLOYEE), and identifies high-salary managers (> 100000).

Hint =>
1. Create an Employee model with employeeId, name, department, salary, and Optional<String>
   managerId, blocking self-reporting in the constructor.
2. Build EmployeeRepository with Optional<Employee> findById(String id), validating unique
   employee IDs and detecting circular reporting cycles across the hierarchy.
3. Implement Optional<Employee> getDirectManager(Employee) and getManagersManager(Employee)
   using Optional.flatMap(), extract names with Optional.map(), and use Optional.orElseThrow()
   when an employee is not found.
4. Classify reporting completeness as COMPLETE, PARTIAL, or TOP LEVEL EMPLOYEE, and use
   Stream API with filter() to list managers earning more than 100000.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class Q5_EmployeeHierarchicalReporting {

    // Salary threshold used to identify high-salary managers
    private static final double HIGH_SALARY_THRESHOLD = 100000.0;

    // Custom exception thrown when an employee ID does not exist in the repository
    static class EmployeeNotFoundException extends RuntimeException {
        public EmployeeNotFoundException(String employeeId) {
            super("Employee not found for ID: " + employeeId);
        }
    }

    // Data model representing an employee and their optional reporting manager ID
    static class Employee {
        private final String employeeId;
        private final String name;
        private final String department;
        private final double salary;
        private final Optional<String> managerId;

        // Constructor validating required fields and preventing self-reporting
        public Employee(String employeeId, String name, String department,
                        double salary, Optional<String> managerId) {
            if (employeeId == null || employeeId.trim().isEmpty()) {
                throw new IllegalArgumentException("Employee ID must not be empty.");
            }
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Employee name must not be empty.");
            }
            if (department == null || department.trim().isEmpty()) {
                throw new IllegalArgumentException("Department must not be empty.");
            }
            if (salary < 0) {
                throw new IllegalArgumentException("Salary cannot be negative: " + salary);
            }

            String cleanId = employeeId.trim();
            Optional<String> cleanManagerId = (managerId != null ? managerId : Optional.<String>empty())
                    .map(String::trim)
                    .filter(id -> !id.isEmpty());

            // Prevent an employee from reporting directly to themselves
            if (cleanManagerId.filter(cleanId::equals).isPresent()) {
                throw new IllegalArgumentException("Employee cannot report to themselves: " + cleanId);
            }

            this.employeeId = cleanId;
            this.name = name.trim();
            this.department = department.trim();
            this.salary = salary;
            this.managerId = cleanManagerId;
        }

        public String getEmployeeId() {
            return employeeId;
        }

        public String getName() {
            return name;
        }

        public String getDepartment() {
            return department;
        }

        public double getSalary() {
            return salary;
        }

        public Optional<String> getManagerId() {
            return managerId;
        }
    }

    // Repository managing employees, hierarchy resolution, and cycle validation
    static class EmployeeRepository {
        private final Map<String, Employee> employees = new LinkedHashMap<>();

        // Adds an employee after checking for duplicate IDs and circular reporting loops
        public void addEmployee(Employee employee) {
            if (employee == null) {
                throw new IllegalArgumentException("Employee cannot be null.");
            }
            if (employees.containsKey(employee.getEmployeeId())) {
                throw new IllegalArgumentException("Duplicate employee ID: " + employee.getEmployeeId());
            }

            // Temporarily register employee and verify no circular reporting relationship exists
            employees.put(employee.getEmployeeId(), employee);
            if (hasCircularReporting()) {
                // Roll back invalid addition when a cycle is detected
                employees.remove(employee.getEmployeeId());
                throw new IllegalArgumentException(
                        "Circular reporting relationship detected involving employee: " + employee.getEmployeeId());
            }
        }

        // Finds an employee by ID returning Optional (never null)
        public Optional<Employee> findById(String id) {
            if (id == null || id.trim().isEmpty()) {
                return Optional.empty();
            }
            return Optional.ofNullable(employees.get(id.trim()));
        }

        // Returns an unmodifiable list of all employees
        public List<Employee> findAll() {
            return Collections.unmodifiableList(new ArrayList<>(employees.values()));
        }

        // Resolves an employee's direct manager using Optional.flatMap()
        public Optional<Employee> getDirectManager(Employee employee) {
            return Optional.ofNullable(employee)
                    .flatMap(Employee::getManagerId)
                    .flatMap(this::findById);
        }

        // Resolves an employee's manager's manager using chained Optional.flatMap()
        public Optional<Employee> getManagersManager(Employee employee) {
            return getDirectManager(employee)
                    .flatMap(this::getDirectManager);
        }

        // Detects any circular reporting chain across all registered employees
        public boolean hasCircularReporting() {
            for (Employee start : employees.values()) {
                Set<String> visited = new HashSet<>();
                Optional<Employee> current = Optional.of(start);
                while (current.isPresent()) {
                    Employee emp = current.get();
                    if (!visited.add(emp.getEmployeeId())) {
                        return true;
                    }
                    current = getDirectManager(emp);
                }
            }
            return false;
        }
    }

    // Looks up an employee hierarchy and displays direct manager, senior manager, and status
    private static void displayEmployeeHierarchy(EmployeeRepository repository, String employeeId) {
        System.out.println("========== EMPLOYEE HIERARCHY ==========");
        System.out.println("Search Employee ID : " + employeeId);

        try {
            // Retrieve employee or throw EmployeeNotFoundException via orElseThrow()
            Employee employee = repository.findById(employeeId)
                    .orElseThrow(() -> new EmployeeNotFoundException(employeeId));

            // Resolve direct manager and manager's manager via Optional.flatMap()
            Optional<Employee> directManager = repository.getDirectManager(employee);
            Optional<Employee> managersManager = repository.getManagersManager(employee);

            // Extract manager names safely via Optional.map()
            String directManagerName = directManager
                    .map(mgr -> mgr.getName() + " (" + mgr.getEmployeeId() + ")")
                    .orElse("None");
            String seniorManagerName = managersManager
                    .map(mgr -> mgr.getName() + " (" + mgr.getEmployeeId() + ")")
                    .orElse("None");

            // Check whether direct manager is a high-salary manager (> 100000) using filter()
            String highSalaryTag = directManager
                    .filter(mgr -> mgr.getSalary() > HIGH_SALARY_THRESHOLD)
                    .map(mgr -> "Yes (Salary: " + String.format("%.2f", mgr.getSalary()) + ")")
                    .orElse(directManager.isPresent() ? "No" : "N/A");

            // Classify hierarchy completeness
            String hierarchyStatus;
            if (!directManager.isPresent()) {
                hierarchyStatus = "TOP LEVEL EMPLOYEE";
            } else if (managersManager.isPresent()) {
                hierarchyStatus = "COMPLETE";
            } else {
                hierarchyStatus = "PARTIAL";
            }

            System.out.println("Employee Name      : " + employee.getName());
            System.out.println("Department         : " + employee.getDepartment());
            System.out.printf("Salary             : %.2f%n", employee.getSalary());
            System.out.println("Direct Manager     : " + directManagerName);
            System.out.println("Manager's Manager  : " + seniorManagerName);
            System.out.println("High-Salary Manager: " + highSalaryTag);
            System.out.println("Hierarchy Status   : " + hierarchyStatus);

        } catch (EmployeeNotFoundException ex) {
            // Gracefully report missing employee error
            System.out.println("Status             : EMPLOYEE NOT FOUND");
            System.out.println("Message            : " + ex.getMessage());
        }
        System.out.println();
    }

    // Displays all distinct managers whose salary exceeds 100000 using Stream API + Optional.filter()
    private static void displayHighSalaryManagers(EmployeeRepository repository) {
        System.out.println("========== HIGH-SALARY MANAGERS (> 100000) ==========");

        List<Employee> highSalaryManagers = repository.findAll().stream()
                .map(repository::getDirectManager)
                .map(mgrOpt -> mgrOpt.filter(mgr -> mgr.getSalary() > HIGH_SALARY_THRESHOLD))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .distinct()
                .collect(Collectors.toList());

        if (highSalaryManagers.isEmpty()) {
            System.out.println("No managers found with salary above " + HIGH_SALARY_THRESHOLD);
        } else {
            highSalaryManagers.forEach(mgr ->
                    System.out.printf("%s | %s | Dept: %s | Salary: %.2f%n",
                            mgr.getEmployeeId(), mgr.getName(), mgr.getDepartment(), mgr.getSalary()));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Initialize employee repository with sample organizational hierarchy
        EmployeeRepository repository = new EmployeeRepository();
        repository.addEmployee(new Employee("E103", "Arjun", "IT", 220000, Optional.empty()));
        repository.addEmployee(new Employee("E102", "Priya", "IT", 180000, Optional.of("E103")));
        repository.addEmployee(new Employee("E101", "Raj", "IT", 150000, Optional.of("E102")));
        repository.addEmployee(new Employee("E105", "Kiran", "HR", 120000, Optional.empty()));
        repository.addEmployee(new Employee("E104", "Sneha", "HR", 90000, Optional.of("E105")));

        // Run sample employee hierarchy searches
        displayEmployeeHierarchy(repository, "E101");
        displayEmployeeHierarchy(repository, "E104");
        displayEmployeeHierarchy(repository, "E103");
        displayEmployeeHierarchy(repository, "E110");

        // Display all high-salary managers using Stream API
        displayHighSalaryManagers(repository);
    }
}
