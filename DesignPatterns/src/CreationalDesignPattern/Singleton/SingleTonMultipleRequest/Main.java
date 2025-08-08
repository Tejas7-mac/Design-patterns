package CreationalDesignPattern.Singleton.SingleTonMultipleRequest;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int numThreads = 100_000;
        ExecutorService executor = Executors.newFixedThreadPool(100);
        CountDownLatch latch = new CountDownLatch(numThreads);

        ConcurrentHashMap<Integer, SingleTonDesignMultipleRequest> instances = new ConcurrentHashMap<>();

        for (int i = 0; i < numThreads; i++) {
            executor.execute(() -> {
                SingleTonDesignMultipleRequest instance = SingleTonDesignMultipleRequest.getInstance();
                instances.put(instance.hashCode(), instance);  // Save by hashCode
                instance.doSomething();  // Simulate action
                latch.countDown();
            });
        }

        latch.await();  // Wait for all threads
        executor.shutdown();
        System.out.println("Unique instances created: " + instances.size());
    }
}
