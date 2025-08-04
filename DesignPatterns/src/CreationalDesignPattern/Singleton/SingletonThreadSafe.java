package CreationalDesignPattern.Singleton;

/**
 * This class explains Basic implementation of a singleton Design Pattern with  synchronized handling of requests.
 * @author tejasreddy
 */
public class SingletonThreadSafe {
    private static SingletonThreadSafe instance;

    //private construction prevents instantiation.
    private SingletonThreadSafe(){}

    //make the method synchronized
    public static synchronized SingletonThreadSafe getInstance() {
        if(instance == null){
            instance = new SingletonThreadSafe();
        }
        return instance;
    }

}
