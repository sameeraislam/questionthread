package ThreadFundamentals.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class fairnessoflock {

    private final Lock lock = new ReentrantLock(true);

    public void AccessResources(){
        lock.lock();
        try{
            System.out.println(Thread.currentThread().getName() + " accquires the locks");
       Thread.sleep(3000); }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }finally{
            System.out.println((Thread.currentThread().getName() + " realesed the lock"));
            lock.unlock();
        }
    }
}
class s{
    public static void main(String[] args) throws InterruptedException {
        fairnessoflock l = new fairnessoflock();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                l.AccessResources();
            }
        };
        Thread t1 = new Thread(runnable , "Thread-1");
        Thread t2 = new Thread(runnable , "Thread-2");
        Thread t3 = new Thread(runnable , "Thread-3");

        t1.start();
        Thread.sleep(50);
        t2.start();
        Thread.sleep(50);
        t3.start();
    }
}
