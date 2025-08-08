package CreationalDesignPattern.Singleton.SingleTonDesignPattern;

/**
 * This class explains Basic implementation of a singleton Design Pattern
 * @author tejasreddy
 */
public class SingletonDesignPattern {

    // Static variable to hold the one and only instance
    private static SingletonDesignPattern instance;

    //private constructor prevents instantiation.
    private SingletonDesignPattern() {}

    // Public method to provide access to the instance
    public static SingletonDesignPattern getInstance() {
        if(instance == null){
            instance = new SingletonDesignPattern();
        }
        return instance;
    }

    // Example method
    public void doSomething() {
        System.out.println("Doing something with singleton...");
    }

}
