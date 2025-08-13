package CreationalDesignPattern.registry;

public class RegistryDemo {
    public static void main(String[] args) {
        // Step 1: Register objects
        ShapeRegistry.registerShape("circle",new Circle());
        ShapeRegistry.registerShape("Rectangle",new Rectangle());

        // Step 2: Retrieve objects from registry
        Shape shape1 = ShapeRegistry.getRegisteredObject("circle");
        shape1.draw(); //drawing circle.

        Shape shape2 = ShapeRegistry.getRegisteredObject("Rectangle");
        shape2.draw();



    }
}
