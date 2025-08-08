package CreationalDesignPattern.Builder;

public class ComputerBuilder {
    final String processor;
    final String memory;

    // Optional parameters - initialized to default values
    String storage = "256GB SSD";
    String graphicsCard = "Integrated";
    boolean isWifiEnabled = false;
    boolean isBluetoothEnabled = false;
    String operatingSystem = "Windows 11";

    // Constructor with required parameters
    public ComputerBuilder(String processor, String memory) {
        this.processor = processor;
        this.memory = memory;
    }

    public ComputerBuilder setStorage(String storage) {
        this.storage = storage;
        return this;
    }

    public ComputerBuilder setGraphicsCard(String graphicsCard) {
        this.graphicsCard = graphicsCard;
        return this;
    }

    public ComputerBuilder setWifiEnabled(boolean wifiEnabled) {
        isWifiEnabled = wifiEnabled;
        return this;
    }

    public ComputerBuilder setBluetoothEnabled(boolean bluetoothEnabled) {
        isBluetoothEnabled = bluetoothEnabled;
        return this;
    }

    public ComputerBuilder setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
        return this;
    }

    // Build method creates and returns the Computer object
    public Computer build() {
        return new Computer(this);
    }
}
