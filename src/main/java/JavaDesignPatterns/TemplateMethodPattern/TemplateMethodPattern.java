package JavaDesignPatterns.TemplateMethodPattern;

/*
Template Method Design Pattern (Category: Behavioral)
Defines the skeleton of an algorithm in a base class method (the template method),
deferring specific steps to subclasses without letting them change the overall algorithm structure.
This program demonstrates a DataProcessor abstract class with a final process() template method,
abstract steps, and an optional hook method overridden by CSV and JSON processors.

Hint =>
1. Create an abstract DataProcessor class with a final process() template method defining the fixed pipeline.
2. Declare abstract methods (readData, parseData) that subclasses must implement.
3. Provide a concrete default step (saveResult) and an optional hook method (shouldValidate / validateData).
4. Implement CsvDataProcessor and JsonDataProcessor subclasses and run both pipelines in main().

* Author: Asher Mustafa
* Date: 03-12-2026
*/

// Abstract Base Class defining the template method and algorithm skeleton
abstract class DataProcessor {
    // Template method marked final so subclasses cannot alter the execution order
    public final void process() {
        // Step 1: Read raw input data (implemented by subclass)
        readData();
        // Step 2: Parse raw data into structured records (implemented by subclass)
        parseData();
        // Step 3: Optional hook step controlled by subclasses
        if (shouldValidate()) {
            validateData();
        }
        // Step 4: Common final step shared by all subclasses
        saveResult();
    }

    // Abstract step: subclass reads data from its specific source format
    protected abstract void readData();

    // Abstract step: subclass parses the data according to its format
    protected abstract void parseData();

    // Hook method with default behavior that subclasses may override
    protected boolean shouldValidate() {
        return true;
    }

    // Default validation logic executed when shouldValidate() returns true
    protected void validateData() {
        System.out.println("  [Validate] Running standard schema validation checks.");
    }

    // Common concrete step shared across all processors
    protected void saveResult() {
        System.out.println("  [Save] Persisting processed records to the database.\n");
    }
}

// Concrete Subclass 1: Processes CSV files using default validation hook
class CsvDataProcessor extends DataProcessor {
    @Override
    protected void readData() {
        System.out.println("  [CSV] Reading rows from report.csv.");
    }

    @Override
    protected void parseData() {
        System.out.println("  [CSV] Splitting comma-separated columns into records.");
    }
}

// Concrete Subclass 2: Processes JSON payloads and overrides the validation hook
class JsonDataProcessor extends DataProcessor {
    @Override
    protected void readData() {
        System.out.println("  [JSON] Reading payload from events.json.");
    }

    @Override
    protected void parseData() {
        System.out.println("  [JSON] Deserializing JSON objects into domain models.");
    }

    // Override hook to customize validation behavior for pre-validated JSON streams
    @Override
    protected boolean shouldValidate() {
        System.out.println("  [JSON] Skipping validation hook (payload already schema-verified).");
        return false;
    }
}

// Client class demonstrating the Template Method Design Pattern
public class TemplateMethodPattern {
    public static void main(String[] args) {
        // Execute the fixed template algorithm with CSV processing steps
        System.out.println("Starting CSV Data Pipeline:");
        DataProcessor csvProcessor = new CsvDataProcessor();
        csvProcessor.process();

        // Execute the same template algorithm with JSON processing steps and custom hook
        System.out.println("Starting JSON Data Pipeline:");
        DataProcessor jsonProcessor = new JsonDataProcessor();
        jsonProcessor.process();
    }
}
