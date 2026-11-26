package ThreadFundamentals;

public class sync extends Thread {

    private Counter counter ;

    public sync(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0 ; i<1000 ; i++){
            counter.increment();
        }
    }
}
class  Counter{

    int count = 0 ;
    public synchronized void increment() {
       // synchronized (this) {
            count++;
        }
   // }
    public int getCount(){
        return count;
    }

}


class mains {
    public static void main(String[] args) {
       Counter counter = new Counter();

       sync t1 = new sync(counter);
       sync t2 = new sync(counter);


        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(counter.getCount());
    }
}



