package JavaIOStreams.AssignmentQuestion.EmployeePayrollService;
/*
Read employee salary records from a CSV input file, calculate HRA, DA, PF, Gross Salary, and Net Salary for each valid employee, and write a formatted payroll report to an output file.

Hint =>
1. Define input and output file paths and create the Outputfiles directory if it does not exist.
2. Open a BufferedReader for the input file and a BufferedWriter for the output report using try-with-resources.
3. Skip the header row in the input file and write the report title and column headers to the output file.
4. For each valid employee line, parse ID, name, and basic salary, compute HRA (20%), DA (10%), PF (12%), Gross Salary, and Net Salary, and write the formatted row.
5. Write the total number of processed employees at the end of the report and print a completion summary.

* Author: Asher Mustafa
* Date: 27-10-2026
*/



// Import buffered character I/O and file classes
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// Class to process employee payroll data from files
public class EmployeePayrollService {

    public static void main(String[] args) {

        // Define source employee CSV file and destination report file paths
        String inputPath = "InputFiles/employees.txt";
        String outputPath = "Outputfiles/payroll_report.txt";

        // Create the output directory if it does not exist
        File outputDirectory = new File("Outputfiles");

        if (!outputDirectory.exists()) {
            outputDirectory.mkdirs();
        }

        // Counter tracking successfully processed employee records
        int processedEmployees = 0;

        // Open reader and writer in try-with-resources for automatic cleanup
        try (
            BufferedReader reader = new BufferedReader(
                new FileReader(inputPath)
            );

            BufferedWriter writer = new BufferedWriter(
                new FileWriter(outputPath)
            )
        ) {

            // Skip the header row
            String line = reader.readLine();

            // Write the report heading
            writer.write("EMPLOYEE PAYROLL REPORT");
            writer.newLine();
            writer.write("==================================================");
            writer.newLine();

            // Write CSV column headers for the payroll report
            writer.write(
                "ID,Name,Basic,HRA,DA,PF,Gross Salary,Net Salary"
            );
            writer.newLine();

            // Read each employee record
            while ((line = reader.readLine()) != null) {

                // Skip empty or whitespace-only lines
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Split CSV record into fields
                String[] details = line.split(",");

                // Validate that the line has exactly 3 fields (ID, Name, Basic Salary)
                if (details.length != 3) {
                    System.out.println(
                        "Skipping invalid record: " + line
                    );
                    continue;
                }

                try {
                    // Parse employee ID, name, and basic salary
                    int employeeId = Integer.parseInt(
                        details[0].trim()
                    );

                    String name = details[1].trim();

                    double basicSalary = Double.parseDouble(
                        details[2].trim()
                    );

                    // Skip records with negative basic salary
                    if (basicSalary < 0) {
                        System.out.println(
                            "Skipping negative salary: " + line
                        );
                        continue;
                    }

                    // Calculate salary components
                    double hra = basicSalary * 0.20;
                    double da = basicSalary * 0.10;
                    double pf = basicSalary * 0.12;

                    // Compute gross salary (Basic + HRA + DA)
                    double grossSalary =
                        basicSalary + hra + da;

                    // Compute net salary after PF deduction
                    double netSalary = grossSalary - pf;

                    // Write the employee's payroll details
                    writer.write(
                        employeeId + "," +
                        name + "," +
                        String.format("%.2f", basicSalary) + "," +
                        String.format("%.2f", hra) + "," +
                        String.format("%.2f", da) + "," +
                        String.format("%.2f", pf) + "," +
                        String.format("%.2f", grossSalary) + "," +
                        String.format("%.2f", netSalary)
                    );

                    writer.newLine();

                    // Increment count of processed employees
                    processedEmployees++;

                } catch (NumberFormatException e) {
                    // Skip rows with non-numeric ID or salary values
                    System.out.println(
                        "Skipping record with invalid numbers: " + line
                    );
                }
            }

            // Write footer summary to the report
            writer.newLine();
            writer.write(
                "Total employees processed: " + processedEmployees
            );
            writer.newLine();

            // Print completion status to the console
            System.out.println("Payroll processing completed.");
            System.out.println(
                "Employees processed: " + processedEmployees
            );
            System.out.println(
                "Report saved to: " + outputPath
            );

        } catch (IOException e) {
            // Handle file I/O errors
            System.out.println(
                "File processing error: " + e.getMessage()
            );
        }
    }
}
