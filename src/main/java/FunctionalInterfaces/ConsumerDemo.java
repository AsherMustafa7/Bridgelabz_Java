package FunctionalInterfaces;

/*
3. Write a Java program to demonstrate the Consumer<T> functional interface using accept() and andThen()
for logging and formatting items in a list.

Hint =>
1. Import java.util.function.Consumer and collection classes.
2. Define Consumer instances that log raw items, format items, and store processed entries into an audit log.
3. Combine multiple Consumer actions in sequence using andThen().
4. Execute the Consumers with accept() on single elements and forEach() on a list.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerDemo {

    public static void main(String[] args) {
        // Create a list of order items to process
        List<String> items = Arrays.asList("laptop", "keyboard", "mouse", "monitor");
        // Maintain an audit log list to record formatted entries
        List<String> auditLog = new ArrayList<>();

        // Define a Consumer that logs the raw incoming item
        Consumer<String> logRawItem = item -> System.out.println("[LOG] Received item: " + item);
        // Define a Consumer that formats and displays the item in uppercase with a tag
        Consumer<String> printFormatted = item -> System.out.println("[FORMATTED] ITEM -> " + item.toUpperCase());
        // Define a Consumer that appends a summary entry to the audit log
        Consumer<String> recordAudit = item -> auditLog.add("PROCESSED:" + item.toUpperCase());

        // Invoke a single Consumer directly using accept()
        System.out.println("--- Single accept() call ---");
        logRawItem.accept("headphones");

        // Chain multiple Consumers together using andThen()
        Consumer<String> fullPipelineConsumer = logRawItem
                .andThen(printFormatted)
                .andThen(recordAudit);

        // Apply the chained Consumer to every item in the list using forEach()
        System.out.println("\n--- Chained Consumer with forEach() ---");
        items.forEach(fullPipelineConsumer);

        // Print the collected audit log entries
        System.out.println("\nAudit Log Entries: " + auditLog);
    }
}
