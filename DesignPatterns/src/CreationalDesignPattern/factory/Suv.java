package CreationalDesignPattern.factory;

public class Suv implements Car{
    @Override
    public void drive() {
        System.out.println("I am driving SUV.");
    }
}
