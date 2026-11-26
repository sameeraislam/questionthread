package ThreadFundamentals.locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {

    private int balance = 1000;

    private final Lock lock = new ReentrantLock();

    public void withdraw(int amount) {
        System.out.println(Thread.currentThread().getName() + " attempting "
                + amount);
        //  if (lock.tryLock( )) {
        try {
            if (lock.tryLock(1000, TimeUnit.MICROSECONDS)) {
                if (balance >= amount) {
                    try {
                        System.out.println(Thread.currentThread().getName() + "processing withdrawl");
                        Thread.sleep(3000);
                        balance -= amount;
                        System.out.println(Thread.currentThread().getName() + "withdrawl competed. Remaining balance: " + balance);
                    } catch (Exception e) {

                    } finally {
                        lock.unlock();
                    }

                } else {
                    System.out.println(Thread.currentThread().getName() + "insufficient balance");
                }
            } else {
                System.out.println(Thread.currentThread().getName() + "could not aqquire");
            }
        } catch (Exception e) {
           if(Thread.currentThread().isInterrupted()){
               System.out.println("hahaha");
           }

        }
    }
}
class main {
    public static void main(String[] args) {
        BankAccount sbi = new BankAccount();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
               sbi.withdraw(100);
            }
        };
        Thread t1 = new Thread (runnable , "Thread-1");
        Thread t2 = new Thread(runnable , "Thread-2");

        t1.start();
        t2.start();
    }
}