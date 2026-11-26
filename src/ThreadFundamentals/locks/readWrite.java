package ThreadFundamentals.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class readWrite {
    private int count = 0 ;

    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    private final Lock readLock = lock.readLock();
    private final Lock writelock = lock.writeLock();


    public void increment () {
        writelock.lock();
        try {
            count++;
            Thread.sleep(50);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            writelock.unlock();
        }
    }
        public  int getCount () {
            readLock.lock();
            try {
                return count;
            } finally {
                readLock.unlock();
            }
        }
}
class in{
    public static void main(String[] args) {

        readWrite wr = new readWrite();
        Runnable readTask = new Runnable() {
            @Override
            public void run() {
                for (int i = 0 ; i<10 ; i++){
                    System.out.println(Thread.currentThread().getName()
                    + " read: " + wr.getCount());
                }
            }
        };
        Runnable writeTask = new Runnable() {
            @Override
            public void run() {
                for(int i = 0 ; i< 10 ; i++){
                    System.out.println(Thread.currentThread().getName()
                    + "write: " + " increamented");
                }
            }
        };

        Thread writeThread = new Thread( writeTask);
        Thread readerTask1 = new Thread(readTask);
        Thread readertask2 = new Thread(readTask);

        writeThread.start();
        readerTask1.start();
        readertask2.start();


    }
}
