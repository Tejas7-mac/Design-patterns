package structuralDesignPattern.decorator;

public class Decaf extends Beverage{
    @Override
    public int getCost() {
    return 40;
    }

    @Override
    public void getDescription() {
        System.out.println("Decaf");
    }
}
