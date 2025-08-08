package CreationalDesignPattern.Singleton.SingleTonThreadSafe;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int threadCount = 100;
        CountDownLatch countDownLatch =  new CountDownLatch(threadCount);
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        for (int i = 0; i < threadCount; i++) {
            executorService.execute(() -> {
                // Every thread tries to get the singleton instance
                SingletonThreadSafe instance = SingletonThreadSafe.getInstance();
                instance.doSomething();
                countDownLatch.countDown();
            });
        }

        countDownLatch.await(); // Wait for all threads to finish
        executorService.shutdown();
        System.out.println("All threads finished.");
    }
}
