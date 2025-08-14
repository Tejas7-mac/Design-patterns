package structuralDesignPattern.decorator;

public class HouseBlend extends  Beverage{
    @Override
    public int getCost() {
        return 60;
    }

    @Override
    public void getDescription() {
        System.out.println("House blend");
    }
}
