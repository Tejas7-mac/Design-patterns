package CreationalDesignPattern.Singleton;

/**
 * This class explains Basic implementation of a singleton Design Pattern
 * @author tejasreddy
 */
public class SingletonDesignPattern {
    private static SingletonDesignPattern instance;

    //private constructor prevents instantiation.
    private SingletonDesignPattern() {}

    public SingletonDesignPattern getInstance() {
        if(instance == null){
            instance = new SingletonDesignPattern();
        }
        return instance;
    }

}
