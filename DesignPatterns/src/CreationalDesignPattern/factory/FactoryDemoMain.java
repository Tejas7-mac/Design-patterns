package CreationalDesignPattern.factory;

public class FactoryDemoMain {
    public static void main(String[] args) {
        // creating a sedan car.
        Car carOne = CarFactory.getCar("sedan");
        carOne.drive();

        //creating a suv car.
        Car carTwo = CarFactory.getCar("SUV");
        carTwo.drive();
    }
}
