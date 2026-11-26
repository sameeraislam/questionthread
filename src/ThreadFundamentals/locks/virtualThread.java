package ThreadFundamentals.locks;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class virtualThread {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        for (int i=1 ; i<=5 ; i++){
            executor.submit(()-> {
                System.out.println("Task executed by " + Thread.currentThread());
            });

        }
        try{
            Thread.sleep(8000);
        } catch (InterruptedException e) {
        }
        executor.shutdown();
    }
}
