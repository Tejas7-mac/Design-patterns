package structuralDesignPattern.facade;

public class ComputerFacade {
    private Cpu cpu;
    private HardDrive hardDrive;
    private Memory memory;

    public ComputerFacade(){
        this.cpu = new Cpu();
        this.hardDrive = new HardDrive();
        this.memory = new Memory();
    }

    public void startComputer(){
        System.out.println("Starting computer..");
        cpu.start();
        String data = hardDrive.read(100, 1024);
        memory.load(0,data);
        cpu.execute();
    }
}
