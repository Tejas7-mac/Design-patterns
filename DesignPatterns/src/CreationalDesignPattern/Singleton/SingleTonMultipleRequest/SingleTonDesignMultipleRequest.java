package CreationalDesignPattern.Singleton.SingleTonMultipleRequest;

/**
 * Thread-Safe Singleton (Best Practice for High Load) Bill Pugh Singleton Design.
 */
public class SingleTonDesignMultipleRequest {
    // private constructor to prevent external instantiation.
    private SingleTonDesignMultipleRequest() {
        System.out.println("SingleTon instance created.");
    }
    // Static inner class - loaded only when getInstance() is called
    private static class SingletonHelper {
        private static final SingleTonDesignMultipleRequest INSTANCE = new SingleTonDesignMultipleRequest();
    }

    //public method to provide access to the instance.
    public  static SingleTonDesignMultipleRequest getInstance(){
        return SingletonHelper.INSTANCE;
    }

    public void doSomething(){
        System.out.println("I am sending an singleton instance for you ");
    }
}
