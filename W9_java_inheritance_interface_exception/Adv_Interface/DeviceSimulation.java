interface PowerControl {
    void powerOn();
    void powerOff();
}

interface ModeControl {
    void setMode(String mode);
    String getMode();
}

abstract class ElectronicDevice implements PowerControl {
    boolean isPoweredOn;

    ElectronicDevice() {
        isPoweredOn = false;
    }
}

class SmartTV extends ElectronicDevice implements ModeControl {
    String currentMode;

    @Override
    public void powerOn() {
        isPoweredOn = true; // Placeholder
    }

    @Override
    public void powerOff() {
        isPoweredOn = false; // Placeholder
    }

    @Override
    public void setMode(String mode) {
        if (mode == null || mode.isEmpty()) {
            System.out.println("Invalid mode.");
        } else {
            currentMode = mode;
            System.out.println("Mode set to: " + currentMode);
        }
    }

    @Override
    public String getMode() {
        return currentMode; // Placeholder
    }
}

class GamingConsole extends ElectronicDevice implements ModeControl {
    String currentMode;

    @Override
    public void powerOn() {
        isPoweredOn = true; // Placeholder
    }

    @Override
    public void powerOff() {
        isPoweredOn = false; // Placeholder
    }

    @Override
    public void setMode(String mode) {
        if (mode == null || mode.isEmpty()) {
            System.out.println("Invalid mode.");
        } else {
            currentMode = mode;
            System.out.println("Mode set to: " + currentMode);
        }
    }

    @Override
    public String getMode() {
        return currentMode; // Placeholder
    }
}

public class DeviceSimulation{
    public static void main(String[] args) {
        SmartTV tv = new SmartTV();
        GamingConsole console = new GamingConsole();

        System.out.println("Testing SmartTV:");
        tv.powerOn();
        tv.setMode("Movie");
        System.out.println("TV Mode: " + tv.getMode());
        tv.powerOff();

        System.out.println("\nTesting GamingConsole:");
        console.powerOn();
        console.setMode("Gaming");
        System.out.println("Console Mode: " + console.getMode());
        console.powerOff();
    }
}