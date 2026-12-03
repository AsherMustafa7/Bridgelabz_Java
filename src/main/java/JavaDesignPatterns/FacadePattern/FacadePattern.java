package JavaDesignPatterns.FacadePattern;
/*
Demonstrate the Facade design pattern by providing a simplified ComputerFacade interface to start a computer's complex subsystems (CPU, Memory, HardDrive).

Hint =>
1. Create subsystem classes CPU, Memory, and HardDrive with their respective startup methods.
2. Create a ComputerFacade class that encapsulates instances of all three subsystems.
3. Provide a single startComputer method in ComputerFacade that coordinates starting the CPU, checking memory, and loading the OS.
4. In main, instantiate ComputerFacade and call startComputer() to boot the computer.

* Author: Asher Mustafa
* Date: 27-10-2026
*/


// Subsystem class representing the computer's CPU
class CPU {
    // Start the CPU
    void start() {
        System.out.println("CPU started");
    }
}

// Subsystem class representing the computer's memory
class Memory {
    // Perform a memory check
    void check() {
        System.out.println("Memory checked");
    }
}

// Subsystem class representing the computer's hard drive
class HardDrive {
    // Load the operating system from the hard drive
    void load() {
        System.out.println("Operating system loaded");
    }
}

// Facade
// Provides a unified, simplified interface to the computer subsystems
class ComputerFacade {
    // Initialize subsystem components
    private CPU cpu = new CPU();
    private Memory memory = new Memory();
    private HardDrive hardDrive = new HardDrive();

    // Coordinate all subsystem steps needed to start the computer
    public void startComputer() {
        cpu.start();
        memory.check();
        hardDrive.load();
    }
}

// Client class demonstrating the Facade pattern
public class FacadePattern {
    public static void main(String[] args) {
        // Create the facade object
        ComputerFacade computer = new ComputerFacade();
        // Start the computer through the simplified facade method
        computer.startComputer();
    }
}