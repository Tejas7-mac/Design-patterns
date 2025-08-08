package CreationalDesignPattern.Singleton.SingleTonDesignPattern;

import CreationalDesignPattern.Singleton.SingleTonDesignPattern.SingletonDesignPattern;

public class Main {
    public static void main(String args[]) {
        // 1. Test singletonDesignPattern .
        SingletonDesignPattern singletonDesignPattern = SingletonDesignPattern.getInstance();
        //Testing the instance of singleton
        singletonDesignPattern.doSomething();

        SingletonDesignPattern singletonDesignPattern1 = SingletonDesignPattern.getInstance();
        singletonDesignPattern1.doSomething();

        // check if both are sae instance.
        System.out.println(singletonDesignPattern == singletonDesignPattern1);

        // 2. Test SingleTonThread safe, handle requests one after the another.


    }
}
