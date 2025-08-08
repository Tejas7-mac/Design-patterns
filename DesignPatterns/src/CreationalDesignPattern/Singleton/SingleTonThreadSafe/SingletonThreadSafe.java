package CreationalDesignPattern.Singleton.SingleTonThreadSafe;

/**
 * This class explains Basic implementation of a singleton Design Pattern with  synchronized method to get the instance one after the other.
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
    public void doSomething(){
        System.out.println("Doing something with the :"  + this.hashCode());
    }
}
