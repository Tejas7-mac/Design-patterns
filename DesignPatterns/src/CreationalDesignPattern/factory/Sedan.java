package CreationalDesignPattern.factory;

public class Sedan implements Car{
    @Override
    public void drive() {
        System.out.println("I am driving sedan.");
    }
}
