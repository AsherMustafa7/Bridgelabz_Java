package JavaDesignPatterns.ChainOfResponsibilityPattern;

/*
Chain of Responsibility Design Pattern (Category: Behavioral)
Demonstrates passing a request sequentially along a chain of potential handlers
(InfoLogger -> WarningLogger -> ErrorLogger) so each handler decides either to
process the request or forward it to the next handler in the chain.

Hint =>
1. Define severity level constants (INFO, WARNING, ERROR) for log requests.
2. Create an abstract Handler class (Logger) holding a threshold level and a nextLogger reference.
3. Implement chain traversal in logMessage(), processing matching messages and forwarding to nextLogger.
4. Create concrete handler subclasses (InfoLogger, WarningLogger, ErrorLogger) for each level.
5. In main, link the handlers into a chain and dispatch messages of varying severity.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

// Abstract Handler representing a node in the logging responsibility chain
abstract class Logger {
    // Severity level constants ordered from lowest to highest
    public static final int INFO = 1;
    public static final int WARNING = 2;
    public static final int ERROR = 3;

    // Minimum severity level handled by this logger
    protected int level;
    // Reference to the next handler in the chain
    protected Logger nextLogger;

    // Links the next logger in the chain and returns it for fluent chaining
    public Logger setNextLogger(Logger nextLogger) {
        this.nextLogger = nextLogger;
        return nextLogger;
    }

    // Evaluates whether this handler should process the log and forwards along the chain
    public void logMessage(int severity, String message) {
        // Handle the message if the request severity meets or exceeds this handler's threshold
        if (this.level <= severity) {
            write(message);
        }
        // Forward the request to the next handler if one exists
        if (nextLogger != null) {
            nextLogger.logMessage(severity, message);
        }
    }

    // Concrete subclasses define how the log entry is written
    protected abstract void write(String message);
}

// Concrete Handler for standard informational logs (console output)
class InfoLogger extends Logger {
    // Configures this handler for INFO level and above
    public InfoLogger(int level) {
        this.level = level;
    }

    // Writes INFO-level messages to standard console log
    @Override
    protected void write(String message) {
        System.out.println("[CONSOLE - INFO]    : " + message);
    }
}

// Concrete Handler for warning logs (file log simulation)
class WarningLogger extends Logger {
    // Configures this handler for WARNING level and above
    public WarningLogger(int level) {
        this.level = level;
    }

    // Writes WARNING-level messages to a simulated warning file
    @Override
    protected void write(String message) {
        System.out.println("[FILE    - WARNING] : " + message);
    }
}

// Concrete Handler for critical error logs (alerting system simulation)
class ErrorLogger extends Logger {
    // Configures this handler for ERROR level
    public ErrorLogger(int level) {
        this.level = level;
    }

    // Sends critical ERROR-level alerts
    @Override
    protected void write(String message) {
        System.out.println("[ALERT   - ERROR]   : " + message);
    }
}

// Main class demonstrating the Chain of Responsibility Design Pattern
public class ChainOfResponsibilityPattern {
    // Helper method that constructs and returns the head of the logger chain
    private static Logger buildLoggerChain() {
        // Instantiate individual handlers with their severity levels
        Logger infoLogger = new InfoLogger(Logger.INFO);
        Logger warningLogger = new WarningLogger(Logger.WARNING);
        Logger errorLogger = new ErrorLogger(Logger.ERROR);

        // Link handlers together: Info -> Warning -> Error
        infoLogger.setNextLogger(warningLogger).setNextLogger(errorLogger);
        return infoLogger;
    }

    public static void main(String[] args) {
        // Build the chain of responsibility starting at InfoLogger
        Logger loggerChain = buildLoggerChain();

        // Dispatch an INFO message (handled only by InfoLogger)
        System.out.println("--- Dispatching INFO log ---");
        loggerChain.logMessage(Logger.INFO, "Application started successfully.");

        // Dispatch a WARNING message (handled by InfoLogger and WarningLogger)
        System.out.println("\n--- Dispatching WARNING log ---");
        loggerChain.logMessage(Logger.WARNING, "Disk space usage exceeded 80%.");

        // Dispatch an ERROR message (handled by InfoLogger, WarningLogger, and ErrorLogger)
        System.out.println("\n--- Dispatching ERROR log ---");
        loggerChain.logMessage(Logger.ERROR, "Database connection lost!");
    }
}
