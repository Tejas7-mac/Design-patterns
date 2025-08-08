package CreationalDesignPattern.Builder;

public class Main {
    public static void main(String[] args) {

        // 1. Let's build basic computer.
        ComputerBuilder basicComputerBuilder = new ComputerBuilder("Intel I5", "8GB");
        Computer basicComputer = new Computer(basicComputerBuilder);
        System.out.println(basicComputer.toString());

        // 2.Let's Build a gaming computer.
        ComputerBuilder gamingComputerBuilder = new ComputerBuilder("Intel i9", "32GB");
        gamingComputerBuilder.setStorage("1TB")
                .setBluetoothEnabled(true)
                .setWifiEnabled(true)
                .setGraphicsCard("RTX 4080")
                .setOperatingSystem("Windows 11");
        Computer gamingComputer = new Computer(gamingComputerBuilder);
        System.out.println(gamingComputer.toString());

        // 3.Let's Build office computer.
        Computer officeComputer = new ComputerBuilder("Intel i7", "16GB").setStorage("1TB")
                .setBluetoothEnabled(true)
                .setOperatingSystem("ubuntu 22.04")
                .setWifiEnabled(true).build();
        System.out.println(officeComputer.toString());


    }
}
