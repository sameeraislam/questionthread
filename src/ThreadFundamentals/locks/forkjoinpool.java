package ThreadFundamentals.locks;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;
import java.util.concurrent.RecursiveTask;

public class forkjoinpool {
    public static void main(String[] args) {
        int arr [] = {1,2,3,4,5,6,7,8};
        ForkJoinPool pool = new ForkJoinPool();

        sumTask t1 = new sumTask(arr ,0,arr.length-1);
        int result = pool.invoke(t1);
        System.out.println("Total Sum : " + result);

        pool.shutdown();

    }
}
class sumTask extends RecursiveTask<Integer> {
    private int arr[];
    private int start;
    private int end;

    public sumTask(int[] arr, int start, int end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {
        if (end - start <= 2) {
            // Base condition
            int sum = 0;
            for (int i = start; i <= end; i++) {
                sum += arr[i];
            }

            return sum;
        }
        //Base condition , main logic and divide

        // main logic --> fork

        int mid = (start + end )/2;
        sumTask lefTask = new sumTask( arr , start , mid);
        sumTask righTask = new sumTask( arr , mid+1 , end);


        lefTask.fork();



        int sum2 = righTask.compute();
        int sum1 = lefTask.compute();
        // join

        return sum1 + sum2 ;
    }

}
