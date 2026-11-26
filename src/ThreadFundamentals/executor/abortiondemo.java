package ThreadFundamentals.executor;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class abortiondemo {
    public static void main(String[] args) {

        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                2,
                4,
                10,
                TimeUnit.SECONDS,
               new ArrayBlockingQueue<>(2),
                new ThreadPoolExecutor.AbortPolicy());
               // new ThreadPoolExecutor.CallerRunsPolicy());
               // new ThreadPoolExecutor.DiscardPolicy());

        for (int i = 0 ; i<10 ; i++) {
            int taskid = i;

            try {
                executor.execute(() -> {
                    System.out.println("Task" + taskid +
                            "executed by " +
                            Thread.currentThread().getName());

                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            } catch (RejectedExecutionException e) {
                System.out.println("task" + taskid + " rejected!");

            }
        }
        executor.shutdown();
    }
}
