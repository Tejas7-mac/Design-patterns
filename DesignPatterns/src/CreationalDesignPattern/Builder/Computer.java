package CreationalDesignPattern.Builder;

/**
 * The Product class of which we need to build the object for builder design pattern.
 */

public class Computer {
    // Required parameters , must have.
    private final String processor;
    private final String memory;

    // parameters which are optional
    private final String storage;
    private final String graphicsCard;
    private final boolean isWIfiEnabled;
    private final boolean isBluetoothEnabled;
    private final String operatingSystem;

    public Computer(ComputerBuilder builder) {
        this.processor = builder.processor;
        this.memory = builder.memory;
        this.storage = builder.storage;
        this.graphicsCard = builder.graphicsCard;
        this.isWIfiEnabled = builder.isWifiEnabled;
        this.isBluetoothEnabled = builder.isBluetoothEnabled;
        this.operatingSystem = builder.operatingSystem;
    }

    public String getProcessor() {
        return processor;
    }

    public String getMemory() {
        return memory;
    }

    public String getStorage() {
        return storage;
    }

    public String getGraphicsCard() {
        return graphicsCard;
    }

    public boolean isWIfiEnabled() {
        return isWIfiEnabled;
    }

    public boolean isBluethoothEnabled() {
        return isBluetoothEnabled;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    @Override
    public String toString() {
        return "Computer{" +
                "processor='" + processor + '\'' +
                ", memory='" + memory + '\'' +
                ", storage='" + storage + '\'' +
                ", graphicsCard='" + graphicsCard + '\'' +
                ", isWIfiEnabled=" + isWIfiEnabled +
                ", isBluethoothEnabled=" + isBluetoothEnabled +
                ", operatingSystem='" + operatingSystem + '\'' +
                '}';
    }
}
