package CreationalDesignPattern.registry;

import java.util.HashMap;

public class ShapeRegistry {

    public static final HashMap<String , Shape> registry = new HashMap<>();

    // Register an object
    public static void registerShape(String key, Shape shape){
        registry.put(key,shape);
    }

    //get the registered object
    public static Shape getRegisteredObject(String key){
        return registry.get(key);
    }

}
