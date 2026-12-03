package JavaDesignPatterns.CommandPattern;

/*
Command Design Pattern (Category: Behavioral)
Demonstrates encapsulating requests as standalone Command objects supporting execute()
and undo() operations, decoupling the Invoker (RemoteInvoker) from the Receivers
(Light, Fan) and maintaining a command history stack for reversible actions.

Hint =>
1. Define a Command interface with execute() and undo() methods.
2. Create Receiver classes (Light and CeilingFan) implementing the actual business actions.
3. Implement Concrete Command classes (LightOnCommand, LightOffCommand, FanHighCommand) wrapping receivers.
4. Create an Invoker class (SmartRemoteInvoker) that triggers commands and pushes them onto an undo stack.
5. In main, execute several commands through the invoker and undo them in reverse order.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.ArrayDeque;
import java.util.Deque;

// Command interface declaring execution and reversal methods
interface Command {
    // Executes the encapsulated request
    void execute();

    // Reverses the effect of execute()
    void undo();
}

// Receiver class representing a smart light bulb
class Light {
    // Room location of the light
    private final String location;

    // Initializes the light for a specific room
    public Light(String location) {
        this.location = location;
    }

    // Turns the light on
    public void turnOn() {
        System.out.println(location + " Light is ON");
    }

    // Turns the light off
    public void turnOff() {
        System.out.println(location + " Light is OFF");
    }
}

// Receiver class representing a multi-speed ceiling fan
class CeilingFan {
    // Room location of the fan
    private final String location;
    // Current speed state ("OFF", "LOW", "HIGH")
    private String speed = "OFF";

    // Initializes the ceiling fan in the OFF state
    public CeilingFan(String location) {
        this.location = location;
    }

    // Sets fan speed to HIGH
    public void high() {
        speed = "HIGH";
        System.out.println(location + " Ceiling Fan set to HIGH");
    }

    // Sets fan speed to LOW
    public void low() {
        speed = "LOW";
        System.out.println(location + " Ceiling Fan set to LOW");
    }

    // Turns the ceiling fan OFF
    public void off() {
        speed = "OFF";
        System.out.println(location + " Ceiling Fan is OFF");
    }

    // Returns the current speed for undo state restoration
    public String getSpeed() {
        return speed;
    }
}

// Concrete Command to turn a Light ON
class LightOnCommand implements Command {
    // Target Light receiver
    private final Light light;

    // Binds this command to a specific Light instance
    public LightOnCommand(Light light) {
        this.light = light;
    }

    // Turns the light ON
    @Override
    public void execute() {
        light.turnOn();
    }

    // Undoes turning ON by turning the light OFF
    @Override
    public void undo() {
        light.turnOff();
    }
}

// Concrete Command to turn a Light OFF
class LightOffCommand implements Command {
    // Target Light receiver
    private final Light light;

    // Binds this command to a specific Light instance
    public LightOffCommand(Light light) {
        this.light = light;
    }

    // Turns the light OFF
    @Override
    public void execute() {
        light.turnOff();
    }

    // Undoes turning OFF by turning the light back ON
    @Override
    public void undo() {
        light.turnOn();
    }
}

// Concrete Command to set a CeilingFan to HIGH while remembering previous speed for undo
class FanHighCommand implements Command {
    // Target CeilingFan receiver
    private final CeilingFan fan;
    // Stores the fan's speed prior to execution for accurate undo
    private String previousSpeed;

    // Binds this command to a specific CeilingFan instance
    public FanHighCommand(CeilingFan fan) {
        this.fan = fan;
    }

    // Captures current speed and sets the fan to HIGH
    @Override
    public void execute() {
        previousSpeed = fan.getSpeed();
        fan.high();
    }

    // Restores the fan to its previous speed
    @Override
    public void undo() {
        if ("HIGH".equals(previousSpeed)) {
            fan.high();
        } else if ("LOW".equals(previousSpeed)) {
            fan.low();
        } else {
            fan.off();
        }
    }
}

// Invoker class executing commands and tracking history for multi-step undo
class SmartRemoteInvoker {
    // Stack holding previously executed commands in LIFO order
    private final Deque<Command> history = new ArrayDeque<>();

    // Executes the given command and records it in history
    public void pressButton(Command command) {
        command.execute();
        history.push(command);
    }

    // Pops the most recent command and invokes its undo() operation
    public void pressUndo() {
        if (history.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }
        Command lastCommand = history.pop();
        System.out.print("[Undo] ");
        lastCommand.undo();
    }
}

// Main class demonstrating the Command Design Pattern
public class CommandPattern {
    public static void main(String[] args) {
        // Create receiver devices
        Light livingRoomLight = new Light("Living Room");
        CeilingFan bedroomFan = new CeilingFan("Bedroom");

        // Wrap device actions inside Concrete Command objects
        Command lightOn = new LightOnCommand(livingRoomLight);
        Command lightOff = new LightOffCommand(livingRoomLight);
        Command fanHigh = new FanHighCommand(bedroomFan);

        // Create the invoker managing execution and undo history
        SmartRemoteInvoker remote = new SmartRemoteInvoker();

        // Execute a sequence of commands via the invoker
        System.out.println("--- Executing Commands ---");
        remote.pressButton(lightOn);
        remote.pressButton(fanHigh);
        remote.pressButton(lightOff);

        // Undo commands in reverse LIFO order
        System.out.println("\n--- Undoing Commands ---");
        remote.pressUndo();
        remote.pressUndo();
        remote.pressUndo();
        remote.pressUndo();
    }
}
