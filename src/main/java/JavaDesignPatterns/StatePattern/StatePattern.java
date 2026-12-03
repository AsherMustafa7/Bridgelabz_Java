package JavaDesignPatterns.StatePattern;

/*
State Design Pattern (Category: Behavioral)
Allows an object to alter its behavior when its internal state changes, making it
appear as though the object changed its class.
This program demonstrates a VendingMachine context delegating coin insertion,
item selection, and dispensing actions to concrete State objects with automatic transitions.

Hint =>
1. Define a VendingMachineState interface declaring state-dependent operations.
2. Implement concrete states: IdleState, HasCoinState, and DispensingState.
3. Implement the VendingMachine context holding the current state and delegating user actions to it.
4. Trigger state transitions in main() to observe behavior changing dynamically with state.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

// State interface defining actions whose behavior varies by machine state
interface VendingMachineState {
    // Handle inserting a coin
    void insertCoin(VendingMachine machine);

    // Handle selecting an item
    void selectItem(VendingMachine machine);

    // Handle dispensing the selected item
    void dispense(VendingMachine machine);
}

// Concrete State 1: Machine is waiting for a coin
class IdleState implements VendingMachineState {
    @Override
    public void insertCoin(VendingMachine machine) {
        System.out.println("Coin accepted. Please select an item.");
        // Transition to HasCoinState once a coin is inserted
        machine.setState(machine.getHasCoinState());
    }

    @Override
    public void selectItem(VendingMachine machine) {
        System.out.println("Cannot select item: please insert a coin first.");
    }

    @Override
    public void dispense(VendingMachine machine) {
        System.out.println("Cannot dispense: no coin inserted and no item selected.");
    }
}

// Concrete State 2: Coin has been inserted; waiting for item selection
class HasCoinState implements VendingMachineState {
    @Override
    public void insertCoin(VendingMachine machine) {
        System.out.println("Coin already inserted. Please select your item.");
    }

    @Override
    public void selectItem(VendingMachine machine) {
        System.out.println("Item selected. Preparing to dispense...");
        // Transition to DispensingState after item selection
        machine.setState(machine.getDispensingState());
    }

    @Override
    public void dispense(VendingMachine machine) {
        System.out.println("Please select an item before dispensing.");
    }
}

// Concrete State 3: Machine is dispensing the selected item
class DispensingState implements VendingMachineState {
    @Override
    public void insertCoin(VendingMachine machine) {
        System.out.println("Please wait, currently dispensing your item.");
    }

    @Override
    public void selectItem(VendingMachine machine) {
        System.out.println("Item already selected and being dispensed.");
    }

    @Override
    public void dispense(VendingMachine machine) {
        System.out.println("Item dispensed! Returning to idle state.");
        // Transition back to IdleState after dispensing completes
        machine.setState(machine.getIdleState());
    }
}

// Context class maintaining the active state and delegating all actions to it
class VendingMachine {
    // Pre-instantiated reusable concrete states
    private final VendingMachineState idleState = new IdleState();
    private final VendingMachineState hasCoinState = new HasCoinState();
    private final VendingMachineState dispensingState = new DispensingState();

    // Reference to the current active state
    private VendingMachineState currentState;

    // Initialize the vending machine in the Idle state
    public VendingMachine() {
        this.currentState = idleState;
    }

    // Update the current state during transitions
    public void setState(VendingMachineState state) {
        this.currentState = state;
    }

    // Getter for the IdleState instance
    public VendingMachineState getIdleState() {
        return idleState;
    }

    // Getter for the HasCoinState instance
    public VendingMachineState getHasCoinState() {
        return hasCoinState;
    }

    // Getter for the DispensingState instance
    public VendingMachineState getDispensingState() {
        return dispensingState;
    }

    // Delegate coin insertion to the current state
    public void insertCoin() {
        currentState.insertCoin(this);
    }

    // Delegate item selection to the current state
    public void selectItem() {
        currentState.selectItem(this);
    }

    // Delegate dispensing to the current state
    public void dispense() {
        currentState.dispense(this);
    }
}

// Client class demonstrating the State Design Pattern
public class StatePattern {
    public static void main(String[] args) {
        // Create a new VendingMachine starting in IdleState
        VendingMachine machine = new VendingMachine();

        // Attempt to select an item before inserting a coin (rejected in IdleState)
        machine.selectItem();

        // Insert a coin (transitions IdleState -> HasCoinState)
        machine.insertCoin();

        // Attempt to insert a second coin (handled by HasCoinState)
        machine.insertCoin();

        // Select an item (transitions HasCoinState -> DispensingState)
        machine.selectItem();

        // Dispense the item (transitions DispensingState -> IdleState)
        machine.dispense();

        // Verify the machine is back in IdleState
        machine.dispense();
    }
}
