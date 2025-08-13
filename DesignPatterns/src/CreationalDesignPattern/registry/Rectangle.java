package CreationalDesignPattern.registry;

public class Rectangle implements Shape{
    @Override
    public void draw() {
        System.out.println("I am drawing rectangle.");
    }
}
