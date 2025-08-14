package structuralDesignPattern.decorator;

public class DarkRoast extends Beverage{
    @Override
    public int getCost() {
        return 50;
    }

    @Override
    public void getDescription() {
        System.out.println("Dark roast");
    }
}
