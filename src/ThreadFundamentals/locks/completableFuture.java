package ThreadFundamentals.locks;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class completableFuture {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
     /*   CompletableFuture<Integer> f1 =
                CompletableFuture.supplyAsync(() -> 10).thenApply(
                        result->result *2);
*/
        /*CompletableFuture<Void> f1 =
                CompletableFuture.supplyAsync(() -> 10).thenAccept(
                        result-> System.out.println(result));*/


      /*  try {
            System.out.println(f1.get());
        } catch (InterruptedException e) {
        }*/

       /* CompletableFuture<Void> f1 =
                CompletableFuture.supplyAsync(() -> 10).thenRun(
                        ()-> System.out.println("Done"));
*/
        CompletableFuture<Integer> f1 =
                CompletableFuture.supplyAsync(() -> 10);
        CompletableFuture<Integer> f2 =
                CompletableFuture.supplyAsync(() -> 20);
        CompletableFuture<Void> result = f1.thenCombine(f2 ,(a,b) -> a+b)
        .thenAccept(sum -> System.out.println(sum));

    }
}