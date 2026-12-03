package JavaDesignPatterns.BridgePattern;

/*
Bridge Design Pattern (Category: Structural)
Demonstrates decoupling an abstraction (RemoteControl) from its implementation (Device)
so that both hierarchies can vary and evolve independently without a combinatorial explosion
of subclasses.

Hint =>
1. Define the Implementor interface (Device) with low-level hardware operations.
2. Create Concrete Implementors (TV and Radio) implementing Device behavior.
3. Define the Abstraction class (RemoteControl) holding a reference to a Device implementor.
4. Create a Refined Abstraction (AdvancedRemoteControl) adding higher-level features like mute.
5. In main, pair different remotes with different devices to demonstrate independent variation.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

// Implementor interface defining primitive operations for all devices
interface Device {
    // Returns whether the device is currently powered on
    boolean isEnabled();

    // Turns the device on
    void enable();

    // Turns the device off
    void disable();

    // Returns the current volume percentage
    int getVolume();

    // Sets the volume percentage within valid bounds
    void setVolume(int percent);

    // Returns the current channel number
    int getChannel();

    // Switches the device to the specified channel
    void setChannel(int channel);

    // Prints the current status of the device
    void printStatus();
}

// Concrete Implementor representing a Television
class TV implements Device {
    // Power state of the TV
    private boolean on = false;
    // Current volume level (0 to 100)
    private int volume = 30;
    // Current TV channel
    private int channel = 1;

    // Checks if TV is turned on
    @Override
    public boolean isEnabled() {
        return on;
    }

    // Powers on the TV
    @Override
    public void enable() {
        on = true;
    }

    // Powers off the TV
    @Override
    public void disable() {
        on = false;
    }

    // Gets the current TV volume
    @Override
    public int getVolume() {
        return volume;
    }

    // Clamps and sets the TV volume between 0 and 100
    @Override
    public void setVolume(int percent) {
        this.volume = Math.max(0, Math.min(100, percent));
    }

    // Gets the current TV channel
    @Override
    public int getChannel() {
        return channel;
    }

    // Sets the TV channel
    @Override
    public void setChannel(int channel) {
        this.channel = channel;
    }

    // Displays current TV settings
    @Override
    public void printStatus() {
        System.out.println("TV Status => Power: " + (on ? "ON" : "OFF")
                + ", Volume: " + volume + "%, Channel: " + channel);
    }
}

// Concrete Implementor representing a Radio
class Radio implements Device {
    // Power state of the Radio
    private boolean on = false;
    // Current volume level (0 to 100)
    private int volume = 20;
    // Current radio frequency/station number
    private int channel = 101;

    // Checks if Radio is turned on
    @Override
    public boolean isEnabled() {
        return on;
    }

    // Powers on the Radio
    @Override
    public void enable() {
        on = true;
    }

    // Powers off the Radio
    @Override
    public void disable() {
        on = false;
    }

    // Gets the current Radio volume
    @Override
    public int getVolume() {
        return volume;
    }

    // Clamps and sets the Radio volume between 0 and 100
    @Override
    public void setVolume(int percent) {
        this.volume = Math.max(0, Math.min(100, percent));
    }

    // Gets the current Radio station
    @Override
    public int getChannel() {
        return channel;
    }

    // Sets the Radio station
    @Override
    public void setChannel(int channel) {
        this.channel = channel;
    }

    // Displays current Radio settings
    @Override
    public void printStatus() {
        System.out.println("Radio Status => Power: " + (on ? "ON" : "OFF")
                + ", Volume: " + volume + "%, Station: " + channel);
    }
}

// Abstraction class representing a basic remote control bridged to a Device
class RemoteControl {
    // Bridge reference to the underlying Device implementation
    protected Device device;

    // Injects the concrete Device into the RemoteControl abstraction
    public RemoteControl(Device device) {
        this.device = device;
    }

    // Toggles power on or off by delegating to the Device
    public void togglePower() {
        System.out.println("Remote: Toggling power");
        if (device.isEnabled()) {
            device.disable();
        } else {
            device.enable();
        }
    }

    // Increases the device volume by 10%
    public void volumeUp() {
        System.out.println("Remote: Volume up");
        device.setVolume(device.getVolume() + 10);
    }

    // Decreases the device volume by 10%
    public void volumeDown() {
        System.out.println("Remote: Volume down");
        device.setVolume(device.getVolume() - 10);
    }

    // Increments the device channel by 1
    public void channelUp() {
        System.out.println("Remote: Channel up");
        device.setChannel(device.getChannel() + 1);
    }

    // Decrements the device channel by 1
    public void channelDown() {
        System.out.println("Remote: Channel down");
        device.setChannel(device.getChannel() - 1);
    }
}

// Refined Abstraction extending RemoteControl with extra convenience controls
class AdvancedRemoteControl extends RemoteControl {
    // Passes the target Device to the base RemoteControl constructor
    public AdvancedRemoteControl(Device device) {
        super(device);
    }

    // Mutes the device immediately by setting volume to 0
    public void mute() {
        System.out.println("Advanced Remote: Muting device");
        device.setVolume(0);
    }
}

// Main class demonstrating the Bridge Design Pattern
public class BridgePattern {
    public static void main(String[] args) {
        // Test a basic remote bridged to a TV device
        System.out.println("--- Basic Remote with TV ---");
        Device tv = new TV();
        RemoteControl basicRemote = new RemoteControl(tv);
        basicRemote.togglePower();
        basicRemote.volumeUp();
        basicRemote.channelUp();
        tv.printStatus();

        // Test an advanced remote bridged to a Radio device
        System.out.println("\n--- Advanced Remote with Radio ---");
        Device radio = new Radio();
        AdvancedRemoteControl advancedRemote = new AdvancedRemoteControl(radio);
        advancedRemote.togglePower();
        advancedRemote.volumeUp();
        advancedRemote.channelUp();
        advancedRemote.mute();
        radio.printStatus();
    }
}
