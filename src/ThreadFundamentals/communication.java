package ThreadFundamentals;


public class communication {
    private boolean available = false;

public synchronized void producer() {
    available = true;
    notify();

        }
public synchronized void consume(){
    while(!available){
        try{
            wait();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
    }
    System.out.println("Consumer : Message Consume");
}
}
class producer implements Runnable {
    communication c ;

    public producer(communication c) {
        this.c = c;
    }

    @Override
    public void run() {
        c.producer();

    }
}
class consume implements Runnable{
    communication c ;

    @Override
    public void run() {
        c.consume();
    }

    public consume(communication c) {
        this.c = c;
    }
}
class test {
    public static void main(String[] args) {
        communication c1 = new communication();

        producer p = new producer(c1);
        consume c = new consume(c1);

        Thread t1 = new Thread (p);
        Thread t2 = new Thread(c);

        t1.start();t2.start();


    }
}