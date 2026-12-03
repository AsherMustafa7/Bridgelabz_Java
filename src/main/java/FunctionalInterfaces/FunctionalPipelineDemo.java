package FunctionalInterfaces;

/*
9. Write a Java program that combines Supplier, Predicate, Function, and Consumer together
in an end-to-end employee payroll bonus processing pipeline.

Hint =>
1. Create an Employee model with name, department, salary, and performance rating.
2. Use Supplier<List<Employee>> to supply the initial employee dataset lazily.
3. Use Predicate<Employee> to filter high-performing employees eligible for a bonus.
4. Use Function<Employee, String> to calculate revised compensation and build a formatted payout slip.
5. Use Consumer<String> to display and archive every generated payout slip.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalPipelineDemo {

    // Model class representing an employee record
    static class Employee {
        private final String name;
        private final String department;
        private final double salary;
        private final int rating;

        // Construct an Employee with name, department, base salary, and rating (1-5)
        Employee(String name, String department, double salary, int rating) {
            this.name = name;
            this.department = department;
            this.salary = salary;
            this.rating = rating;
        }

        // Getter methods for employee attributes
        String getName() { return name; }
        String getDepartment() { return department; }
        double getSalary() { return salary; }
        int getRating() { return rating; }
    }

    public static void main(String[] args) {
        // Stage 1 (Supplier): Lazily provide the source list of employees
        Supplier<List<Employee>> employeeSupplier = () -> Arrays.asList(
                new Employee("Aarav", "Engineering", 85000, 5),
                new Employee("Diya", "Engineering", 72000, 4),
                new Employee("Kabir", "Sales", 60000, 3),
                new Employee("Meera", "Engineering", 95000, 5),
                new Employee("Rohan", "HR", 55000, 4)
        );

        // Stage 2 (Predicate): Define eligibility rules (Engineering dept AND rating >= 4)
        Predicate<Employee> isEngineering = emp -> "Engineering".equals(emp.getDepartment());
        Predicate<Employee> isHighPerformer = emp -> emp.getRating() >= 4;
        Predicate<Employee> isBonusEligible = isEngineering.and(isHighPerformer);

        // Stage 3 (Function): Compute a 10% bonus and format a payout summary string
        Function<Employee, String> generatePayoutSlip = emp -> {
            double bonus = emp.getSalary() * 0.10;
            double totalCompensation = emp.getSalary() + bonus;
            return String.format("Employee: %-8s | Dept: %-11s | Bonus: $%8.2f | New Total: $%9.2f",
                    emp.getName(), emp.getDepartment(), bonus, totalCompensation);
        };

        // Stage 4 (Consumer): Print each slip and store it in a processed archive list
        List<String> processedArchive = new ArrayList<>();
        Consumer<String> printSlip = System.out::println;
        Consumer<String> archiveSlip = processedArchive::add;
        Consumer<String> dispatchSlip = printSlip.andThen(archiveSlip);

        // Execute the complete Supplier -> Predicate -> Function -> Consumer pipeline
        System.out.println("=== Engineering Bonus Payout Pipeline ===");
        employeeSupplier.get().stream()
                .filter(isBonusEligible)
                .map(generatePayoutSlip)
                .forEach(dispatchSlip);

        // Report how many payout slips were archived by the pipeline
        System.out.println("\nTotal Slips Archived: " + processedArchive.size());
    }
}
